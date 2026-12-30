package androidx.room;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.ThreadContextElement;
import kotlinx.coroutines.ThreadContextElementKt;

/* JADX INFO: compiled from: RoomDatabaseExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u00020\u0007*\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\t\u001a9\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b*\u00020\b2\u001c\u0010\f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"acquireTransactionThread", "Lkotlin/coroutines/ContinuationInterceptor;", "Ljava/util/concurrent/Executor;", "controlJob", "Lkotlinx/coroutines/Job;", "(Ljava/util/concurrent/Executor;Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createTransactionContext", "Lkotlin/coroutines/CoroutineContext;", "Landroidx/room/RoomDatabase;", "(Landroidx/room/RoomDatabase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withTransaction", "R", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "room-ktx_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class RoomDatabaseKt {

    /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$createTransactionContext$1, reason: invalid class name */
    /* JADX INFO: compiled from: RoomDatabaseExt.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "androidx.room.RoomDatabaseKt", f = "RoomDatabaseExt.kt", i = {0, 0}, l = {100}, m = "createTransactionContext", n = {"$this$createTransactionContext", "controlJob"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RoomDatabaseKt.createTransactionContext(null, this);
        }
    }

    /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$withTransaction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RoomDatabaseExt.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "androidx.room.RoomDatabaseKt", f = "RoomDatabaseExt.kt", i = {0, 0}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF}, m = "withTransaction", n = {"$this$withTransaction", "block"}, s = {"L$0", "L$1"})
    static final class C00291<R> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00291(Continuation<? super C00291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RoomDatabaseKt.withTransaction(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final <R> Object withTransaction(RoomDatabase $this$withTransaction, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super R> continuation) throws Throwable {
        C00291 c00291;
        Object objCreateTransactionContext;
        RoomDatabase $this$withTransaction2;
        Function1<? super Continuation<? super R>, ? extends Object> function2;
        ContinuationInterceptor transactionDispatcher;
        ContinuationInterceptor transactionContext;
        Object objWithContext;
        if (continuation instanceof C00291) {
            c00291 = (C00291) continuation;
            if ((c00291.label & Integer.MIN_VALUE) != 0) {
                c00291.label -= Integer.MIN_VALUE;
            } else {
                c00291 = new C00291(continuation);
            }
        } else {
            c00291 = new C00291(continuation);
        }
        Object $result = c00291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00291.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                TransactionElement transactionElement = (TransactionElement) c00291.get$context().get(TransactionElement.INSTANCE);
                if (transactionElement == null || (transactionDispatcher = transactionElement.getTransactionDispatcher()) == null) {
                    c00291.L$0 = $this$withTransaction;
                    c00291.L$1 = function1;
                    c00291.label = 1;
                    objCreateTransactionContext = createTransactionContext($this$withTransaction, c00291);
                    if (objCreateTransactionContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withTransaction2 = $this$withTransaction;
                    function2 = function1;
                    transactionContext = (CoroutineContext) objCreateTransactionContext;
                    RoomDatabase roomDatabase = $this$withTransaction2;
                    function1 = function2;
                    $this$withTransaction = roomDatabase;
                } else {
                    transactionContext = transactionDispatcher;
                }
                C00302 c00302 = new C00302($this$withTransaction, function1, null);
                c00291.L$0 = null;
                c00291.L$1 = null;
                c00291.label = 2;
                objWithContext = BuildersKt.withContext(transactionContext, c00302, c00291);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithContext;
            case 1:
                function2 = (Function1) c00291.L$1;
                $this$withTransaction2 = (RoomDatabase) c00291.L$0;
                ResultKt.throwOnFailure($result);
                objCreateTransactionContext = $result;
                transactionContext = (CoroutineContext) objCreateTransactionContext;
                RoomDatabase roomDatabase2 = $this$withTransaction2;
                function1 = function2;
                $this$withTransaction = roomDatabase2;
                C00302 c00303 = new C00302($this$withTransaction, function1, null);
                c00291.L$0 = null;
                c00291.L$1 = null;
                c00291.label = 2;
                objWithContext = BuildersKt.withContext(transactionContext, c00303, c00291);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objWithContext;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$withTransaction$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RoomDatabaseExt.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "androidx.room.RoomDatabaseKt$withTransaction$2", f = "RoomDatabaseExt.kt", i = {0}, l = {59}, m = "invokeSuspend", n = {"transactionElement"}, s = {"L$0"})
    static final class C00302<R> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object> {
        final /* synthetic */ Function1<Continuation<? super R>, Object> $block;
        final /* synthetic */ RoomDatabase $this_withTransaction;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C00302(RoomDatabase roomDatabase, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super C00302> continuation) {
            super(2, continuation);
            this.$this_withTransaction = roomDatabase;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00302 c00302 = new C00302(this.$this_withTransaction, this.$block, continuation);
            c00302.L$0 = obj;
            return c00302;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super R> continuation) {
            return ((C00302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            C00302<R> c00302;
            TransactionElement transactionElement;
            Throwable th;
            Throwable th2;
            C00302<R> c00303;
            TransactionElement transactionElement2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    c00302 = this;
                    CoroutineScope $this$withContext = (CoroutineScope) c00302.L$0;
                    CoroutineContext.Element element = $this$withContext.getCoroutineContext().get(TransactionElement.INSTANCE);
                    Intrinsics.checkNotNull(element);
                    transactionElement = (TransactionElement) element;
                    transactionElement.acquire();
                    try {
                        c00302.$this_withTransaction.beginTransaction();
                        try {
                            Function1<Continuation<? super R>, Object> function1 = c00302.$block;
                            c00302.L$0 = transactionElement;
                            c00302.label = 1;
                            Object objInvoke = function1.invoke(c00302);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = objInvoke;
                            try {
                                c00302.$this_withTransaction.setTransactionSuccessful();
                                try {
                                    c00302.$this_withTransaction.endTransaction();
                                    transactionElement.release();
                                    return $result;
                                } catch (Throwable th3) {
                                    th = th3;
                                    transactionElement.release();
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                TransactionElement transactionElement3 = transactionElement;
                                th2 = th4;
                                $result = $result;
                                c00303 = c00302;
                                transactionElement2 = transactionElement3;
                                try {
                                    c00303.$this_withTransaction.endTransaction();
                                    throw th2;
                                } catch (Throwable th5) {
                                    th = th5;
                                    transactionElement = transactionElement2;
                                    transactionElement.release();
                                    throw th;
                                }
                            }
                        } catch (Throwable th6) {
                            th2 = th6;
                            c00303 = c00302;
                            transactionElement2 = transactionElement;
                            c00303.$this_withTransaction.endTransaction();
                            throw th2;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        transactionElement.release();
                        throw th;
                    }
                case 1:
                    c00303 = this;
                    transactionElement2 = (TransactionElement) c00303.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        transactionElement = transactionElement2;
                        c00302 = c00303;
                        c00302.$this_withTransaction.setTransactionSuccessful();
                        c00302.$this_withTransaction.endTransaction();
                        transactionElement.release();
                        return $result;
                    } catch (Throwable th8) {
                        th2 = th8;
                        c00303.$this_withTransaction.endTransaction();
                        throw th2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object createTransactionContext(RoomDatabase $this$createTransactionContext, Continuation<? super CoroutineContext> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objAcquireTransactionThread;
        RoomDatabase $this$createTransactionContext2;
        CompletableJob controlJob;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final CompletableJob controlJob2 = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
                Job job = (Job) anonymousClass1.get$context().get(Job.INSTANCE);
                if (job != null) {
                    job.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: androidx.room.RoomDatabaseKt.createTransactionContext.2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            invoke2(th);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Throwable it) {
                            Job.DefaultImpls.cancel$default((Job) controlJob2, (CancellationException) null, 1, (Object) null);
                        }
                    });
                }
                anonymousClass1.L$0 = $this$createTransactionContext;
                anonymousClass1.L$1 = controlJob2;
                anonymousClass1.label = 1;
                objAcquireTransactionThread = acquireTransactionThread($this$createTransactionContext.getTransactionExecutor(), controlJob2, anonymousClass1);
                if (objAcquireTransactionThread == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$createTransactionContext2 = $this$createTransactionContext;
                controlJob = controlJob2;
                break;
                break;
            case 1:
                controlJob = (CompletableJob) anonymousClass1.L$1;
                $this$createTransactionContext2 = (RoomDatabase) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objAcquireTransactionThread = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ContinuationInterceptor dispatcher = (ContinuationInterceptor) objAcquireTransactionThread;
        TransactionElement transactionElement = new TransactionElement(controlJob, dispatcher);
        ThreadContextElement threadLocalElement = ThreadContextElementKt.asContextElement($this$createTransactionContext2.getSuspendingTransactionId(), Boxing.boxInt(System.identityHashCode(controlJob)));
        return dispatcher.plus(transactionElement).plus(threadLocalElement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object acquireTransactionThread(Executor $this$acquireTransactionThread, final Job controlJob, Continuation<? super ContinuationInterceptor> continuation) {
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuationImpl continuation2 = cancellable$iv;
        continuation2.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                Job.DefaultImpls.cancel$default(controlJob, (CancellationException) null, 1, (Object) null);
            }
        });
        try {
            $this$acquireTransactionThread.execute(new Runnable() { // from class: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2

                /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: RoomDatabaseExt.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
                @DebugMetadata(c = "androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1", f = "RoomDatabaseExt.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ CancellableContinuation<ContinuationInterceptor> $continuation;
                    final /* synthetic */ Job $controlJob;
                    private /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(CancellableContinuation<? super ContinuationInterceptor> cancellableContinuation, Job job, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$continuation = cancellableContinuation;
                        this.$controlJob = job;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$continuation, this.$controlJob, continuation);
                        anonymousClass1.L$0 = obj;
                        return anonymousClass1;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object $result) throws Throwable {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                                CancellableContinuation<ContinuationInterceptor> cancellableContinuation = this.$continuation;
                                Result.Companion companion = Result.INSTANCE;
                                CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(ContinuationInterceptor.INSTANCE);
                                Intrinsics.checkNotNull(element);
                                cancellableContinuation.resumeWith(Result.m305constructorimpl(element));
                                this.label = 1;
                                if (this.$controlJob.join(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                break;
                            case 1:
                                ResultKt.throwOnFailure($result);
                                break;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // java.lang.Runnable
                public final void run() throws InterruptedException {
                    BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(continuation2, controlJob, null), 1, null);
                }
            });
        } catch (RejectedExecutionException ex) {
            continuation2.cancel(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", ex));
        }
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
