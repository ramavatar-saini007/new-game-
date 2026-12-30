package androidx.work.impl.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Logger;
import androidx.work.Operation;
import androidx.work.WorkInfo;
import androidx.work.WorkRequest;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkContinuationImpl;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.model.Dependency;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkName;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class EnqueueRunnable implements Runnable {
    private static final String TAG = Logger.tagWithPrefix("EnqueueRunnable");
    private final OperationImpl mOperation;
    private final WorkContinuationImpl mWorkContinuation;

    public EnqueueRunnable(WorkContinuationImpl workContinuation) {
        this(workContinuation, new OperationImpl());
    }

    public EnqueueRunnable(WorkContinuationImpl workContinuation, OperationImpl result) {
        this.mWorkContinuation = workContinuation;
        this.mOperation = result;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.mWorkContinuation.hasCycles()) {
                throw new IllegalStateException("WorkContinuation has cycles (" + this.mWorkContinuation + ")");
            }
            boolean needsScheduling = addToDatabase();
            if (needsScheduling) {
                Context context = this.mWorkContinuation.getWorkManagerImpl().getApplicationContext();
                PackageManagerHelper.setComponentEnabled(context, RescheduleReceiver.class, true);
                scheduleWorkInBackground();
            }
            this.mOperation.markState(Operation.SUCCESS);
        } catch (Throwable exception) {
            this.mOperation.markState(new Operation.State.FAILURE(exception));
        }
    }

    public Operation getOperation() {
        return this.mOperation;
    }

    public boolean addToDatabase() {
        WorkManagerImpl workManagerImpl = this.mWorkContinuation.getWorkManagerImpl();
        WorkDatabase workDatabase = workManagerImpl.getWorkDatabase();
        workDatabase.beginTransaction();
        try {
            EnqueueUtilsKt.checkContentUriTriggerWorkerLimits(workDatabase, workManagerImpl.getConfiguration(), this.mWorkContinuation);
            boolean needsScheduling = processContinuation(this.mWorkContinuation);
            workDatabase.setTransactionSuccessful();
            return needsScheduling;
        } finally {
            workDatabase.endTransaction();
        }
    }

    public void scheduleWorkInBackground() {
        WorkManagerImpl workManager = this.mWorkContinuation.getWorkManagerImpl();
        Schedulers.schedule(workManager.getConfiguration(), workManager.getWorkDatabase(), workManager.getSchedulers());
    }

    private static boolean processContinuation(WorkContinuationImpl workContinuation) {
        boolean needsScheduling = false;
        List<WorkContinuationImpl> parents = workContinuation.getParents();
        if (parents != null) {
            for (WorkContinuationImpl parent : parents) {
                if (!parent.isEnqueued()) {
                    needsScheduling |= processContinuation(parent);
                } else {
                    Logger.get().warning(TAG, "Already enqueued work ids (" + TextUtils.join(", ", parent.getIds()) + ")");
                }
            }
        }
        return needsScheduling | enqueueContinuation(workContinuation);
    }

    private static boolean enqueueContinuation(WorkContinuationImpl workContinuation) {
        Set<String> prerequisiteIds = WorkContinuationImpl.prerequisitesFor(workContinuation);
        boolean needsScheduling = enqueueWorkWithPrerequisites(workContinuation.getWorkManagerImpl(), workContinuation.getWork(), (String[]) prerequisiteIds.toArray(new String[0]), workContinuation.getName(), workContinuation.getExistingWorkPolicy());
        workContinuation.markEnqueued();
        return needsScheduling;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:108:0x01de  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:116:0x01fc A[LOOP:4: B:115:0x01fa->B:116:0x01fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x021e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0233  */
    /* JADX WARN: Code duplicated, block: B:135:0x0243 A[SYNTHETIC] */
    private static boolean enqueueWorkWithPrerequisites(WorkManagerImpl workManagerImpl, List<? extends WorkRequest> workList, String[] prerequisiteIds, String name, ExistingWorkPolicy existingWorkPolicy) {
        boolean needsScheduling;
        boolean z;
        boolean z2;
        boolean needsScheduling2;
        Iterator<? extends WorkRequest> it;
        WorkRequest work;
        WorkSpec workSpec;
        String[] prerequisiteIds2;
        Iterator<? extends WorkRequest> it2;
        int length;
        int i;
        String[] prerequisiteIds3 = prerequisiteIds;
        boolean needsScheduling3 = false;
        long currentTimeMillis = workManagerImpl.getConfiguration().getClock().currentTimeMillis();
        WorkDatabase workDatabase = workManagerImpl.getWorkDatabase();
        boolean hasPrerequisite = prerequisiteIds3 != null && prerequisiteIds3.length > 0;
        boolean hasCompletedAllPrerequisites = true;
        boolean hasFailedPrerequisites = false;
        boolean hasCancelledPrerequisites = false;
        if (!hasPrerequisite) {
            needsScheduling = false;
            z = true;
            z2 = false;
        } else {
            int length2 = prerequisiteIds3.length;
            int i2 = 0;
            while (i2 < length2) {
                String id = prerequisiteIds3[i2];
                WorkSpec prerequisiteWorkSpec = workDatabase.workSpecDao().getWorkSpec(id);
                if (prerequisiteWorkSpec == null) {
                    Logger.get().error(TAG, "Prerequisite " + id + " doesn't exist; not enqueuing");
                    return false;
                }
                boolean needsScheduling4 = needsScheduling3;
                WorkInfo.State prerequisiteState = prerequisiteWorkSpec.state;
                hasCompletedAllPrerequisites &= prerequisiteState == WorkInfo.State.SUCCEEDED;
                if (prerequisiteState == WorkInfo.State.FAILED) {
                    hasFailedPrerequisites = true;
                } else if (prerequisiteState == WorkInfo.State.CANCELLED) {
                    hasCancelledPrerequisites = true;
                }
                i2++;
                needsScheduling3 = needsScheduling4;
            }
            needsScheduling = needsScheduling3;
            z = true;
            z2 = false;
        }
        boolean needsScheduling5 = TextUtils.isEmpty(name);
        boolean isNamed = !needsScheduling5;
        boolean shouldApplyExistingWorkPolicy = (!isNamed || hasPrerequisite) ? z2 : z;
        if (shouldApplyExistingWorkPolicy) {
            List<WorkSpec.IdAndState> existingWorkSpecIdAndStates = workDatabase.workSpecDao().getWorkSpecIdAndStatesForName(name);
            if (!existingWorkSpecIdAndStates.isEmpty()) {
                if (existingWorkPolicy == ExistingWorkPolicy.APPEND || existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE) {
                    DependencyDao dependencyDao = workDatabase.dependencyDao();
                    List<String> newPrerequisiteIds = new ArrayList<>();
                    for (WorkSpec.IdAndState idAndState : existingWorkSpecIdAndStates) {
                        WorkDatabase workDatabase2 = workDatabase;
                        if (!dependencyDao.hasDependents(idAndState.id)) {
                            boolean hasCompletedAllPrerequisites2 = (idAndState.state == WorkInfo.State.SUCCEEDED ? z : false) & hasCompletedAllPrerequisites;
                            if (idAndState.state == WorkInfo.State.FAILED) {
                                hasFailedPrerequisites = true;
                            } else if (idAndState.state == WorkInfo.State.CANCELLED) {
                                hasCancelledPrerequisites = true;
                            }
                            newPrerequisiteIds.add(idAndState.id);
                            hasCompletedAllPrerequisites = hasCompletedAllPrerequisites2;
                        }
                        workDatabase = workDatabase2;
                        dependencyDao = dependencyDao;
                    }
                    workDatabase = workDatabase;
                    if (existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE && (hasCancelledPrerequisites || hasFailedPrerequisites)) {
                        WorkSpecDao workSpecDao = workDatabase.workSpecDao();
                        List<WorkSpec.IdAndState> idAndStates = workSpecDao.getWorkSpecIdAndStatesForName(name);
                        Iterator<WorkSpec.IdAndState> it3 = idAndStates.iterator();
                        while (it3.hasNext()) {
                            workSpecDao.delete(it3.next().id);
                        }
                        newPrerequisiteIds = Collections.emptyList();
                        hasFailedPrerequisites = false;
                        hasCancelledPrerequisites = false;
                    }
                    prerequisiteIds3 = (String[]) newPrerequisiteIds.toArray(prerequisiteIds3);
                    if (prerequisiteIds3.length <= 0) {
                        z = false;
                    }
                    hasPrerequisite = z;
                    needsScheduling2 = needsScheduling;
                } else {
                    if (existingWorkPolicy != ExistingWorkPolicy.KEEP) {
                        isNamed = isNamed;
                    } else {
                        for (WorkSpec.IdAndState idAndState2 : existingWorkSpecIdAndStates) {
                            boolean isNamed2 = isNamed;
                            if (idAndState2.state == WorkInfo.State.ENQUEUED || idAndState2.state == WorkInfo.State.RUNNING) {
                                return z2;
                            }
                            isNamed = isNamed2;
                        }
                        isNamed = isNamed;
                    }
                    CancelWorkRunnable.forName(name, workManagerImpl, z2).run();
                    WorkSpecDao workSpecDao2 = workDatabase.workSpecDao();
                    Iterator<WorkSpec.IdAndState> it4 = existingWorkSpecIdAndStates.iterator();
                    while (it4.hasNext()) {
                        workSpecDao2.delete(it4.next().id);
                    }
                    workDatabase = workDatabase;
                    needsScheduling2 = true;
                }
            }
            it = workList.iterator();
            while (it.hasNext()) {
                work = it.next();
                workSpec = work.getWorkSpec();
                if (!hasPrerequisite && !hasCompletedAllPrerequisites) {
                    if (hasFailedPrerequisites) {
                        workSpec.state = WorkInfo.State.FAILED;
                    } else if (hasCancelledPrerequisites) {
                        workSpec.state = WorkInfo.State.CANCELLED;
                    } else {
                        workSpec.state = WorkInfo.State.BLOCKED;
                    }
                } else {
                    workSpec.lastEnqueueTime = currentTimeMillis;
                }
                if (workSpec.state == WorkInfo.State.ENQUEUED) {
                    needsScheduling2 = true;
                }
                workDatabase.workSpecDao().insertWorkSpec(EnqueueUtilsKt.wrapInConstraintTrackingWorkerIfNeeded(workManagerImpl.getSchedulers(), workSpec));
                if (hasPrerequisite) {
                    prerequisiteIds2 = prerequisiteIds3;
                    it2 = it;
                } else {
                    length = prerequisiteIds3.length;
                    i = 0;
                    while (i < length) {
                        String prerequisiteId = prerequisiteIds3[i];
                        String[] prerequisiteIds4 = prerequisiteIds3;
                        Dependency dep = new Dependency(work.getStringId(), prerequisiteId);
                        workDatabase.dependencyDao().insertDependency(dep);
                        i++;
                        it = it;
                        prerequisiteIds3 = prerequisiteIds4;
                    }
                    prerequisiteIds2 = prerequisiteIds3;
                    it2 = it;
                }
                workDatabase.workTagDao().insertTags(work.getStringId(), work.getTags());
                if (isNamed) {
                    workDatabase.workNameDao().insert(new WorkName(name, work.getStringId()));
                }
                it = it2;
                prerequisiteIds3 = prerequisiteIds2;
            }
            return needsScheduling2;
        }
        needsScheduling2 = needsScheduling;
        it = workList.iterator();
        while (it.hasNext()) {
            work = it.next();
            workSpec = work.getWorkSpec();
            if (!hasPrerequisite) {
                workSpec.lastEnqueueTime = currentTimeMillis;
            } else {
                workSpec.lastEnqueueTime = currentTimeMillis;
            }
            if (workSpec.state == WorkInfo.State.ENQUEUED) {
                needsScheduling2 = true;
            }
            workDatabase.workSpecDao().insertWorkSpec(EnqueueUtilsKt.wrapInConstraintTrackingWorkerIfNeeded(workManagerImpl.getSchedulers(), workSpec));
            if (hasPrerequisite) {
                prerequisiteIds2 = prerequisiteIds3;
                it2 = it;
            } else {
                length = prerequisiteIds3.length;
                i = 0;
                while (i < length) {
                    String prerequisiteId2 = prerequisiteIds3[i];
                    String[] prerequisiteIds5 = prerequisiteIds3;
                    Dependency dep2 = new Dependency(work.getStringId(), prerequisiteId2);
                    workDatabase.dependencyDao().insertDependency(dep2);
                    i++;
                    it = it;
                    prerequisiteIds3 = prerequisiteIds5;
                }
                prerequisiteIds2 = prerequisiteIds3;
                it2 = it;
            }
            workDatabase.workTagDao().insertTags(work.getStringId(), work.getTags());
            if (isNamed) {
                workDatabase.workNameDao().insert(new WorkName(name, work.getStringId()));
            }
            it = it2;
            prerequisiteIds3 = prerequisiteIds2;
        }
        return needsScheduling2;
    }
}
