package Services;

import Application.CRunApp;
import Events.CEventProgram;
import Events.CQualToOiList;
import Objects.CObject;
import RunLoop.CObjInfo;
import RunLoop.CRun;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ObjectSelection {
    private CObject[] ObjectList;
    private CObjInfo[] OiList;
    private CQualToOiList[] QualToOiList;
    private CEventProgram eventProgram;
    private CRunApp rhPtr;
    private CRun run;

    public static abstract class Filter {
        public abstract boolean filter(Object obj, CObject cObject);
    }

    public ObjectSelection(CRunApp runApp) {
        this.rhPtr = runApp;
        this.run = this.rhPtr.run;
        this.eventProgram = this.rhPtr.frame.evtProg;
        this.ObjectList = this.run.rhObjectList;
        this.OiList = this.run.rhOiList;
        this.QualToOiList = this.eventProgram.qualToOiList;
    }

    public void selectAll(int OiList) {
        CObjInfo pObjectInfo = this.OiList[OiList];
        if (pObjectInfo == null) {
            return;
        }
        pObjectInfo.oilNumOfSelected = pObjectInfo.oilNObjects;
        pObjectInfo.oilListSelected = pObjectInfo.oilObject;
        pObjectInfo.oilEventCount = this.eventProgram.rh2EventCount;
        int i = pObjectInfo.oilObject;
        while ((Integer.MIN_VALUE & i) == 0) {
            CObject pObject = this.run.rhObjectList[i];
            if (pObject != null) {
                pObject.hoNextSelected = pObject.hoNumNext;
                i = pObject.hoNumNext;
            }
        }
    }

    public void selectNone(int OiList) {
        CObjInfo pObjectInfo = this.OiList[OiList];
        if (pObjectInfo == null) {
            return;
        }
        pObjectInfo.oilNumOfSelected = 0;
        pObjectInfo.oilListSelected = (short) -1;
        pObjectInfo.oilEventCount = this.eventProgram.rh2EventCount;
    }

    public void selectOneObject(CObject object) {
        CObjInfo pObjectInfo = object.hoOiList;
        if (pObjectInfo == null) {
            return;
        }
        pObjectInfo.oilNumOfSelected = 1;
        pObjectInfo.oilEventCount = this.eventProgram.rh2EventCount;
        pObjectInfo.oilListSelected = object.hoNumber;
        CObject cObj = this.ObjectList[object.hoNumber];
        if (cObj != null) {
            cObj.hoNextSelected = (short) -1;
        }
    }

    public void selectObjects(int OiList, List<CObject> objects) {
        CObjInfo pObjectInfo = this.OiList[OiList];
        if (pObjectInfo == null) {
            return;
        }
        pObjectInfo.oilNumOfSelected = objects.size();
        pObjectInfo.oilEventCount = this.eventProgram.rh2EventCount;
        Iterator<CObject> i = objects.iterator();
        if (!i.hasNext()) {
            return;
        }
        int prevNumber = i.next().hoNumber;
        pObjectInfo.oilListSelected = (short) prevNumber;
        while (i.hasNext()) {
            int currentNumber = i.next().hoNumber;
            if (this.ObjectList[prevNumber] != null) {
                this.ObjectList[prevNumber].hoNextSelected = (short) currentNumber;
                prevNumber = currentNumber;
            }
        }
        if (this.ObjectList[prevNumber] != null) {
            this.ObjectList[prevNumber].hoNextSelected = (short) -1;
        }
    }

    public boolean filterObjects(Object rdPtr, int OiList, boolean negate, Filter filter) {
        if ((32768 & OiList) != 0) {
            return filterQualifierObjects(rdPtr, OiList & 32767, negate, filter) ^ negate;
        }
        return filterNonQualifierObjects(rdPtr, OiList & 32767, negate, filter) ^ negate;
    }

    public boolean filterQualifierObjects(Object rdPtr, int OiList, boolean negate, Filter filter) {
        CQualToOiList CurrentQualToOi = this.QualToOiList[OiList];
        boolean hasSelected = false;
        int length = CurrentQualToOi.qoiList.length;
        for (int i = 0; i < length; i += 2) {
            short s = CurrentQualToOi.qoiList[i + 1];
            if (s < 0) {
                break;
            }
            hasSelected = (hasSelected) | filterNonQualifierObjects(rdPtr, s, negate, filter);
        }
        return hasSelected;
    }

    public boolean filterNonQualifierObjects(Object rdPtr, int OiList, boolean negate, Filter filter) {
        boolean z;
        CObjInfo pObjectInfo = this.OiList[OiList];
        if (pObjectInfo == null) {
            return false;
        }
        boolean hasSelected = false;
        if (pObjectInfo.oilEventCount != this.eventProgram.rh2EventCount) {
            selectAll(OiList);
        }
        if (pObjectInfo.oilNumOfSelected <= 0) {
            return false;
        }
        int firstSelected = -1;
        int count = 0;
        int current = pObjectInfo.oilListSelected;
        CObject previous = null;
        while ((Integer.MIN_VALUE & current) == 0) {
            CObject pObject = this.ObjectList[current];
            if (pObject != null) {
                boolean filterResult = filter.filter(rdPtr, pObject);
                boolean useObject = filterResult ^ negate;
                boolean z2 = true;
                if (!hasSelected) {
                    z = false;
                } else {
                    z = true;
                }
                if (!useObject) {
                    z2 = false;
                }
                hasSelected = z | z2;
                if (useObject) {
                    if (firstSelected == -1) {
                        firstSelected = current;
                    }
                    if (previous != null) {
                        previous.hoNextSelected = (short) current;
                    }
                    previous = pObject;
                    count++;
                }
                current = pObject.hoNextSelected;
            }
        }
        if (previous != null) {
            previous.hoNextSelected = (short) -1;
        }
        pObjectInfo.oilListSelected = (short) firstSelected;
        pObjectInfo.oilNumOfSelected = count;
        return hasSelected;
    }

    public int getNumberOfSelected(int OiList) {
        if ((32768 & OiList) != 0) {
            int numberSelected = 0;
            CQualToOiList CurrentQualToOi = this.QualToOiList[OiList & 32767];
            int length = CurrentQualToOi.qoiList.length;
            for (int i = 0; i < length; i += 2) {
                short s = CurrentQualToOi.qoiList[i + 1];
                if (s < 0) {
                    break;
                }
                CObjInfo CurrentOi = GetOILFromOI(s);
                if (CurrentOi == null) {
                    return 0;
                }
                numberSelected += CurrentOi.oilNumOfSelected;
            }
            return numberSelected;
        }
        CObjInfo pObjectInfo = this.OiList[OiList];
        if (pObjectInfo == null) {
            return 0;
        }
        return pObjectInfo.oilNumOfSelected;
    }

    public boolean objectIsOfType(CObject obj, int OiList) {
        short s;
        CObjInfo CurrentOi;
        if ((32768 & OiList) == 0) {
            return obj.hoOi == this.run.rhOiList[OiList].oilOi;
        }
        CQualToOiList CurrentQualToOi = this.QualToOiList[OiList & 32767];
        for (int i = 0; i < CurrentQualToOi.qoiList.length && (s = CurrentQualToOi.qoiList[i + 1]) >= 0 && (CurrentOi = this.run.rhOiList[s]) != null; i += 2) {
            if (CurrentOi.oilOi == obj.hoOi) {
                return true;
            }
        }
        return false;
    }

    CObjInfo GetOILFromOI(int Oi) {
        for (int i = 0; i < this.run.rhMaxOI; i++) {
            CObjInfo oil = this.OiList[i];
            if (oil.oilOi == Oi) {
                return oil;
            }
        }
        return null;
    }
}
