package Events;

import Actions.CAct;
import Application.CRunApp;
import Banks.CImage;
import Banks.IEnum;
import Conditions.CCnd;
import Expressions.CExpOi;
import Expressions.EXP_LONG;
import Expressions.EXP_LOOPINDEXOPT;
import Expressions.EXP_STRING;
import Frame.CLO;
import Movements.CMoveDef;
import Movements.CMoveDefExtension;
import OI.COI;
import OI.CObjectCommon;
import Objects.CActive;
import Objects.CObject;
import Params.CCreate;
import Params.CParam;
import Params.CParamExpression;
import Params.CPosition;
import Params.PARAM_CHILDEVENT;
import Params.PARAM_EVERY;
import Params.PARAM_GROUP;
import Params.PARAM_GROUPOINTER;
import Params.PARAM_INT;
import Params.PARAM_OBJECT;
import Params.PARAM_SAMPLE;
import Params.PARAM_SHORT;
import Params.PARAM_TIME;
import Params.PARAM_ZONE;
import RunLoop.CObjInfo;
import RunLoop.CRun;
import RunLoop.TimerEvents;
import Sprites.CSprite;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.internal.view.SupportMenu;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.ShortCompanionObject;

/* JADX INFO: loaded from: classes8.dex */
public class CEventProgram implements IEnum {
    public static final short CNDIDX_EXTONLOOP_INTERNAL_FIRST = 52;
    public static final short CNDIDX_EXTONLOOP_INTERNAL_LAST = 80;
    public static final short CNDIDX_EXTONLOOP_INTERNAL_LAST_ONLYACTIVEOBJECTS = 279;
    public static final short CNDIDX_EXTONLOOP_INTERNAL_MAXNUMBER = 29;
    public static final short CNDIDX_EXTONLOOP_INTERNAL_MAXNUMBER_ONLYACTIVEOBJECTS = 224;
    public static final int EVENTOPTION_BREAKCHILD = 1;
    public static final short EVENTS_EXTBASE = 80;
    public static final short NUMBER_OF_ACTIVEOBJECT_CONDITIONS = 4;
    public static final int PARAMCLICK_DOUBLE = 256;
    public CEventGroup[] events;
    int qualOilPos;
    int qualOilPos2;
    int qualOilPtr;
    int qualOilPtr2;
    public short rh1stObjectNumber;
    public CObject rh2EventPos;
    public int rh2EventPosOiList;
    public CObject rh2EventPrev;
    public CObjInfo rh2EventPrevOiList;
    public int rh2EventQualPosNum;
    public short rh2EventType;
    public int rh3CurrentMenu;
    public int rh4EventCountOR;
    public int rh4TimerEventsBase;
    public CObject rh4_2ndObject;
    public int rhCurCode;
    public short rhCurObjectNumber;
    public short rhCurOi;
    public int rhCurParam0;
    public int rhCurParam1;
    public String rhCurParamString;
    public CEventGroup rhEventGroup;
    public CRun rhPtr = null;
    public short maxObjects = 0;
    public short maxOi = 0;
    public short nPlayers = 0;
    public short[] nConditions = new short[17];
    public short nQualifiers = 0;
    public int nEvents = 0;
    public CLoadQualifiers[] qualifiers = null;
    public CQualToOiList[] qualToOiList = null;
    public int[] listPointers = null;
    public CEventGroup[] eventPointersGroup = null;
    public short[] eventPointersCnd = null;
    public short[] limitBuffer = null;
    public int[] rhEvents = new int[8];
    public boolean rhEventAlways = false;
    short[] colBuffer = null;
    public boolean rh4CheckDoneInstart = false;
    public int[] rh4PickFlags = new int[4];
    public boolean rh2ActionLoop = false;
    public boolean rh2ActionOn = false;
    public boolean rh2EnablePick = false;
    public int rh2EventCount = 0;
    public int rh2ActionCount = 0;
    public int rh2ActionLoopCount = 0;
    public boolean rh4ConditionsFalse = false;
    public boolean rh3DoStop = false;
    public CQualToOiList rh2EventQualPos = null;
    public int evtNSelectedObjects = 0;
    public boolean repeatFlag = false;
    public short rh2CurrentClick = -1;
    public boolean bReady = false;
    public ArrayList<CObject> rh2ShuffleBuffer = null;
    public ArrayList<CPushedEvent> rh2PushedEvents = null;
    public boolean rh2ActionEndRoutine = false;
    public boolean callEndForEach = false;
    public boolean complexOnLoop = false;
    public PARAM_CHILDEVENT childEventParam = null;
    public ArrayList<Map<CObjInfo, ArrayList<Integer>>> childEventSelectionStack = new ArrayList<>();
    public int defaultEvgFlagsMask = -24256;
    public CQualToOiList[] qualToOiListFull = null;
    public CAct rh4ActionStart = null;
    public int numberOfIndexedFastLoops = 0;

    boolean bts(int[] array, int index) {
        int d = index / 32;
        int mask = 1 << (index & 31);
        boolean b = (array[d] & mask) != 0;
        array[d] = array[d] | mask;
        return b;
    }

    public CObject evt_FirstObjectFromType(short nType) {
        CObject pHo;
        this.rh2EventType = nType;
        if (nType == -1) {
            CObject pHoStore = null;
            boolean bStore = true;
            int rhPtr_rhOiList_length = this.rhPtr.rhOiList.length;
            for (int oil = 0; oil < rhPtr_rhOiList_length; oil++) {
                CObjInfo poil = this.rhPtr.rhOiList[oil];
                if (!bts(this.rh4PickFlags, poil.oilType) && (pHo = evt_SelectAllFromType(poil.oilType, bStore)) != null) {
                    pHoStore = pHo;
                    bStore = false;
                }
            }
            if (pHoStore != null) {
                return pHoStore;
            }
        } else if (!bts(this.rh4PickFlags, nType)) {
            return evt_SelectAllFromType(nType, true);
        }
        int oil2 = 0;
        do {
            CObjInfo oilPtr = this.rhPtr.rhOiList[oil2];
            if (((nType != -1 && oilPtr.oilType == nType) || nType == -1) && oilPtr.oilListSelected >= 0) {
                CObject pHo2 = this.rhPtr.rhObjectList[oilPtr.oilListSelected];
                this.rh2EventPrev = null;
                this.rh2EventPrevOiList = oilPtr;
                this.rh2EventPos = pHo2;
                this.rh2EventPosOiList = oil2;
                return pHo2;
            }
            oil2++;
        } while (oil2 < this.rhPtr.rhMaxOI);
        return null;
    }

    public CObject evt_NextObjectFromType() {
        CObject pHo = this.rh2EventPos;
        if (pHo == null) {
            CObjInfo oilPtr = this.rhPtr.rhOiList[this.rh2EventPosOiList];
            if (oilPtr.oilListSelected >= 0) {
                CObject pHo2 = this.rhPtr.rhObjectList[oilPtr.oilListSelected];
                this.rh2EventPrev = null;
                this.rh2EventPrevOiList = oilPtr;
                this.rh2EventPos = pHo2;
                return pHo2;
            }
        }
        if (pHo != null && pHo.hoNextSelected >= 0) {
            this.rh2EventPrev = pHo;
            this.rh2EventPrevOiList = null;
            CObject pHo3 = this.rhPtr.rhObjectList[pHo.hoNextSelected];
            this.rh2EventPos = pHo3;
            return pHo3;
        }
        int oil = this.rh2EventPosOiList;
        while (true) {
            oil++;
            if (oil >= this.rhPtr.rhMaxOI) {
                return null;
            }
            CObjInfo oilPtr2 = this.rhPtr.rhOiList[oil];
            if (((this.rh2EventType != -1 && oilPtr2.oilType == this.rh2EventType) || this.rh2EventType == -1) && oilPtr2.oilListSelected >= 0) {
                CObject pHo4 = this.rhPtr.rhObjectList[oilPtr2.oilListSelected];
                this.rh2EventPrev = null;
                this.rh2EventPrevOiList = oilPtr2;
                this.rh2EventPos = pHo4;
                this.rh2EventPosOiList = oil;
                return pHo4;
            }
        }
    }

    public CObject evt_SelectAllFromType(short nType, boolean bStore) {
        CObject pHo;
        int first = -1;
        int evtCount = this.rh2EventCount;
        int oil = 0;
        do {
            CObjInfo oilPtr = this.rhPtr.rhOiList[oil];
            if (oilPtr.oilType == nType && oilPtr.oilEventCount != evtCount) {
                oilPtr.oilEventCount = evtCount;
                if (this.rh4ConditionsFalse) {
                    oilPtr.oilListSelected = (short) -1;
                    oilPtr.oilNumOfSelected = 0;
                } else {
                    oilPtr.oilNumOfSelected = oilPtr.oilNObjects;
                    short num = oilPtr.oilObject;
                    if (num >= 0) {
                        if (first == -1 && bStore) {
                            first = num;
                            this.rh2EventPrev = null;
                            this.rh2EventPrevOiList = oilPtr;
                            this.rh2EventPosOiList = oil;
                        }
                        do {
                            CObject pHo2 = this.rhPtr.rhObjectList[num];
                            if (pHo2 == null) {
                                return null;
                            }
                            pHo2.hoNextSelected = pHo2.hoNumNext;
                            num = pHo2.hoNumNext;
                        } while (num >= 0);
                        num = oilPtr.oilObject;
                    }
                    oilPtr.oilListSelected = num;
                }
            }
            oil++;
        } while (oil < this.rhPtr.rhMaxOI);
        if (!bStore || first < 0 || (pHo = this.rhPtr.rhObjectList[first]) == null) {
            return null;
        }
        this.rh2EventPos = pHo;
        return pHo;
    }

    public CObject evt_FirstObject(short sEvtOiList) {
        this.evtNSelectedObjects = 0;
        this.rh2EventQualPos = null;
        this.rh2EventQualPosNum = -1;
        if (sEvtOiList < 0) {
            if (sEvtOiList == -1) {
                return null;
            }
            return qualProc(sEvtOiList);
        }
        CObjInfo oilPtr = this.rhPtr.rhOiList[sEvtOiList];
        if (oilPtr.oilEventCount == this.rh2EventCount) {
            if (oilPtr.oilListSelected < 0) {
                return null;
            }
            CObject pHo = this.rhPtr.rhObjectList[oilPtr.oilListSelected];
            this.rh2EventPrev = null;
            this.rh2EventPrevOiList = oilPtr;
            this.rh2EventPos = pHo;
            this.rh2EventPosOiList = sEvtOiList;
            this.evtNSelectedObjects = oilPtr.oilNumOfSelected;
            return pHo;
        }
        oilPtr.oilEventCount = this.rh2EventCount;
        if (this.rh4ConditionsFalse) {
            oilPtr.oilListSelected = (short) -1;
            oilPtr.oilNumOfSelected = 0;
            return null;
        }
        oilPtr.oilListSelected = oilPtr.oilObject;
        if (oilPtr.oilObject < 0) {
            oilPtr.oilNumOfSelected = 0;
            return null;
        }
        short num = oilPtr.oilObject;
        do {
            CObject pHo2 = this.rhPtr.rhObjectList[num];
            num = pHo2.hoNumNext;
            pHo2.hoNextSelected = num;
        } while (num >= 0);
        CObject pHo3 = this.rhPtr.rhObjectList[oilPtr.oilObject];
        this.rh2EventPrev = null;
        this.rh2EventPrevOiList = oilPtr;
        this.rh2EventPos = pHo3;
        this.rh2EventPosOiList = sEvtOiList;
        oilPtr.oilNumOfSelected = oilPtr.oilNObjects;
        this.evtNSelectedObjects = oilPtr.oilNumOfSelected;
        return pHo3;
    }

    CObject qualProc(short sEvtOiList) {
        int addCount;
        int count = 0;
        CQualToOiList pQoi = this.qualToOiList[sEvtOiList & ShortCompanionObject.MAX_VALUE];
        int pQoi_qoiList_length = pQoi.qoiList.length;
        for (int qoi = 0; qoi < pQoi_qoiList_length; qoi += 2) {
            short qoiList = pQoi.qoiList[qoi + 1];
            if (qoiList < 0) {
                break;
            }
            CObjInfo oilPtr = this.rhPtr.rhOiList[qoiList];
            if (oilPtr.oilEventCount == this.rh2EventCount) {
                addCount = 0;
                if (oilPtr.oilListSelected >= 0) {
                    addCount = oilPtr.oilNumOfSelected;
                    if (this.rh2EventQualPos == null) {
                        this.rh2EventQualPos = pQoi;
                        this.rh2EventQualPosNum = qoi;
                    }
                }
            } else {
                addCount = 0;
                oilPtr.oilEventCount = this.rh2EventCount;
                if (this.rh4ConditionsFalse) {
                    oilPtr.oilListSelected = (short) -1;
                    oilPtr.oilNumOfSelected = 0;
                } else {
                    oilPtr.oilListSelected = oilPtr.oilObject;
                    if (oilPtr.oilObject < 0) {
                        oilPtr.oilNumOfSelected = 0;
                    } else {
                        if (this.rh2EventQualPos == null) {
                            this.rh2EventQualPos = pQoi;
                            this.rh2EventQualPosNum = qoi;
                        }
                        short num = oilPtr.oilObject;
                        do {
                            CObject pHo = this.rhPtr.rhObjectList[num];
                            pHo.hoNextSelected = pHo.hoNumNext;
                            num = pHo.hoNumNext;
                        } while (num >= 0);
                        oilPtr.oilNumOfSelected = oilPtr.oilNObjects;
                        addCount = oilPtr.oilNObjects;
                    }
                }
            }
            count += addCount;
        }
        CQualToOiList pQoi2 = this.rh2EventQualPos;
        if (pQoi2 == null) {
            return null;
        }
        CObjInfo oilPtr2 = this.rhPtr.rhOiList[pQoi2.qoiList[this.rh2EventQualPosNum + 1]];
        this.rh2EventPrev = null;
        this.rh2EventPrevOiList = oilPtr2;
        CObject pHo2 = this.rhPtr.rhObjectList[oilPtr2.oilListSelected];
        this.rh2EventPos = pHo2;
        this.rh2EventPosOiList = pQoi2.qoiList[this.rh2EventQualPosNum + 1];
        this.evtNSelectedObjects = count;
        return pHo2;
    }

    public CObject evt_NextObject() {
        short noil;
        CObjInfo oilPtr;
        CObject pHo = this.rh2EventPos;
        if (pHo == null) {
            CObjInfo oilPtr2 = this.rhPtr.rhOiList[this.rh2EventPosOiList];
            if (oilPtr2.oilListSelected >= 0) {
                CObject pHo2 = this.rhPtr.rhObjectList[oilPtr2.oilListSelected];
                this.rh2EventPrev = null;
                this.rh2EventPrevOiList = oilPtr2;
                this.rh2EventPos = pHo2;
                return pHo2;
            }
        }
        if (pHo != null && pHo.hoNextSelected >= 0) {
            this.rh2EventPrev = pHo;
            this.rh2EventPrevOiList = null;
            CObject pHo3 = this.rhPtr.rhObjectList[pHo.hoNextSelected];
            this.rh2EventPos = pHo3;
            return pHo3;
        }
        if (this.rh2EventQualPos == null) {
            return null;
        }
        do {
            this.rh2EventQualPosNum += 2;
            if (this.rh2EventQualPosNum >= this.rh2EventQualPos.qoiList.length || (noil = this.rh2EventQualPos.qoiList[this.rh2EventQualPosNum + 1]) < 0) {
                return null;
            }
            oilPtr = this.rhPtr.rhOiList[noil];
        } while (oilPtr.oilListSelected < 0);
        this.rh2EventPrev = null;
        this.rh2EventPrevOiList = oilPtr;
        CObject pHo4 = this.rhPtr.rhObjectList[oilPtr.oilListSelected];
        this.rh2EventPos = pHo4;
        this.rh2EventPosOiList = this.rh2EventQualPos.qoiList[this.rh2EventQualPosNum + 1];
        return pHo4;
    }

    public void evt_AddCurrentQualifier(short qual) {
        CQualToOiList pQoi = this.qualToOiList[qual & ShortCompanionObject.MAX_VALUE];
        int pQoi_qoiList_length = pQoi.qoiList.length;
        for (int nq = 0; nq < pQoi_qoiList_length; nq += 2) {
            short noil = pQoi.qoiList[nq + 1];
            if (noil >= 0) {
                CObjInfo oilPtr = this.rhPtr.rhOiList[noil];
                if (oilPtr.oilEventCount != this.rh2EventCount) {
                    oilPtr.oilEventCount = this.rh2EventCount;
                    oilPtr.oilNumOfSelected = 0;
                    oilPtr.oilListSelected = (short) -1;
                }
            } else {
                return;
            }
        }
    }

    public void evt_DeleteCurrentQualifier(short qual) {
        CQualToOiList pQoi = this.qualToOiList[qual & ShortCompanionObject.MAX_VALUE];
        int pQoi_qoiList_length = pQoi.qoiList.length;
        for (int nq = 0; nq < pQoi_qoiList_length; nq += 2) {
            short noil = pQoi.qoiList[nq + 1];
            if (noil >= 0) {
                CObjInfo oilPtr = this.rhPtr.rhOiList[noil];
                oilPtr.oilEventCount = this.rh2EventCount;
                oilPtr.oilNumOfSelected = 0;
                oilPtr.oilListSelected = (short) -1;
            } else {
                return;
            }
        }
    }

    public void evt_DeleteCurrentObject() {
        this.rh2EventPos.hoOiList.oilNumOfSelected--;
        if (this.rh2EventPrev != null) {
            this.rh2EventPrev.hoNextSelected = this.rh2EventPos.hoNextSelected;
            this.rh2EventPos = this.rh2EventPrev;
        } else {
            this.rh2EventPrevOiList.oilListSelected = this.rh2EventPos.hoNextSelected;
            this.rh2EventPos = null;
        }
    }

    public void evt_AddCurrentObject(CObject pHo) {
        CObjInfo oilPtr = pHo.hoOiList;
        if (oilPtr.oilEventCount != this.rh2EventCount) {
            oilPtr.oilEventCount = this.rh2EventCount;
            oilPtr.oilListSelected = pHo.hoNumber;
            oilPtr.oilNumOfSelected = 1;
            pHo.hoNextSelected = (short) -1;
            return;
        }
        short oils = oilPtr.oilListSelected;
        if (oils < 0) {
            oilPtr.oilListSelected = pHo.hoNumber;
            oilPtr.oilNumOfSelected++;
            pHo.hoNextSelected = (short) -1;
            return;
        }
        while (pHo.hoNumber != oils) {
            CObject pHo1 = this.rhPtr.rhObjectList[oils];
            oils = pHo1.hoNextSelected;
            if (oils < 0) {
                pHo1.hoNextSelected = pHo.hoNumber;
                pHo.hoNextSelected = (short) -1;
                pHo.hoOiList.oilNumOfSelected++;
                return;
            }
        }
    }

    public void deselectThem(short oil) {
        CObjInfo poil = this.rhPtr.rhOiList[oil];
        poil.oilEventCount = this.rh2EventCount;
        poil.oilListSelected = (short) -1;
        poil.oilNumOfSelected = 0;
    }

    public void evt_ForceOneObject(short oil, CObject pHo) {
        if (oil >= 0) {
            deselectThem(oil);
        } else {
            if (oil == -1) {
                return;
            }
            CQualToOiList pqoi = this.qualToOiList[oil & ShortCompanionObject.MAX_VALUE];
            int pqoi_qoiList_length = pqoi.qoiList.length;
            for (int qoi = 0; qoi < pqoi_qoiList_length; qoi += 2) {
                short noil = pqoi.qoiList[qoi + 1];
                if (noil < 0) {
                    break;
                }
                deselectThem(noil);
            }
        }
        pHo.hoNextSelected = (short) -1;
        pHo.hoOiList.oilListSelected = pHo.hoNumber;
        pHo.hoOiList.oilNumOfSelected = 1;
        pHo.hoOiList.oilEventCount = this.rh2EventCount;
    }

    public void evt_DeselectObject(short oil) {
        if (oil >= 0) {
            CObjInfo poil = this.rhPtr.rhOiList[oil];
            poil.oilEventCount = this.rh2EventCount;
            poil.oilListSelected = (short) -1;
            poil.oilNumOfSelected = 0;
            return;
        }
        if (oil == -1) {
            return;
        }
        CQualToOiList pqoi = this.qualToOiList[oil & ShortCompanionObject.MAX_VALUE];
        int pqoi_qoiList_length = pqoi.qoiList.length;
        for (int qoi = 0; qoi < pqoi_qoiList_length; qoi += 2) {
            short oilq = pqoi.qoiList[qoi + 1];
            if (oilq >= 0) {
                CObjInfo poil2 = this.rhPtr.rhOiList[oilq];
                poil2.oilEventCount = this.rh2EventCount;
                poil2.oilListSelected = (short) -1;
                poil2.oilNumOfSelected = 0;
            } else {
                return;
            }
        }
    }

    public void evt_SelectObjects(short commonOil, ArrayList<CObject> hOList) {
        if (commonOil < 0) {
            evt_DeselectObject(commonOil);
        }
        short oilLast = -1;
        CObject pHoLast = null;
        for (int index = 0; index < hOList.size(); index++) {
            CObject pHo = hOList.get(index);
            CObjInfo poil = pHo.hoOiList;
            short oil = poil.oilIndex;
            if (oil != oilLast) {
                oilLast = oil;
                poil.oilEventCount = this.rh2EventCount;
                poil.oilListSelected = pHo.hoNumber;
                poil.oilNumOfSelected = 1;
                pHo.hoNextSelected = (short) -1;
            } else {
                poil.oilNumOfSelected++;
                pHoLast.hoNextSelected = pHo.hoNumber;
                pHo.hoNextSelected = (short) -1;
            }
            pHoLast = pHo;
        }
    }

    public void evt_DeleteCurrentType(short nType) {
        bts(this.rh4PickFlags, nType);
        for (int oil = 0; oil < this.rhPtr.rhMaxOI; oil++) {
            CObjInfo oilPtr = this.rhPtr.rhOiList[oil];
            if (oilPtr.oilType == nType) {
                oilPtr.oilEventCount = this.rh2EventCount;
                oilPtr.oilListSelected = (short) -1;
                oilPtr.oilNumOfSelected = 0;
            }
        }
    }

    public void evt_DeleteCurrent() {
        this.rh4PickFlags[0] = -1;
        this.rh4PickFlags[1] = -1;
        this.rh4PickFlags[2] = -1;
        this.rh4PickFlags[3] = -1;
        for (int oil = 0; oil < this.rhPtr.rhMaxOI; oil++) {
            CObjInfo oilPtr = this.rhPtr.rhOiList[oil];
            oilPtr.oilEventCount = this.rh2EventCount;
            oilPtr.oilListSelected = (short) -1;
            oilPtr.oilNumOfSelected = 0;
        }
    }

    void evt_MarkSelectedObjects() {
        for (int oil = 0; oil < this.rhPtr.rhMaxOI; oil++) {
            CObjInfo oilPtr = this.rhPtr.rhOiList[oil];
            if (oilPtr.oilEventCount == this.rh2EventCount) {
                if (oilPtr.oilEventCountOR != this.rh4EventCountOR) {
                    oilPtr.oilEventCountOR = this.rh4EventCountOR;
                    short num = oilPtr.oilObject;
                    while (num >= 0) {
                        CObject pHO = this.rhPtr.rhObjectList[num];
                        pHO.hoSelectedInOR = (byte) 0;
                        num = pHO.hoNumNext;
                    }
                }
                short num2 = oilPtr.oilListSelected;
                while (num2 >= 0) {
                    CObject pHO2 = this.rhPtr.rhObjectList[num2];
                    pHO2.hoSelectedInOR = (byte) 1;
                    num2 = pHO2.hoNextSelected;
                }
            }
        }
    }

    void evt_BranchSelectedObjects() {
        for (int oil = 0; oil < this.rhPtr.rhMaxOI; oil++) {
            CObjInfo oilPtr = this.rhPtr.rhOiList[oil];
            if (oilPtr.oilEventCountOR == this.rh4EventCountOR) {
                oilPtr.oilEventCount = this.rh2EventCount;
                short num = oilPtr.oilObject;
                CObject pHOPrev = null;
                boolean bResetNumOfSelected = true;
                while (num >= 0) {
                    CObject pHO = this.rhPtr.rhObjectList[num];
                    if (pHO.hoSelectedInOR != 0) {
                        if (bResetNumOfSelected) {
                            oilPtr.oilNumOfSelected = 0;
                            bResetNumOfSelected = false;
                        }
                        if (pHOPrev != null) {
                            pHOPrev.hoNextSelected = num;
                        } else {
                            oilPtr.oilListSelected = num;
                        }
                        pHO.hoNextSelected = (short) -1;
                        pHOPrev = pHO;
                        oilPtr.oilNumOfSelected++;
                    }
                    num = pHO.hoNumNext;
                }
            }
        }
    }

    public CObject get_ExpressionObjects(short expoi) {
        if (this.rh2ActionOn) {
            this.rh2EnablePick = false;
            return get_CurrentObjects(expoi);
        }
        if (expoi >= 0) {
            CObjInfo oilPtr = this.rhPtr.rhOiList[expoi];
            if (oilPtr.oilEventCount == this.rh2EventCount) {
                if (oilPtr.oilListSelected >= 0) {
                    return this.rhPtr.rhObjectList[oilPtr.oilListSelected];
                }
                if (oilPtr.oilObject < 0) {
                    return null;
                }
                return this.rhPtr.rhObjectList[oilPtr.oilObject];
            }
            if (oilPtr.oilObject < 0) {
                return null;
            }
            return this.rhPtr.rhObjectList[oilPtr.oilObject];
        }
        CQualToOiList pQoi = this.qualToOiList[expoi & ShortCompanionObject.MAX_VALUE];
        int qoi = 0;
        int pQoi_qoiList_length = pQoi.qoiList.length;
        if (0 >= pQoi_qoiList_length) {
            return null;
        }
        do {
            short noil = pQoi.qoiList[qoi + 1];
            if (noil < 0) {
                break;
            }
            CObjInfo oilPtr2 = this.rhPtr.rhOiList[noil];
            if (oilPtr2.oilEventCount == this.rh2EventCount && oilPtr2.oilListSelected >= 0) {
                return this.rhPtr.rhObjectList[oilPtr2.oilListSelected];
            }
            qoi += 2;
        } while (qoi < pQoi_qoiList_length);
        int qoi2 = 0;
        do {
            short noil2 = pQoi.qoiList[qoi2 + 1];
            if (noil2 < 0) {
                break;
            }
            CObjInfo oilPtr3 = this.rhPtr.rhOiList[noil2];
            if (oilPtr3.oilObject >= 0) {
                return this.rhPtr.rhObjectList[oilPtr3.oilObject];
            }
            qoi2 += 2;
        } while (qoi2 < pQoi_qoiList_length);
        return null;
    }

    public CObject get_ParamActionObjects(short qoil, CAct pAction) {
        this.rh2EnablePick = true;
        CObject pObject = get_CurrentObjects(qoil);
        if (pObject != null) {
            if (this.repeatFlag) {
                pAction.evtFlags = (byte) (pAction.evtFlags | 1);
                this.rh2ActionLoop = true;
                return pObject;
            }
            return pObject;
        }
        pAction.evtFlags = (byte) (pAction.evtFlags | CEvent.EVFLAGS_NOTDONEINSTART);
        return pObject;
    }

    public CObject get_ActionObjects(CAct pAction) {
        pAction.evtFlags = (byte) (pAction.evtFlags & (-17));
        this.rh2EnablePick = true;
        short qoil = pAction.evtOiList;
        CObject pObject = get_CurrentObjects(qoil);
        if (pObject != null) {
            if (this.repeatFlag) {
                pAction.evtFlags = (byte) (pAction.evtFlags | 1);
                this.rh2ActionLoop = true;
                return pObject;
            }
            return pObject;
        }
        pAction.evtFlags = (byte) (pAction.evtFlags | CEvent.EVFLAGS_NOTDONEINSTART);
        return pObject;
    }

    public CObject get_CurrentObjects(short qoil) {
        if (qoil >= 0) {
            return get_CurrentObject(qoil);
        }
        return get_CurrentObjectQualifier(qoil);
    }

    public CObject get_CurrentObject(short qoil) {
        CObjInfo oilPtr = this.rhPtr.rhOiList[qoil];
        if (oilPtr.oilActionCount != this.rh2ActionCount) {
            oilPtr.oilActionCount = this.rh2ActionCount;
            oilPtr.oilActionLoopCount = this.rh2ActionLoopCount;
            if (oilPtr.oilEventCount == this.rh2EventCount && oilPtr.oilListSelected >= 0) {
                oilPtr.oilCurrentOi = oilPtr.oilListSelected;
                CObject pHo = this.rhPtr.rhObjectList[oilPtr.oilListSelected];
                oilPtr.oilNext = pHo.hoNextSelected;
                if (pHo.hoNextSelected < 0) {
                    oilPtr.oilNextFlag = false;
                    oilPtr.oilCurrentRoutine = 1;
                    this.repeatFlag = false;
                    return pHo;
                }
                oilPtr.oilNextFlag = true;
                oilPtr.oilCurrentRoutine = 2;
                this.repeatFlag = true;
                return pHo;
            }
            if (this.rh2EnablePick && oilPtr.oilEventCount == this.rh2EventCount) {
                oilPtr.oilCurrentRoutine = 0;
                oilPtr.oilCurrentOi = -1;
                return null;
            }
            if (oilPtr.oilObject >= 0) {
                oilPtr.oilCurrentOi = oilPtr.oilObject;
                CObject pHo2 = this.rhPtr.rhObjectList[oilPtr.oilObject];
                if (pHo2 == null) {
                    oilPtr.oilCurrentRoutine = 0;
                    oilPtr.oilCurrentOi = -1;
                    return null;
                }
                if (pHo2.hoNumNext >= 0) {
                    oilPtr.oilNext = pHo2.hoNumNext;
                    oilPtr.oilNextFlag = true;
                    oilPtr.oilCurrentRoutine = 3;
                    this.repeatFlag = true;
                    return pHo2;
                }
                oilPtr.oilNextFlag = false;
                oilPtr.oilCurrentRoutine = 1;
                this.repeatFlag = false;
                return pHo2;
            }
            oilPtr.oilCurrentRoutine = 0;
            oilPtr.oilCurrentOi = -1;
            return null;
        }
        if (oilPtr.oilActionLoopCount != this.rh2ActionLoopCount) {
            oilPtr.oilActionLoopCount = this.rh2ActionLoopCount;
            switch (oilPtr.oilCurrentRoutine) {
                case 0:
                    this.repeatFlag = oilPtr.oilNextFlag;
                    return null;
                case 1:
                    CObject pHo3 = this.rhPtr.rhObjectList[oilPtr.oilCurrentOi];
                    this.repeatFlag = oilPtr.oilNextFlag;
                    return pHo3;
                case 2:
                    oilPtr.oilCurrentOi = oilPtr.oilNext;
                    CObject pHo4 = this.rhPtr.rhObjectList[oilPtr.oilNext];
                    if (pHo4 == null) {
                        return null;
                    }
                    short next = pHo4.hoNextSelected;
                    if (next < 0) {
                        oilPtr.oilNextFlag = false;
                        next = oilPtr.oilListSelected;
                    }
                    oilPtr.oilNext = next;
                    this.repeatFlag = oilPtr.oilNextFlag;
                    return pHo4;
                case 3:
                    oilPtr.oilCurrentOi = oilPtr.oilNext;
                    CObject pHo5 = this.rhPtr.rhObjectList[oilPtr.oilNext];
                    if (pHo5 == null) {
                        return null;
                    }
                    short next2 = pHo5.hoNumNext;
                    if (next2 < 0) {
                        oilPtr.oilNextFlag = false;
                        next2 = oilPtr.oilObject;
                    }
                    oilPtr.oilNext = next2;
                    this.repeatFlag = oilPtr.oilNextFlag;
                    return pHo5;
            }
        }
        if (oilPtr.oilCurrentOi < 0) {
            return null;
        }
        CObject pHo6 = this.rhPtr.rhObjectList[oilPtr.oilCurrentOi];
        this.repeatFlag = oilPtr.oilNextFlag;
        return pHo6;
    }

    public CObject get_CurrentObjectQualifier(short qoil) {
        CQualToOiList pqoi = this.qualToOiList[qoil & ShortCompanionObject.MAX_VALUE];
        if (pqoi.qoiActionCount != this.rh2ActionCount) {
            pqoi.qoiActionCount = this.rh2ActionCount;
            pqoi.qoiActionLoopCount = this.rh2ActionLoopCount;
            short num = qoi_GetFirstListSelected(pqoi);
            if (num >= 0) {
                pqoi.qoiCurrentOi = num;
                CObject pHo = this.rhPtr.rhObjectList[num];
                if (pHo == null) {
                    pqoi.qoiCurrentRoutine = 0;
                    pqoi.qoiCurrentOi = (short) -1;
                    return null;
                }
                short next = pHo.hoNextSelected;
                if (next < 0 && (next = qoi_GetNextListSelected(pqoi)) < 0) {
                    pqoi.qoiCurrentRoutine = 1;
                    pqoi.qoiNextFlag = false;
                    this.repeatFlag = false;
                    return pHo;
                }
                pqoi.qoiNext = next;
                pqoi.qoiCurrentRoutine = 2;
                pqoi.qoiNextFlag = true;
                this.repeatFlag = true;
                return pHo;
            }
            if (this.rh2EnablePick && pqoi.qoiSelectedFlag) {
                pqoi.qoiCurrentRoutine = 0;
                pqoi.qoiCurrentOi = (short) -1;
                return null;
            }
            short num2 = qoi_GetFirstList(pqoi);
            if (num2 >= 0) {
                pqoi.qoiCurrentOi = num2;
                CObject pHo2 = this.rhPtr.rhObjectList[num2];
                if (pHo2 != null) {
                    short num3 = pHo2.hoNumNext;
                    if (num3 < 0 && (num3 = qoi_GetNextList(pqoi)) < 0) {
                        pqoi.qoiCurrentRoutine = 1;
                        pqoi.qoiNextFlag = false;
                        this.repeatFlag = false;
                        return pHo2;
                    }
                    pqoi.qoiNext = num3;
                    pqoi.qoiCurrentRoutine = 3;
                    pqoi.qoiNextFlag = true;
                    this.repeatFlag = true;
                    return pHo2;
                }
            }
            pqoi.qoiCurrentRoutine = 0;
            pqoi.qoiCurrentOi = (short) -1;
            return null;
        }
        if (pqoi.qoiActionLoopCount != this.rh2ActionLoopCount) {
            pqoi.qoiActionLoopCount = this.rh2ActionLoopCount;
            switch (pqoi.qoiCurrentRoutine) {
                case 0:
                    this.repeatFlag = pqoi.qoiNextFlag;
                    return null;
                case 1:
                    CObject pHo3 = this.rhPtr.rhObjectList[pqoi.qoiCurrentOi];
                    this.repeatFlag = pqoi.qoiNextFlag;
                    return pHo3;
                case 2:
                    pqoi.qoiCurrentOi = pqoi.qoiNext;
                    CObject pHo4 = this.rhPtr.rhObjectList[pqoi.qoiNext];
                    if (pHo4 != null) {
                        short next2 = pHo4.hoNextSelected;
                        if (next2 < 0 && (next2 = qoi_GetNextListSelected(pqoi)) < 0) {
                            pqoi.qoiNextFlag = false;
                            next2 = qoi_GetFirstListSelected(pqoi);
                        }
                        pqoi.qoiNext = next2;
                    }
                    this.repeatFlag = pqoi.qoiNextFlag;
                    return pHo4;
                case 3:
                    pqoi.qoiCurrentOi = pqoi.qoiNext;
                    CObject pHo5 = this.rhPtr.rhObjectList[pqoi.qoiNext];
                    if (pHo5 != null) {
                        short next3 = pHo5.hoNumNext;
                        if (next3 < 0 && (next3 = qoi_GetNextList(pqoi)) < 0) {
                            pqoi.qoiNextFlag = false;
                            next3 = qoi_GetFirstList(pqoi);
                        }
                        pqoi.qoiNext = next3;
                    }
                    this.repeatFlag = pqoi.qoiNextFlag;
                    return pHo5;
            }
        }
        if (pqoi.qoiCurrentOi < 0) {
            return null;
        }
        CObject pHo6 = this.rhPtr.rhObjectList[pqoi.qoiCurrentOi];
        this.repeatFlag = pqoi.qoiNextFlag;
        return pHo6;
    }

    short qoi_GetNextListSelected(CQualToOiList pqoi) {
        if (pqoi.qoiList == null) {
            return (short) -1;
        }
        int pqoi_qoiList_length = pqoi.qoiList.length;
        for (int pos = pqoi.qoiActionPos; pos < pqoi_qoiList_length; pos += 2) {
            short qoil = pqoi.qoiList[pos + 1];
            if (qoil < 0) {
                break;
            }
            CObjInfo oilPtr = this.rhPtr.rhOiList[qoil];
            if (oilPtr.oilEventCount == this.rh2EventCount) {
                pqoi.qoiSelectedFlag = true;
                if (oilPtr.oilListSelected >= 0) {
                    pqoi.qoiActionPos = (short) (pos + 2);
                    return oilPtr.oilListSelected;
                }
            }
        }
        return (short) -1;
    }

    short qoi_GetFirstListSelected(CQualToOiList pqoi) {
        pqoi.qoiActionPos = (short) 0;
        pqoi.qoiSelectedFlag = false;
        return qoi_GetNextListSelected(pqoi);
    }

    short qoi_GetNextList(CQualToOiList pqoi) {
        if (pqoi.qoiList == null) {
            return (short) -1;
        }
        int pqoi_qoiList_length = pqoi.qoiList.length;
        for (int pos = pqoi.qoiActionPos; pos < pqoi_qoiList_length; pos += 2) {
            short qoil = pqoi.qoiList[pos + 1];
            if (qoil < 0) {
                break;
            }
            CObjInfo oilPtr = this.rhPtr.rhOiList[qoil];
            if (oilPtr.oilObject >= 0) {
                pqoi.qoiActionPos = (short) (pos + 2);
                return oilPtr.oilObject;
            }
        }
        return (short) -1;
    }

    short qoi_GetFirstList(CQualToOiList pqoi) {
        pqoi.qoiActionPos = (short) 0;
        return qoi_GetNextList(pqoi);
    }

    public void evt_SaveSelectedObjects(short[] oiOilList, Map<CObjInfo, ArrayList<Integer>> selectedObjects) {
        for (int n = 0; n < oiOilList.length; n += 2) {
            short oil = oiOilList[n + 1];
            CObjInfo poil = this.rhPtr.rhOiList[oil];
            if (poil.oilEventCount == this.rh2EventCount) {
                ArrayList<Integer> selectedInstances = selectedObjects.get(poil);
                if (selectedInstances != null) {
                    selectedInstances.clear();
                } else {
                    selectedInstances = new ArrayList<>();
                    selectedObjects.put(poil, selectedInstances);
                }
                short num = poil.oilListSelected;
                while (num >= 0) {
                    CObject pHoFound = this.rhPtr.rhObjectList[num];
                    if (pHoFound == null) {
                        break;
                    }
                    if ((pHoFound.hoFlags & 1) == 0 || (this.rhPtr.rhApp.hdr2Options2 & 4) != 0) {
                        selectedInstances.add(Integer.valueOf(num));
                    }
                    num = pHoFound.hoNextSelected;
                }
            }
        }
    }

    public void evt_RestoreSelectedObjects(short[] oiOilList, Map<CObjInfo, ArrayList<Integer>> selectedObjects) {
        CObject pHoPrev;
        for (int n = 0; n < oiOilList.length; n += 2) {
            short oil = oiOilList[n + 1];
            CObjInfo poil = this.rhPtr.rhOiList[oil];
            ArrayList<Integer> selectedInstances = selectedObjects.get(poil);
            if (selectedInstances != null) {
                int selectedInstancesSize = selectedInstances.size();
                poil.oilEventCount = this.rh2EventCount;
                poil.oilListSelected = (short) -1;
                poil.oilNumOfSelected = 0;
                if (selectedInstancesSize > 0 && (pHoPrev = this.rhPtr.rhObjectList[selectedInstances.get(0).intValue()]) != null) {
                    poil.oilListSelected = selectedInstances.get(0).shortValue();
                    poil.oilNumOfSelected++;
                    for (int j = 1; j < selectedInstancesSize; j++) {
                        short num = selectedInstances.get(j).shortValue();
                        CObject pHo = this.rhPtr.rhObjectList[num];
                        if (pHo == null) {
                            break;
                        }
                        if ((pHo.hoFlags & 1) == 0 || (this.rhPtr.rhApp.hdr2Options2 & 4) != 0) {
                            pHoPrev.hoNextSelected = num;
                            poil.oilNumOfSelected++;
                        }
                        pHoPrev = pHo;
                    }
                    pHoPrev.hoNextSelected = (short) -1;
                }
            }
        }
    }

    public void executeChildEvents(PARAM_CHILDEVENT eventParam) {
        int newIdx = this.childEventSelectionStack.size();
        Map<CObjInfo, ArrayList<Integer>> selectedObjects = new HashMap<>();
        if (newIdx > 0) {
            Map<CObjInfo, ArrayList<Integer>> prevSelectedObjects = this.childEventSelectionStack.get(newIdx - 1);
            for (CObjInfo poil : prevSelectedObjects.keySet()) {
                ArrayList<Integer> selectedInstances = new ArrayList<>(prevSelectedObjects.get(poil));
                selectedObjects.put(poil, selectedInstances);
            }
        }
        evt_SaveSelectedObjects(eventParam.ois, selectedObjects);
        this.childEventSelectionStack.add(selectedObjects);
        computeEventList(eventParam.evgOffsetList, null);
        this.childEventSelectionStack.remove(newIdx);
    }

    public void handle_GlobalEvents(int code) {
        int type = -((short) (65535 & code));
        int cond = -((short) (code >>> 16));
        int num = this.listPointers[this.rhEvents[type] + cond];
        if (num != 0) {
            computeEventList(num, null);
        }
    }

    public boolean handle_Event(CObject pHo, int code) {
        this.rhCurCode = code;
        int cond = -((short) (code >>> 16));
        int num = this.listPointers[pHo.hoEvents + cond];
        if (num != 0) {
            computeEventList(num, pHo);
            return true;
        }
        return false;
    }

    public void handle_TimerEvents() {
        boolean bDelete = false;
        for (TimerEvents pEvent = this.rhPtr.rh4TimerEvents; pEvent != null; pEvent = pEvent.next) {
            if (this.rhPtr.rhTimer >= pEvent.timer) {
                if (pEvent.type == 0) {
                    this.rhPtr.rhEvtProg.rhCurParamString = pEvent.name;
                    int num = this.listPointers[this.rhEvents[4] + 6];
                    if (num != 0) {
                        computeEventList(num, null);
                    }
                    pEvent.bDelete = true;
                    bDelete = true;
                } else {
                    if (pEvent.timerPosition == 0) {
                        pEvent.timerPosition = this.rhPtr.rhTimer;
                    }
                    while (this.rhPtr.rhTimer >= pEvent.timerPosition) {
                        this.rhPtr.rhEvtProg.rhCurParamString = pEvent.name;
                        this.rhPtr.rhEvtProg.rhCurParam0 = pEvent.index;
                        int num2 = this.listPointers[this.rhEvents[4] + 6];
                        if (num2 != 0) {
                            computeEventList(num2, null);
                        }
                        pEvent.index++;
                        pEvent.loops--;
                        if (pEvent.loops == 0) {
                            pEvent.bDelete = true;
                            bDelete = true;
                            break;
                        }
                        pEvent.timerPosition += pEvent.timerNext;
                    }
                }
            }
        }
        if (bDelete) {
            TimerEvents pEvent2 = this.rhPtr.rh4TimerEvents;
            TimerEvents pPrevious = null;
            while (pEvent2 != null) {
                TimerEvents pNext = pEvent2.next;
                if (pEvent2.bDelete) {
                    if (pPrevious == null) {
                        this.rhPtr.rh4TimerEvents = pNext;
                    } else {
                        pPrevious.next = pNext;
                    }
                } else {
                    pPrevious = pEvent2;
                }
                pEvent2 = pNext;
            }
        }
    }

    public void compute_TimerEvents() {
        if (this.listPointers == null || this.rhEvents == null) {
            return;
        }
        if ((this.rhPtr.rhGameFlags & 16) != 0) {
            int num = this.listPointers[this.rhEvents[3] + 1];
            if (num != 0) {
                this.listPointers[this.rhEvents[3] + 1] = -1;
                computeEventList(num, null);
                this.rh4CheckDoneInstart = true;
                return;
            }
            return;
        }
        int num2 = this.listPointers[this.rhEvents[4] + 3];
        if (num2 != 0) {
            computeEventList(num2, null);
        }
        int num3 = this.listPointers[this.rhEvents[3] + 1];
        if (num3 != 0) {
            if (this.rh4CheckDoneInstart) {
                CEventGroup evgGroup = null;
                int num4 = num3;
                do {
                    CEventGroup evgPtr = this.eventPointersGroup[num4];
                    if (evgPtr != evgGroup) {
                        evgGroup = evgPtr;
                        int evgPtr_size = evgPtr.evgNCond + evgPtr.evgNAct;
                        for (int count = evgPtr.evgNCond; count < evgPtr_size; count++) {
                            CEvent evtPtr = evgPtr.evgEvents[count];
                            if ((evtPtr.evtFlags & CEvent.EVFLAGS_NOTDONEINSTART) == 0) {
                                evtPtr.evtFlags = (byte) (evtPtr.evtFlags | 8);
                            }
                        }
                    }
                    num4++;
                } while (this.eventPointersGroup[num4] != null);
            }
            computeEventList(num3, null);
            this.listPointers[this.rhEvents[3] + 1] = 0;
            if (this.rh4CheckDoneInstart) {
                CEventGroup evgGroup2 = null;
                int num5 = num3;
                do {
                    CEventGroup evgPtr2 = this.eventPointersGroup[num5];
                    if (evgPtr2 != evgGroup2) {
                        evgGroup2 = evgPtr2;
                        int evgPtr_size2 = evgPtr2.evgNCond + evgPtr2.evgNAct;
                        for (int count2 = evgPtr2.evgNCond; count2 < evgPtr_size2; count2++) {
                            CEvent evtPtr2 = evgPtr2.evgEvents[count2];
                            evtPtr2.evtFlags = (byte) (evtPtr2.evtFlags & (-9));
                        }
                    }
                    num5++;
                } while (this.eventPointersGroup[num5] != null);
                this.rh4CheckDoneInstart = false;
            }
        }
        int num6 = this.listPointers[this.rhEvents[4] + 2];
        if (num6 != 0) {
            computeEventList(num6, null);
        }
        int num7 = this.listPointers[this.rhEvents[4] + 1];
        if (num7 != 0) {
            computeEventList(num7, null);
        }
    }

    public void restartTimerEvents() {
        int time = (int) this.rhPtr.rhTimer;
        int num = this.listPointers[this.rhEvents[4] + 3];
        if (num != 0) {
            do {
                CEventGroup evgPtr = this.eventPointersGroup[num];
                CEvent evtPtr = evgPtr.evgEvents[this.eventPointersCnd[num]];
                evtPtr.evtFlags = (byte) (evtPtr.evtFlags | 2);
                PARAM_TIME p = (PARAM_TIME) evtPtr.evtParams[0];
                if (p.timer > time) {
                    evtPtr.evtFlags = (byte) (evtPtr.evtFlags & (-3));
                }
                num++;
            } while (this.eventPointersGroup[num] != null);
        }
    }

    public void computeEventFastLoopList(CEventGroup[] pointers) {
        int num = 0;
        do {
            CEventGroup evgPtr = pointers[num];
            if (evgPtr != null) {
                if ((evgPtr.evgFlags & 16384) == 0) {
                    this.rhEventGroup = evgPtr;
                    this.rh4PickFlags[0] = 0;
                    this.rh4PickFlags[1] = 0;
                    this.rh4PickFlags[2] = 0;
                    this.rh4PickFlags[3] = 0;
                    this.rh2EventCount++;
                    int count = 1;
                    while (count < evgPtr.evgNCond && ((CCnd) evgPtr.evgEvents[count]).eva2(this.rhPtr)) {
                        count++;
                    }
                    if (count == evgPtr.evgNCond) {
                        call_Actions(evgPtr);
                    }
                }
                num++;
            }
        } while (pointers[num] != null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void computeEventList(int i, CObject cObject) {
        boolean z;
        this.rh3DoStop = false;
        do {
            CEventGroup cEventGroup = this.eventPointersGroup[i];
            if (cEventGroup != null) {
                if ((cEventGroup.evgFlags & 16384) == 0) {
                    this.rhEventGroup = cEventGroup;
                    this.rh4PickFlags[0] = 0;
                    this.rh4PickFlags[1] = 0;
                    this.rh4PickFlags[2] = 0;
                    this.rh4PickFlags[3] = 0;
                    if ((cEventGroup.evgFlags & 1024) == 0) {
                        this.rh2EventCount++;
                        this.rh4ConditionsFalse = false;
                        int i2 = 0;
                        if (((CCnd) cEventGroup.evgEvents[0]).eva1(this.rhPtr, cObject)) {
                            do {
                                i2++;
                                if (i2 >= cEventGroup.evgNCond) {
                                    break;
                                }
                            } while (((CCnd) cEventGroup.evgEvents[i2]).eva2(this.rhPtr));
                        }
                        if (i2 == cEventGroup.evgNCond) {
                            if (this.rh3DoStop) {
                                if (cObject != null) {
                                    call_Stops(cObject);
                                }
                            } else {
                                call_Actions(cEventGroup);
                                if ((cEventGroup.evgFlags & 128) != 0) {
                                    return;
                                }
                            }
                        }
                        i++;
                    } else {
                        this.rh4EventCountOR++;
                        if ((cEventGroup.evgFlags & 4096) == 0) {
                            boolean z2 = false;
                            do {
                                this.rh2EventCount++;
                                this.rh4ConditionsFalse = false;
                                short s = this.eventPointersCnd[i];
                                if (!((CCnd) cEventGroup.evgEvents[s]).eva1(this.rhPtr, cObject)) {
                                    this.rh4ConditionsFalse = true;
                                }
                                while (true) {
                                    s++;
                                    if (s >= cEventGroup.evgNCond || cEventGroup.evgEvents[s].evtCode == -1507329) {
                                        break;
                                    } else if (!((CCnd) cEventGroup.evgEvents[s]).eva2(this.rhPtr)) {
                                        this.rh4ConditionsFalse = true;
                                    }
                                }
                                evt_MarkSelectedObjects();
                                if (!this.rh4ConditionsFalse) {
                                    z2 = true;
                                }
                                i++;
                                cEventGroup = this.eventPointersGroup[i];
                                if (cEventGroup == null) {
                                    break;
                                }
                            } while (cEventGroup == this.rhEventGroup);
                            if (z2) {
                                this.rh2EventCount++;
                                evt_BranchSelectedObjects();
                                z = (this.rhEventGroup.evgFlags & 128) != 0;
                                call_Actions(this.rhEventGroup);
                                if (z) {
                                    return;
                                }
                            }
                        } else {
                            this.rh4ConditionsFalse = false;
                            boolean z3 = false;
                            do {
                                this.rh2EventCount++;
                                boolean z4 = false;
                                short s2 = this.eventPointersCnd[i];
                                boolean zEva1 = ((CCnd) cEventGroup.evgEvents[s2]).eva1(this.rhPtr, cObject);
                                int i3 = s2;
                                if (zEva1) {
                                    while (true) {
                                        int i4 = i3 + 1;
                                        if (i4 >= cEventGroup.evgNCond || cEventGroup.evgEvents[i4].evtCode == -1572865) {
                                            break;
                                        }
                                        if (!((CCnd) cEventGroup.evgEvents[i4]).eva2(this.rhPtr)) {
                                            z4 = true;
                                            break;
                                        }
                                        i3 = i4;
                                    }
                                } else {
                                    z4 = true;
                                }
                                if (!z4) {
                                    evt_MarkSelectedObjects();
                                    z3 = true;
                                }
                                i++;
                                cEventGroup = this.eventPointersGroup[i];
                                if (cEventGroup == null) {
                                    break;
                                }
                            } while (cEventGroup == this.rhEventGroup);
                            if (z3) {
                                this.rh2EventCount++;
                                evt_BranchSelectedObjects();
                                z = (this.rhEventGroup.evgFlags & 128) != 0;
                                call_Actions(this.rhEventGroup);
                                if (z) {
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    i++;
                    if (this.eventPointersGroup[i] != null) {
                        CEventGroup cEventGroup2 = this.eventPointersGroup[i];
                        while (cEventGroup2 == cEventGroup) {
                            i++;
                            if (this.eventPointersGroup[i] == null) {
                                break;
                            } else {
                                cEventGroup2 = this.eventPointersGroup[i];
                            }
                        }
                    }
                }
            }
        } while (this.eventPointersGroup[i] != null);
    }

    void call_Actions(CEventGroup pEvg) {
        this.childEventParam = null;
        if ((pEvg.evgFlags & 30) != 0) {
            if ((pEvg.evgFlags & 16) != 0) {
                this.rh2ShuffleBuffer = new ArrayList<>();
            }
            if ((pEvg.evgFlags & 2) != 0) {
                int w_cx = this.rhPtr.rhLoopCount;
                int w_dx = pEvg.evgInhibit;
                pEvg.evgInhibit = w_cx;
                if (w_cx == w_dx || w_cx - 1 == w_dx) {
                    return;
                }
            }
            if ((pEvg.evgFlags & 4) != 0) {
                if (pEvg.evgInhibitCpt != 0) {
                    pEvg.evgInhibitCpt--;
                } else {
                    return;
                }
            }
            if ((pEvg.evgFlags & 8) != 0) {
                int dwt = ((int) this.rhPtr.rhTimer) / 10;
                int dwmax = pEvg.evgInhibitCpt;
                if (dwmax != 0 && dwt < dwmax) {
                    return;
                } else {
                    pEvg.evgInhibitCpt = pEvg.evgInhibit + dwt;
                }
            }
        }
        this.rh2ActionCount++;
        this.rh2ActionLoop = false;
        this.rh2ActionLoopCount = 0;
        this.rh2ActionOn = true;
        int count = 0;
        CAct actStart = this.rh4ActionStart;
        do {
            CAct actPtr = (CAct) pEvg.evgEvents[pEvg.evgNCond + count];
            if ((actPtr.evtFlags & (-120)) == 0) {
                this.rh4ActionStart = actPtr;
                actPtr.evtFlags = (byte) (actPtr.evtFlags & (-2));
                actPtr.execute(this.rhPtr);
            }
            count++;
        } while (count < pEvg.evgNAct);
        if (this.rh2ActionLoop) {
            do {
                this.rh2ActionLoop = false;
                this.rh2ActionLoopCount++;
                int count2 = 0;
                do {
                    CAct actPtr2 = (CAct) pEvg.evgEvents[pEvg.evgNCond + count2];
                    if ((actPtr2.evtFlags & 1) != 0) {
                        this.rh4ActionStart = actPtr2;
                        actPtr2.evtFlags = (byte) (actPtr2.evtFlags & (-2));
                        actPtr2.execute(this.rhPtr);
                    }
                    count2++;
                } while (count2 < pEvg.evgNAct);
            } while (this.rh2ActionLoop);
        }
        PARAM_CHILDEVENT tempChildEventParam = this.childEventParam;
        if ((pEvg.evgFlags & 128) != 0 && (pEvg.evgFlags & Short.MIN_VALUE) != 0) {
            tempChildEventParam = null;
        }
        this.childEventParam = null;
        this.rh2ActionOn = false;
        if (this.rh2ShuffleBuffer != null) {
            endShuffle();
        }
        if (this.callEndForEach) {
            endForEach();
        }
        if (tempChildEventParam != null) {
            executeChildEvents(tempChildEventParam);
        }
        this.rh4ActionStart = actStart;
    }

    void call_Stops(CObject pHo) {
        short nqoi;
        short oi = pHo.hoOi;
        this.rh2EventCount++;
        evt_AddCurrentObject(pHo);
        this.rh2ActionCount++;
        this.rh2ActionLoop = false;
        this.rh2ActionLoopCount = 0;
        this.rh2ActionOn = true;
        int count = 0;
        do {
            CAct actPtr = (CAct) this.rhEventGroup.evgEvents[this.rhEventGroup.evgNCond + count];
            int num = actPtr.evtCode & SupportMenu.CATEGORY_MASK;
            if (num == 262144 || num == 589824) {
                if (oi == actPtr.evtOi) {
                    actPtr.execute(this.rhPtr);
                } else {
                    short oil = actPtr.evtOiList;
                    if ((Short.MIN_VALUE & oil) != 0) {
                        CQualToOiList pq = this.qualToOiList[oil & ShortCompanionObject.MAX_VALUE];
                        for (int numOi = 0; numOi < pq.qoiList.length && (nqoi = pq.qoiList[numOi]) >= 0; numOi += 2) {
                            if (nqoi == oi) {
                                actPtr.execute(this.rhPtr);
                                break;
                            }
                        }
                    }
                }
            }
            count++;
        } while (count < this.rhEventGroup.evgNAct);
        this.rh2ActionOn = false;
    }

    void endShuffle() {
        int num2;
        ArrayList<CObject> localShuffleBuffer = this.rh2ShuffleBuffer;
        int rh2ShuffleBuffer_size = localShuffleBuffer.size();
        if (rh2ShuffleBuffer_size <= 1) {
            return;
        }
        int num1 = this.rhPtr.random((short) rh2ShuffleBuffer_size);
        do {
            num2 = this.rhPtr.random((short) rh2ShuffleBuffer_size);
        } while (num1 == num2);
        CObject pHo1 = localShuffleBuffer.get(num1);
        CObject pHo2 = localShuffleBuffer.get(num2);
        int x1 = pHo1.hoX;
        int y1 = pHo1.hoY;
        int x2 = pHo2.hoX;
        int y2 = pHo2.hoY;
        CRun.setXPosition(pHo1, x2);
        CRun.setYPosition(pHo1, y2);
        CRun.setXPosition(pHo2, x1);
        CRun.setYPosition(pHo2, y1);
        this.rh2ShuffleBuffer.clear();
        this.rh2ShuffleBuffer = null;
    }

    public boolean onCommand(short id) {
        if (this.rhPtr == null || this.rhPtr.rh2PauseCompteur != 0 || !this.bReady) {
            return false;
        }
        this.rhCurParam0 = id;
        this.rh3CurrentMenu = id;
        this.rhPtr.rh4MenuEaten = false;
        handle_GlobalEvents(-851969);
        return this.rhPtr.rh4MenuEaten;
    }

    public void onMouseButton(int b, int nClicks) {
        int x;
        int y;
        if (this.rhPtr == null) {
            return;
        }
        if (this.rhPtr.rh2PauseCompteur != 0) {
            wakeup(0);
        }
        if (!this.bReady) {
            return;
        }
        int mouse = b;
        if (nClicks == 2) {
            mouse += 256;
        }
        this.rhPtr.rh4TimeOut = 0;
        this.rhCurParam0 = mouse;
        this.rh2CurrentClick = (short) mouse;
        handle_GlobalEvents(-262150);
        handle_GlobalEvents(-327686);
        int mx = this.rhPtr.rhApp.mouseX;
        int my = this.rhPtr.rhApp.mouseY;
        ArrayList<CSprite> list = new ArrayList<>();
        CSprite spr = null;
        while (true) {
            spr = this.rhPtr.spriteGen.spriteCol_TestPoint(spr, (short) -1, mx, my, 0);
            if (spr == null) {
                break;
            } else {
                list.add(spr);
            }
        }
        int list_size = list.size();
        for (int count = 0; count < list_size; count++) {
            CSprite spr2 = list.get(count);
            CObject pHo = spr2.sprExtraInfo;
            if ((pHo.hoFlags & 1) == 0) {
                this.rhCurParam1 = pHo.hoOi;
                this.rh4_2ndObject = pHo;
                handle_GlobalEvents(-393222);
            }
        }
        int count2 = this.rhPtr.rhNObjects;
        CObject[] localObjectList = this.rhPtr.rhObjectList;
        for (CObject pHo2 : localObjectList) {
            if (pHo2 != null) {
                count2--;
                if ((pHo2.hoFlags & 36) == 0 && (x = pHo2.hoX - pHo2.hoImgXSpot) <= mx && pHo2.hoImgWidth + x > mx && ((y = pHo2.hoY - pHo2.hoImgYSpot) <= my && pHo2.hoImgHeight + y > my && (pHo2.hoFlags & 1) == 0)) {
                    this.rhCurParam1 = pHo2.hoOi;
                    this.rh4_2ndObject = pHo2;
                    handle_GlobalEvents(-393222);
                }
                if (count2 == 0) {
                    return;
                }
            }
        }
    }

    public void wakeup(int vk) {
        if (!this.bReady) {
            return;
        }
        if (this.rhPtr.rh2PauseCompteur != 0) {
            if (this.rhPtr.rh4PauseKey == -1) {
                this.rhPtr.resume();
                this.rhPtr.rh4EndOfPause = this.rhPtr.rhLoopCount;
                handle_GlobalEvents(-458755);
            }
            if (this.rhPtr.rh4PauseKey != 0 && this.rhPtr.rh4PauseKey == vk) {
                this.rhPtr.resume();
                this.rhPtr.rh4EndOfPause = this.rhPtr.rhLoopCount;
                handle_GlobalEvents(-458755);
                return;
            }
            return;
        }
        this.rhPtr.rh4TimeOut = 0;
    }

    public void onKeyDown(int vk) {
        if (this.rhPtr != null) {
            wakeup(vk);
            handle_GlobalEvents(-524294);
        }
    }

    public void onMouseMove() {
        if (this.rhPtr == null || !this.bReady || this.rhPtr.rh2PauseCompteur != 0) {
            return;
        }
        this.rhPtr.rh4TimeOut = 0;
    }

    boolean ctoCompare(PARAM_ZONE pZone, CObject pHo) {
        return pHo.hoImgWidth != 0 && pHo.hoImgHeight != 0 && pHo.hoX >= pZone.x1 && pHo.hoX < pZone.x2 && pHo.hoY >= pZone.y1 && pHo.hoY < pZone.y2;
    }

    public CObject count_ZoneTypeObjects(PARAM_ZONE pZone, int stop, short type) {
        int stop2 = stop + 1;
        this.evtNSelectedObjects = 0;
        int oil = 0;
        CObjInfo poilLoop = null;
        int rhPtr_rhOiList_length = this.rhPtr.rhOiList.length;
        while (true) {
            if (oil < rhPtr_rhOiList_length) {
                poilLoop = this.rhPtr.rhOiList[oil];
                if (type != 0 && (type == 0 || type != poilLoop.oilType)) {
                    oil++;
                }
            }
            if (oil == rhPtr_rhOiList_length) {
                return null;
            }
            CObjInfo poil = poilLoop;
            oil++;
            if (poil.oilEventCount != this.rh2EventCount) {
                if (this.rh4ConditionsFalse) {
                    continue;
                } else {
                    short num = poil.oilObject;
                    while (num >= 0) {
                        CObject pHo = this.rhPtr.rhObjectList[num];
                        if (pHo == null) {
                            return null;
                        }
                        if ((pHo.hoFlags & 1) == 0 && ctoCompare(pZone, pHo)) {
                            this.evtNSelectedObjects++;
                            if (this.evtNSelectedObjects == stop2) {
                                return pHo;
                            }
                        }
                        num = pHo.hoNumNext;
                    }
                }
            } else {
                short num2 = poil.oilListSelected;
                while (num2 >= 0) {
                    CObject pHo2 = this.rhPtr.rhObjectList[num2];
                    if (pHo2 == null) {
                        return null;
                    }
                    if ((pHo2.hoFlags & 1) == 0 && ctoCompare(pZone, pHo2)) {
                        this.evtNSelectedObjects++;
                        if (this.evtNSelectedObjects == stop2) {
                            return pHo2;
                        }
                    }
                    num2 = pHo2.hoNextSelected;
                }
            }
        }
    }

    public CObject count_ObjectsFromType(short type, int stop) {
        int stop2 = stop + 1;
        this.evtNSelectedObjects = 0;
        int oil = 0;
        CObjInfo poilLoop = null;
        CObjInfo[] localOilList = this.rhPtr.rhOiList;
        int rhPtr_rhOiList_length = localOilList.length;
        while (true) {
            if (oil < rhPtr_rhOiList_length) {
                poilLoop = localOilList[oil];
                if (type != 0 && (type == 0 || type != poilLoop.oilType)) {
                    oil++;
                }
            }
            if (oil == rhPtr_rhOiList_length) {
                return null;
            }
            CObject[] localObjectList = this.rhPtr.rhObjectList;
            CObjInfo poil = poilLoop;
            oil++;
            if (poil.oilEventCount != this.rh2EventCount) {
                if (this.rh4ConditionsFalse) {
                    continue;
                } else {
                    short num = poil.oilObject;
                    while (num >= 0) {
                        CObject pHo = localObjectList[num];
                        if (pHo == null) {
                            return null;
                        }
                        if ((pHo.hoFlags & 1) == 0) {
                            this.evtNSelectedObjects++;
                            if (this.evtNSelectedObjects == stop2) {
                                return pHo;
                            }
                        }
                        num = pHo.hoNumNext;
                    }
                }
            } else {
                short num2 = poil.oilListSelected;
                while (num2 >= 0) {
                    CObject pHo2 = localObjectList[num2];
                    if (pHo2 == null) {
                        return null;
                    }
                    if ((pHo2.hoFlags & 1) == 0) {
                        this.evtNSelectedObjects++;
                        if (this.evtNSelectedObjects == stop2) {
                            return pHo2;
                        }
                    }
                    num2 = pHo2.hoNextSelected;
                }
            }
        }
    }

    boolean czaCompare(PARAM_ZONE pZone, CObject pHo) {
        return pHo.hoX >= pZone.x1 && pHo.hoX < pZone.x2 && pHo.hoY >= pZone.y1 && pHo.hoY < pZone.y2;
    }

    public int select_ZoneTypeObjects(PARAM_ZONE p, short type) {
        int cpt = 0;
        int oil = 0;
        CObjInfo poilLoop = null;
        CObjInfo[] localOilList = this.rhPtr.rhOiList;
        CObject[] localObjectList = this.rhPtr.rhObjectList;
        int rhPtr_rhOiList_length = localOilList.length;
        while (true) {
            if (oil < rhPtr_rhOiList_length) {
                poilLoop = localOilList[oil];
                if (type != 0 && (type == 0 || type != poilLoop.oilType)) {
                    oil++;
                }
            }
            if (oil == rhPtr_rhOiList_length) {
                return cpt;
            }
            CObjInfo poil = poilLoop;
            oil++;
            if (poil.oilEventCount != this.rh2EventCount) {
                CObject pHoLoop = null;
                poil.oilNumOfSelected = 0;
                poil.oilEventCount = this.rh2EventCount;
                poil.oilListSelected = (short) -1;
                if (!this.rh4ConditionsFalse) {
                    short num = poil.oilObject;
                    while (num >= 0) {
                        CObject pHoFound = localObjectList[num];
                        if (pHoFound == null) {
                            break;
                        }
                        if ((pHoFound.hoFlags & 1) == 0 && czaCompare(p, pHoFound)) {
                            cpt++;
                            poil.oilNumOfSelected++;
                            pHoFound.hoNextSelected = (short) -1;
                            if (pHoLoop == null) {
                                poil.oilListSelected = pHoFound.hoNumber;
                            } else {
                                pHoLoop.hoNextSelected = pHoFound.hoNumber;
                            }
                            pHoLoop = pHoFound;
                        }
                        num = pHoFound.hoNumNext;
                    }
                }
            } else {
                CObject pHoLoop2 = null;
                short num2 = poil.oilListSelected;
                while (num2 >= 0) {
                    CObject pHoFound2 = localObjectList[num2];
                    if (pHoFound2 == null) {
                        break;
                    }
                    if ((pHoFound2.hoFlags & 1) == 0) {
                        if (!czaCompare(p, pHoFound2)) {
                            poil.oilNumOfSelected--;
                            if (pHoLoop2 == null) {
                                poil.oilListSelected = pHoFound2.hoNextSelected;
                            } else {
                                pHoLoop2.hoNextSelected = pHoFound2.hoNextSelected;
                            }
                        } else {
                            cpt++;
                            pHoLoop2 = pHoFound2;
                        }
                    }
                    num2 = pHoFound2.hoNextSelected;
                }
            }
        }
    }

    boolean losCompare(double x1, double y1, double x2, double y2, CObject pHo) {
        int xLeft = pHo.hoX - pHo.hoImgXSpot;
        int xRight = pHo.hoImgWidth + xLeft;
        int yTop = pHo.hoY - pHo.hoImgYSpot;
        int yBottom = pHo.hoImgHeight + yTop;
        if (x2 - x1 > y2 - y1) {
            double delta = (y2 - y1) / (x2 - x1);
            if (x2 > x1) {
                if (xRight < x1 || xLeft >= x2) {
                    return false;
                }
            } else if (xRight < x2 || xLeft >= x1) {
                return false;
            }
            int y = (int) (((((double) xLeft) - x1) * delta) + y1);
            if (y >= yTop && y < yBottom) {
                return true;
            }
            int y3 = (int) (((((double) xRight) - x1) * delta) + y1);
            return y3 >= yTop && y3 < yBottom;
        }
        double delta2 = (x2 - x1) / (y2 - y1);
        if (y2 > y1) {
            if (yBottom < y1 || yTop >= y2) {
                return false;
            }
        } else if (yBottom < y2 || yTop >= y1) {
            return false;
        }
        int x = (int) (((((double) yTop) - y1) * delta2) + x1);
        if (x >= xLeft && x < xRight) {
            return true;
        }
        int x3 = (int) (((((double) yTop) - y1) * delta2) + x1);
        return x3 >= xLeft && x3 < xRight;
    }

    public int select_LineOfSight(int x1, int y1, int x2, int y2) {
        CObject pHoLoop;
        int rhPtr_rhOiList_length;
        int oil;
        short s;
        CObjInfo[] localOilList;
        CObject[] localObjectList;
        CObjInfo poil;
        CObject pHoLoop2;
        CEventProgram cEventProgram = this;
        int cpt = 0;
        CObjInfo[] localOilList2 = cEventProgram.rhPtr.rhOiList;
        CObject[] localObjectList2 = cEventProgram.rhPtr.rhObjectList;
        int rhPtr_rhOiList_length2 = localOilList2.length;
        int oil2 = 0;
        while (oil2 < rhPtr_rhOiList_length2) {
            CObjInfo poil2 = localOilList2[oil2];
            if (poil2.oilEventCount != cEventProgram.rh2EventCount) {
                CObject pHoLoop3 = null;
                poil2.oilNumOfSelected = 0;
                poil2.oilEventCount = cEventProgram.rh2EventCount;
                short s2 = -1;
                poil2.oilListSelected = (short) -1;
                if (cEventProgram.rh4ConditionsFalse) {
                    rhPtr_rhOiList_length2 = rhPtr_rhOiList_length2;
                    oil2 = oil2;
                    localOilList2 = localOilList2;
                    localObjectList2 = localObjectList2;
                } else {
                    int cpt2 = cpt;
                    short num = poil2.oilObject;
                    while (num >= 0) {
                        CObject pHoFound = localObjectList2[num];
                        if (pHoFound == null) {
                            break;
                        }
                        if ((pHoFound.hoFlags & 1) != 0) {
                            rhPtr_rhOiList_length = rhPtr_rhOiList_length2;
                            oil = oil2;
                            s = s2;
                            localOilList = localOilList2;
                            localObjectList = localObjectList2;
                            poil = poil2;
                            pHoLoop2 = pHoLoop3;
                        } else {
                            rhPtr_rhOiList_length = rhPtr_rhOiList_length2;
                            oil = oil2;
                            double d = y2;
                            localObjectList = localObjectList2;
                            poil = poil2;
                            localOilList = localOilList2;
                            pHoLoop2 = pHoLoop3;
                            s = s2;
                            if (cEventProgram.losCompare(x1, y1, x2, d, pHoFound)) {
                                cpt2++;
                                poil.oilNumOfSelected++;
                                pHoFound.hoNextSelected = s;
                                if (pHoLoop2 == null) {
                                    poil.oilListSelected = pHoFound.hoNumber;
                                } else {
                                    pHoLoop2.hoNextSelected = pHoFound.hoNumber;
                                }
                                pHoLoop3 = pHoFound;
                            }
                            num = pHoFound.hoNumNext;
                            s2 = s;
                            poil2 = poil;
                            localObjectList2 = localObjectList;
                            rhPtr_rhOiList_length2 = rhPtr_rhOiList_length;
                            oil2 = oil;
                            localOilList2 = localOilList;
                            cEventProgram = this;
                            y2 = y2;
                        }
                        pHoLoop3 = pHoLoop2;
                        num = pHoFound.hoNumNext;
                        s2 = s;
                        poil2 = poil;
                        localObjectList2 = localObjectList;
                        rhPtr_rhOiList_length2 = rhPtr_rhOiList_length;
                        oil2 = oil;
                        localOilList2 = localOilList;
                        cEventProgram = this;
                        y2 = y2;
                    }
                    cpt = cpt2;
                }
            } else {
                rhPtr_rhOiList_length2 = rhPtr_rhOiList_length2;
                oil2 = oil2;
                localOilList2 = localOilList2;
                localObjectList2 = localObjectList2;
                CObject pHoLoop4 = null;
                int cpt3 = cpt;
                short num2 = poil2.oilListSelected;
                while (num2 >= 0) {
                    CObject pHoFound2 = localObjectList2[num2];
                    if (pHoFound2 == null) {
                        break;
                    }
                    if ((pHoFound2.hoFlags & 1) != 0) {
                        pHoLoop = pHoLoop4;
                    } else {
                        pHoLoop = pHoLoop4;
                        if (!losCompare(x1, y1, x2, y2, pHoFound2)) {
                            poil2.oilNumOfSelected--;
                            if (pHoLoop == null) {
                                poil2.oilListSelected = pHoFound2.hoNextSelected;
                            } else {
                                pHoLoop.hoNextSelected = pHoFound2.hoNextSelected;
                            }
                        } else {
                            cpt3++;
                            pHoLoop4 = pHoFound2;
                        }
                        num2 = pHoFound2.hoNextSelected;
                        x1 = x1;
                    }
                    pHoLoop4 = pHoLoop;
                    num2 = pHoFound2.hoNextSelected;
                    x1 = x1;
                }
                cpt = cpt3;
            }
            oil2++;
            cEventProgram = this;
            localObjectList2 = localObjectList2;
            rhPtr_rhOiList_length2 = rhPtr_rhOiList_length2;
            localOilList2 = localOilList2;
        }
        return cpt;
    }

    public int czoCountThem(short oil, PARAM_ZONE pZone) {
        int count = 0;
        CObject[] localObjectList = this.rhPtr.rhObjectList;
        CObjInfo poil = this.rhPtr.rhOiList[oil];
        if (poil.oilEventCount != this.rh2EventCount) {
            if (!this.rh4ConditionsFalse) {
                short num = poil.oilObject;
                while (num >= 0) {
                    CObject pHo = localObjectList[num];
                    if (pHo == null) {
                        return 0;
                    }
                    if ((pHo.hoFlags & 1) == 0 && czaCompare(pZone, pHo)) {
                        count++;
                    }
                    num = pHo.hoNumNext;
                }
            }
            return count;
        }
        short num2 = poil.oilListSelected;
        while (num2 >= 0) {
            CObject pHo2 = localObjectList[num2];
            if (pHo2 == null) {
                return 0;
            }
            if ((pHo2.hoFlags & 1) == 0 && czaCompare(pZone, pHo2)) {
                count++;
            }
            num2 = pHo2.hoNextSelected;
        }
        return count;
    }

    public int updateZoneCoordinates(CParam[] params, int n) {
        PARAM_ZONE p = (PARAM_ZONE) params[n];
        if (p.code == 72) {
            p.x1 = this.rhPtr.get_EventExpressionInt((CParamExpression) params[n + 1]);
            p.y1 = this.rhPtr.get_EventExpressionInt((CParamExpression) params[n + 2]);
            p.x2 = this.rhPtr.get_EventExpressionInt((CParamExpression) params[n + 3]);
            p.y2 = this.rhPtr.get_EventExpressionInt((CParamExpression) params[n + 4]);
            return 5;
        }
        return 1;
    }

    public int count_ZoneOneObject(short oil, PARAM_ZONE pZone) {
        if (oil >= 0) {
            return czoCountThem(oil, pZone);
        }
        if (oil == -1) {
            return 0;
        }
        CQualToOiList pqoi = this.qualToOiList[oil & ShortCompanionObject.MAX_VALUE];
        int count = 0;
        int pqoi_qoiList_length = pqoi.qoiList.length;
        for (int qoi = 0; qoi < pqoi_qoiList_length; qoi += 2) {
            short noil = pqoi.qoiList[qoi + 1];
            if (noil < 0) {
                break;
            }
            count += czoCountThem(noil, pZone);
        }
        return count;
    }

    CObject countThem(short oil, int stop) {
        CObject[] localObjectList = this.rhPtr.rhObjectList;
        CObjInfo poil = this.rhPtr.rhOiList[oil];
        if (poil.oilEventCount != this.rh2EventCount) {
            if (this.rh4ConditionsFalse) {
                this.evtNSelectedObjects = 0;
                return null;
            }
            short num = poil.oilObject;
            while (num >= 0) {
                CObject pHo = localObjectList[num];
                if (pHo == null) {
                    return null;
                }
                if ((pHo.hoFlags & 1) == 0) {
                    this.evtNSelectedObjects++;
                    if (this.evtNSelectedObjects == stop) {
                        return pHo;
                    }
                }
                num = pHo.hoNumNext;
            }
            return null;
        }
        short num2 = poil.oilListSelected;
        while (num2 >= 0) {
            CObject pHo2 = localObjectList[num2];
            if (pHo2 == null) {
                return null;
            }
            if ((pHo2.hoFlags & 1) == 0) {
                this.evtNSelectedObjects++;
                if (this.evtNSelectedObjects == stop) {
                    return pHo2;
                }
            }
            num2 = pHo2.hoNextSelected;
        }
        return null;
    }

    public CObject count_ObjectsFromOiList(short oil, int stop) {
        int stop2 = stop + 1;
        this.evtNSelectedObjects = 0;
        if (oil >= 0) {
            return countThem(oil, stop2);
        }
        if (oil == -1) {
            return null;
        }
        CQualToOiList pqoi = this.qualToOiList[oil & ShortCompanionObject.MAX_VALUE];
        int pqoi_qoiList_length = pqoi.qoiList.length;
        for (int qoi = 0; qoi < pqoi_qoiList_length; qoi += 2) {
            short noil = pqoi.qoiList[qoi + 1];
            if (noil < 0) {
                break;
            }
            CObject pHo = countThem(noil, stop2);
            if (pHo != null) {
                return pHo;
            }
        }
        return null;
    }

    public boolean pickFromId(int value) {
        CObject pHo;
        CObject[] localObjectList = this.rhPtr.rhObjectList;
        int number = 65535 & value;
        if (number >= this.rhPtr.rhMaxObjects || (pHo = localObjectList[number]) == null) {
            return false;
        }
        int code = value >>> 16;
        if (code != pHo.hoCreationId) {
            return false;
        }
        CObjInfo poil = pHo.hoOiList;
        if (poil.oilEventCount == this.rh2EventCount) {
            short next = poil.oilListSelected;
            CObject pHoFound = null;
            while (next >= 0) {
                pHoFound = localObjectList[next];
                if (pHo == pHoFound) {
                    break;
                }
                next = pHoFound.hoNextSelected;
            }
            if (pHo != pHoFound) {
                return false;
            }
        }
        poil.oilEventCount = this.rh2EventCount;
        poil.oilListSelected = (short) -1;
        poil.oilNumOfSelected = 0;
        pHo.hoNextSelected = (short) -1;
        evt_AddCurrentObject(pHo);
        return true;
    }

    public void push_Event(int routine, int code, int lParam, CObject pHo, short oi) {
        CPushedEvent p = new CPushedEvent(routine, code, lParam, pHo, oi);
        if (this.rh2PushedEvents == null) {
            this.rh2PushedEvents = new ArrayList<>();
        }
        this.rh2PushedEvents.add(p);
    }

    public void handle_PushedEvents() {
        if (this.rh2PushedEvents != null) {
            for (int index = 0; index < this.rh2PushedEvents.size(); index++) {
                CPushedEvent pEvt = this.rh2PushedEvents.get(index);
                if (pEvt != null && pEvt.code != 0) {
                    this.rhCurParam0 = pEvt.param;
                    this.rhCurOi = pEvt.oi;
                    switch (pEvt.routine) {
                        case 0:
                            handle_GlobalEvents(pEvt.code);
                            break;
                        case 1:
                            handle_Event(pEvt.pHo, pEvt.code);
                            break;
                    }
                }
            }
            this.rh2PushedEvents.clear();
        }
    }

    public void load(CRunApp app) {
        byte[] code = new byte[4];
        int eventPos = 0;
        while (true) {
            app.file.read(code);
            if (code[0] == 69 && code[1] == 82 && code[2] == 62 && code[3] == 62) {
                this.maxObjects = app.file.readAShort();
                if (this.maxObjects < 300) {
                    this.maxObjects = CRun.GAME_YBORDER;
                }
                this.maxOi = app.file.readAShort();
                this.nPlayers = app.file.readAShort();
                for (int n = 0; n < 17; n++) {
                    this.nConditions[n] = app.file.readAShort();
                }
                if (this.nConditions[9] < 280) {
                    this.nConditions[9] = 280;
                }
                this.nQualifiers = app.file.readAShort();
                if (this.nQualifiers > 0) {
                    this.qualifiers = new CLoadQualifiers[this.nQualifiers];
                    for (int n2 = 0; n2 < this.nQualifiers; n2++) {
                        this.qualifiers[n2] = new CLoadQualifiers();
                        this.qualifiers[n2].qOi = app.file.readAShort();
                        this.qualifiers[n2].qType = app.file.readAShort();
                    }
                }
            } else if (code[0] == 69 && code[1] == 82 && code[2] == 101 && code[3] == 115) {
                app.file.readAInt();
                this.nEvents = app.file.readAInt();
                this.events = new CEventGroup[this.nEvents];
                eventPos = 0;
            } else if (code[0] == 69 && code[1] == 82 && code[2] == 101 && code[3] == 118) {
                app.file.readAInt();
                int number = app.file.readAInt();
                for (int n3 = 0; n3 < number; n3++) {
                    this.events[eventPos] = CEventGroup.create(app);
                    eventPos++;
                }
            } else {
                int n4 = code[0];
                if (n4 == 69 && code[1] == 82 && code[2] == 111 && code[3] == 112) {
                    short options = app.file.readAShort();
                    if ((options & 1) != 0) {
                        this.defaultEvgFlagsMask |= 128;
                    }
                    this.numberOfIndexedFastLoops = app.file.readAShort();
                } else if (code[0] == 60 && code[1] == 60 && code[2] == 69 && code[3] == 82) {
                    return;
                }
            }
        }
    }

    public void relocatePath(CRunApp app) {
        int events_length = this.events.length;
        for (int evg = 0; evg < events_length; evg++) {
            CEventGroup evgPtr = this.events[evg];
            int evgPtr_size = evgPtr.evgNCond + evgPtr.evgNAct;
            for (int evt = 0; evt < evgPtr_size; evt++) {
                CEvent evtPtr = evgPtr.evgEvents[evt];
                for (int evp = 0; evp < evtPtr.evtNParams; evp++) {
                    CParam evpPtr = evtPtr.evtParams[evp];
                    short s = evpPtr.code;
                }
            }
        }
    }

    int inactiveGroup(int evg) {
        CEventGroup evgPtr = this.events[evg];
        evgPtr.evgFlags = (short) (evgPtr.evgFlags & this.defaultEvgFlagsMask);
        evgPtr.evgFlags = (short) (evgPtr.evgFlags | 16384);
        int evg2 = evg + 1;
        boolean bQuit = false;
        while (true) {
            CEventGroup evgPtr2 = this.events[evg2];
            evgPtr2.evgFlags = (short) (evgPtr2.evgFlags & this.defaultEvgFlagsMask);
            evgPtr2.evgFlags = (short) (evgPtr2.evgFlags | 16384);
            CEvent evtPtr = evgPtr2.evgEvents[0];
            switch (evtPtr.evtCode) {
                case -655361:
                    bQuit = true;
                    evg2++;
                    break;
                case -589825:
                    PARAM_GROUP grpPtr = (PARAM_GROUP) evtPtr.evtParams[0];
                    grpPtr.grpFlags = (short) (grpPtr.grpFlags | 4);
                    evg2 = inactiveGroup(evg2);
                    continue;
            }
            if (!bQuit) {
                evg2++;
            } else {
                return evg2;
            }
        }
    }

    public void prepareProgram() {
        int i;
        int i2;
        ArrayList<CGroupFind> groups = new ArrayList<>();
        int events_length = this.events.length;
        int evg = 0;
        while (true) {
            i = 0;
            if (evg >= events_length) {
                break;
            }
            CEventGroup evgPtr = this.events[evg];
            evgPtr.evgFlags = (short) (evgPtr.evgFlags & this.defaultEvgFlagsMask);
            CEvent evtPtr = evgPtr.evgEvents[0];
            if (evtPtr.evtCode == -589825) {
                PARAM_GROUP grpPtr = (PARAM_GROUP) evtPtr.evtParams[0];
                CGroupFind g = new CGroupFind();
                g.id = grpPtr.grpId;
                g.evg = evg;
                groups.add(g);
                grpPtr.grpFlags = (short) (grpPtr.grpFlags & (-13));
                if ((grpPtr.grpFlags & 1) != 0) {
                    grpPtr.grpFlags = (short) (grpPtr.grpFlags | 8);
                }
            }
            evg++;
        }
        int evg2 = 0;
        while (evg2 < events_length) {
            CEventGroup evgPtr2 = this.events[evg2];
            evgPtr2.evgFlags = (short) (evgPtr2.evgFlags & this.defaultEvgFlagsMask);
            CEvent evtPtr2 = evgPtr2.evgEvents[0];
            if (evtPtr2.evtCode == -589825) {
                PARAM_GROUP grpPtr2 = (PARAM_GROUP) evtPtr2.evtParams[0];
                grpPtr2.grpFlags = (short) (grpPtr2.grpFlags & (-5));
                if ((grpPtr2.grpFlags & 8) != 0) {
                    evg2 = inactiveGroup(evg2);
                }
            }
            evg2++;
        }
        int evg3 = 0;
        while (evg3 < events_length) {
            CEventGroup evgPtr3 = this.events[evg3];
            switch (evgPtr3.evgEvents[i].evtCode) {
                case -655361:
                case -589825:
                    break;
                default:
                    evgPtr3.evgInhibit = i;
                    evgPtr3.evgInhibitCpt = i;
                    int evgPtr_size = evgPtr3.evgNCond + evgPtr3.evgNAct;
                    int evt = 0;
                    while (evt < evgPtr_size) {
                        CEvent evtPtr3 = evgPtr3.evgEvents[evt];
                        if (evtPtr3.evtCode < 0) {
                            evtPtr3.evtFlags = (byte) (evtPtr3.evtFlags & 61);
                        } else {
                            evtPtr3.evtFlags = (byte) (evtPtr3.evtFlags & (-18));
                        }
                        if (evtPtr3.evtNParams != 0) {
                            int evp = 0;
                            while (evp < evtPtr3.evtNParams) {
                                CParam evpPtr = evtPtr3.evtParams[evp];
                                switch (evpPtr.code) {
                                    case 13:
                                        i2 = i;
                                        PARAM_EVERY p = (PARAM_EVERY) evpPtr;
                                        p.compteur = p.delay;
                                        break;
                                    case 25:
                                        PARAM_INT pi = (PARAM_INT) evpPtr;
                                        i2 = 0;
                                        pi.value2 = 0;
                                        break;
                                    case 39:
                                        PARAM_GROUPOINTER gp = (PARAM_GROUPOINTER) evpPtr;
                                        int groups_size = groups.size();
                                        int n = 0;
                                        while (true) {
                                            if (n >= groups_size) {
                                                i2 = 0;
                                            }
                                            CGroupFind g2 = groups.get(n);
                                            if (g2.id != gp.id) {
                                                n++;
                                            } else {
                                                gp.pointer = (short) g2.evg;
                                                i2 = 0;
                                            }
                                            break;
                                            break;
                                        }
                                        break;
                                    default:
                                        i2 = i;
                                        break;
                                }
                                evp++;
                                i = i2;
                            }
                        }
                        evt++;
                        i = i;
                    }
                    break;
            }
            evg3++;
            i = i;
        }
    }

    public void prepareQualifierList(CObjInfo[] oiList) {
        int i;
        short s;
        short s2;
        this.qualToOiList = null;
        this.qualToOiListFull = null;
        if (this.nQualifiers > 0) {
            short[] count = new short[this.nQualifiers];
            for (CObjInfo oilPtr : oiList) {
                oilPtr.oilEventCount = 0;
                oilPtr.oilRealQualifiers = null;
            }
            int q = 0;
            while (true) {
                i = 8;
                s = -1;
                if (q >= this.nQualifiers) {
                    break;
                }
                short qualifierNumber = (short) (this.qualifiers[q].qOi & ShortCompanionObject.MAX_VALUE);
                count[q] = 0;
                for (CObjInfo oilPtr2 : oiList) {
                    if (oilPtr2.oilType == this.qualifiers[q].qType) {
                        for (int n = 0; n < 8 && oilPtr2.oilQualifiers[n] != -1; n++) {
                            if (qualifierNumber == oilPtr2.oilQualifiers[n]) {
                                count[q] = (short) (count[q] + 1);
                                oilPtr2.oilEventCount++;
                                break;
                            }
                        }
                    }
                }
                q++;
            }
            this.qualToOiList = new CQualToOiList[this.nQualifiers];
            this.qualToOiListFull = new CQualToOiList[this.nQualifiers];
            int q2 = 0;
            while (q2 < this.nQualifiers) {
                this.qualToOiList[q2] = new CQualToOiList();
                this.qualToOiListFull[q2] = new CQualToOiList();
                short s3 = count[q2];
                if (s3 != 0) {
                    this.qualToOiList[q2].qoiList = new short[s3 * 2];
                    this.qualToOiListFull[q2].qoiList = new short[s3 * 2];
                }
                int i2 = 0;
                short qualifierNumber2 = (short) (this.qualifiers[q2].qOi & ShortCompanionObject.MAX_VALUE);
                int oil = 0;
                int length = oiList.length;
                int i3 = 0;
                while (i3 < length) {
                    CObjInfo oilPtr3 = oiList[i3];
                    if (oilPtr3.oilType != this.qualifiers[q2].qType) {
                        s2 = s;
                    } else {
                        int n2 = 0;
                        while (true) {
                            if (n2 >= i || oilPtr3.oilQualifiers[n2] == s) {
                                s2 = s;
                                break;
                            }
                            if (qualifierNumber2 == oilPtr3.oilQualifiers[n2]) {
                                this.qualToOiListFull[q2].qoiList[i2 * 2] = oilPtr3.oilOi;
                                s2 = s;
                                this.qualToOiListFull[q2].qoiList[(i2 * 2) + 1] = (short) oil;
                                this.qualToOiList[q2].qoiList[i2 * 2] = s2;
                                this.qualToOiList[q2].qoiList[(i2 * 2) + 1] = s2;
                                if (oilPtr3.oilRealQualifiers == null && oilPtr3.oilEventCount != 0) {
                                    oilPtr3.oilRealQualifiers = new short[oilPtr3.oilEventCount];
                                    oilPtr3.oilEventCount = 0;
                                }
                                if (oilPtr3.oilRealQualifiers != null) {
                                    short[] sArr = oilPtr3.oilRealQualifiers;
                                    int i4 = oilPtr3.oilEventCount;
                                    oilPtr3.oilEventCount = i4 + 1;
                                    sArr[i4] = (short) q2;
                                }
                                i2++;
                                break;
                            }
                            n2++;
                            i = 8;
                        }
                    }
                    oil++;
                    i3++;
                    s = s2;
                    i = 8;
                }
                this.qualToOiList[q2].qoiActionCount = s;
                this.qualToOiListFull[q2].qoiActionCount = s;
                q2++;
                i = 8;
            }
            for (CObjInfo cObjInfo : oiList) {
                cObjInfo.oilEventCount = 0;
            }
        }
    }

    public int forEachLoopIDToConditionCode(int type, int forEachID) {
        int cndIndex = forEachID + 52;
        if (type == 2) {
            if (forEachID >= 224) {
                return -2686976;
            }
            if (cndIndex > 80) {
                cndIndex += 4;
            }
            int nCondition = (-cndIndex) * 65536;
            return nCondition;
        }
        if (forEachID >= 29) {
            return -2686976;
        }
        int nCondition2 = (-cndIndex) * 65536;
        return nCondition2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:252:0x064e  */
    /* JADX WARN: Code duplicated, block: B:254:0x0657  */
    /* JADX WARN: Code duplicated, block: B:256:0x065d  */
    /* JADX WARN: Code duplicated, block: B:258:0x0665  */
    /* JADX WARN: Code duplicated, block: B:260:0x0669  */
    /* JADX WARN: Code duplicated, block: B:261:0x067a  */
    /* JADX WARN: Code duplicated, block: B:264:0x0686 A[LOOP:17: B:262:0x0681->B:264:0x0686, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:267:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:270:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:273:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:275:0x06ce A[LOOP:19: B:271:0x06c3->B:275:0x06ce, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:279:0x06db  */
    /* JADX WARN: Code duplicated, block: B:282:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:283:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:288:0x0709  */
    /* JADX WARN: Code duplicated, block: B:290:0x0713  */
    /* JADX WARN: Code duplicated, block: B:291:0x0716  */
    /* JADX WARN: Code duplicated, block: B:294:0x071d  */
    /* JADX WARN: Code duplicated, block: B:297:0x072b  */
    /* JADX WARN: Code duplicated, block: B:298:0x0739  */
    /* JADX WARN: Code duplicated, block: B:342:0x0891  */
    /* JADX WARN: Code duplicated, block: B:344:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:347:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:356:0x08e7  */
    /* JADX WARN: Code duplicated, block: B:359:0x08f6  */
    /* JADX WARN: Code duplicated, block: B:364:0x0920  */
    /* JADX WARN: Code duplicated, block: B:366:0x092c  */
    /* JADX WARN: Code duplicated, block: B:406:0x0a44  */
    /* JADX WARN: Code duplicated, block: B:409:0x0a57  */
    /* JADX WARN: Code duplicated, block: B:411:0x0a65  */
    /* JADX WARN: Code duplicated, block: B:412:0x0a71  */
    /* JADX WARN: Code duplicated, block: B:415:0x0a87 A[LOOP:30: B:413:0x0a84->B:415:0x0a87, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:418:0x0ab8  */
    /* JADX WARN: Code duplicated, block: B:421:0x0aca  */
    /* JADX WARN: Code duplicated, block: B:429:0x0ada  */
    /* JADX WARN: Code duplicated, block: B:562:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:0x069d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x06f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x06e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:602:0x06d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x06d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x08e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:630:0x0af5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0216  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v46, types: [int] */
    /* JADX WARN: Type inference failed for: r13v47, types: [int] */
    /* JADX WARN: Type inference failed for: r13v51, types: [short] */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r6v47, types: [boolean] */
    public void assemblePrograms(CRun cRun) {
        boolean z;
        int i;
        int i2;
        ArrayList arrayList;
        short s;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList2;
        int i6;
        int i7;
        int i8;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i9;
        int i10;
        int i11;
        int i12;
        ArrayList arrayList5;
        int i13;
        int i14;
        int i15;
        ArrayList arrayList6;
        int i16;
        int i17;
        short sQual_GetFirstOiList;
        short sQual_GetFirstOiList2;
        int i18;
        boolean z2;
        CEvent cEvent;
        CParamExpression cParamExpression;
        int i19;
        int i20;
        CPosOnLoop cPosOnLoop;
        int i21;
        Boolean bool;
        int i22;
        int i23;
        int[] iArr2;
        int i24;
        int i25;
        short s2;
        int i26;
        int i27;
        short sQual_GetFirstOiList3;
        int i28;
        int i29;
        CParam cParam;
        short sQual_GetFirstOiList4;
        CParam cParam2;
        int i30;
        short s3;
        short s4;
        short sEVTTYPE;
        short sEVTTYPE2;
        int i31;
        int i32;
        int i33;
        short s5;
        short s6;
        short s7;
        short s8;
        this.rhPtr = cRun;
        short s9 = 0;
        this.rh2ActionCount = 0;
        int i34 = 0;
        int i35 = 0;
        int i36 = 0;
        while (true) {
            z = true;
            if (i36 >= this.rhPtr.rhMaxOI) {
                break;
            }
            if (this.rhPtr.rhOiList[i36].oilOi != -1) {
                this.rhPtr.rhOiList[i36].oilActionCount = -1;
                this.rhPtr.rhOiList[i36].oilLimitFlags = (short) 0;
                this.rhPtr.rhOiList[i36].oilLimitList = -1;
                i35++;
                if (this.rhPtr.rhOiList[i36].oilOi + 1 > i34) {
                    i34 = this.rhPtr.rhOiList[i36].oilOi + 1;
                }
            }
            i36++;
        }
        this.colBuffer = new short[(i34 * 100 * 2) + 1];
        int iMake_ColList1 = 0;
        ArrayList arrayList7 = new ArrayList();
        int i37 = 0;
        while (true) {
            boolean z3 = z;
            short s10 = 11;
            if (i37 < this.events.length) {
                CEventGroup cEventGroup = this.events[i37];
                if (cEventGroup == null) {
                    i31 = i34;
                    i32 = i35;
                } else {
                    int i38 = cEventGroup.evgNAct + cEventGroup.evgNCond;
                    int i39 = 0;
                    while (i39 < i38) {
                        CEvent cEvent2 = cEventGroup.evgEvents[i39];
                        if (cEvent2 != null) {
                            cEvent2.evtFlags = (byte) (cEvent2.evtFlags & ByteCompanionObject.MAX_VALUE);
                            if (EVTTYPE(cEvent2.evtCode) >= 0) {
                                cEvent2.evtOiList = get_OiListOffset(cEvent2.evtOi, EVTTYPE(cEvent2.evtCode));
                            }
                            if (cEvent2.evtCode == 983039 && cEvent2.evtParams[s9].code != s10) {
                                CParamExpression cParamExpression2 = (CParamExpression) cEvent2.evtParams[s9];
                                cParamExpression2.comparaison = s9;
                                if (cParamExpression2.tokens[s9].code == 262143 && cParamExpression2.tokens[z3 ? 1 : 0].code == 0) {
                                    arrayList7.add(new CPosStartLoop(((EXP_STRING) cParamExpression2.tokens[s9]).string, cParamExpression2));
                                }
                            }
                            if (cEvent2.evtNParams > 0) {
                                for (int i40 = 0; i40 < cEvent2.evtNParams; i40++) {
                                    CParam cParam3 = cEvent2.evtParams[i40];
                                    switch (cParam3.code) {
                                        case 1:
                                            ((PARAM_OBJECT) cParam3).oiList = get_OiListOffset(((PARAM_OBJECT) cParam3).oi, ((PARAM_OBJECT) cParam3).type);
                                            break;
                                        case 9:
                                        case 16:
                                        case 18:
                                            s8 = ((CPosition) cParam3).posOINUMParent;
                                            if (s8 != -1) {
                                                ((CPosition) cParam3).posOiList = get_OiListOffset(s8, ((CPosition) cParam3).posTypeParent);
                                            }
                                            break;
                                        case 15:
                                        case 22:
                                        case 23:
                                        case 27:
                                        case 28:
                                        case 45:
                                        case 46:
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF /* 53 */:
                                        case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                                        case 59:
                                        case 62:
                                            CParamExpression cParamExpression3 = (CParamExpression) cParam3;
                                            for (int i41 = 0; i41 < cParamExpression3.tokens.length; i41++) {
                                                if (EVTTYPE(cParamExpression3.tokens[i41].code) > 0) {
                                                    CExpOi cExpOi = (CExpOi) cParamExpression3.tokens[i41];
                                                    cExpOi.oiList = get_OiListOffset(cExpOi.oi, EVTTYPE(cExpOi.code));
                                                }
                                                if (cParamExpression3.tokens[i41].code == 3080191) {
                                                    ((EXP_LOOPINDEXOPT) cParamExpression3.tokens[i41]).pLoop = null;
                                                    if (i41 + 2 < cParamExpression3.tokens.length && (cParamExpression3.tokens[i41 + 2].code <= 0 || cParamExpression3.tokens[i41 + 2].code >= 1310720)) {
                                                        if (cParamExpression3.tokens[i41 + 1].code == 262143) {
                                                            ((EXP_LOOPINDEXOPT) cParamExpression3.tokens[i41]).pLoop = this.rhPtr.addFastLoop(((EXP_STRING) cParamExpression3.tokens[i41 + 1]).getLowercase());
                                                        } else if (cParamExpression3.tokens[i41 + 1].code == 65535) {
                                                            ((EXP_LOOPINDEXOPT) cParamExpression3.tokens[i41]).pLoop = this.rhPtr.getFastLoop(((EXP_LONG) cParamExpression3.tokens[i41 + 1]).getInt() - 1);
                                                        }
                                                    }
                                                }
                                            }
                                            break;
                                        case 21:
                                            if ((cEvent2.evtOi & Short.MIN_VALUE) == 0) {
                                                CLO cloFirst_LevObj = this.rhPtr.rhFrame.LOList.first_LevObj();
                                                while (cloFirst_LevObj != null) {
                                                    if (cEvent2.evtOi != cloFirst_LevObj.loOiHandle) {
                                                        cloFirst_LevObj = this.rhPtr.rhFrame.LOList.next_LevObj();
                                                    } else {
                                                        ((CCreate) cParam3).cdpHFII = cloFirst_LevObj.loHandle;
                                                    }
                                                }
                                            } else {
                                                ((CCreate) cParam3).cdpHFII = (short) -1;
                                            }
                                            s8 = ((CPosition) cParam3).posOINUMParent;
                                            if (s8 != -1) {
                                                ((CPosition) cParam3).posOiList = get_OiListOffset(s8, ((CPosition) cParam3).posTypeParent);
                                            }
                                            break;
                                        case 25:
                                            ((PARAM_INT) cParam3).value = 0;
                                            break;
                                        case 69:
                                            for (int i42 = 0; i42 < ((PARAM_CHILDEVENT) cParam3).ois.length; i42 += 2) {
                                                ((PARAM_CHILDEVENT) cParam3).ois[i42 + 1] = get_OiListOffset(((PARAM_CHILDEVENT) cParam3).ois[i42], (short) 0);
                                            }
                                            break;
                                    }
                                }
                            }
                        }
                        i39++;
                        s9 = 0;
                        s10 = 11;
                    }
                    short s11 = 0;
                    short s12 = 2079;
                    int i43 = 0;
                    while (i43 < cEventGroup.evgNCond + cEventGroup.evgNAct) {
                        CEvent cEvent3 = cEventGroup.evgEvents[i43];
                        if (cEvent3 == null) {
                            i33 = i35;
                        } else {
                            short sEVTTYPE3 = EVTTYPE(cEvent3.evtCode);
                            int i44 = cEvent3.evtCode;
                            int i45 = 0;
                            short s13 = 0;
                            short s14 = 0;
                            CParam cParam4 = null;
                            if (sEVTTYPE3 >= 2) {
                                switch (getEventCode(i44)) {
                                    case -917504:
                                        short s15 = s11;
                                        i33 = i35;
                                        CParam cParam5 = cEvent3.evtParams[0];
                                        cParam4 = cParam5;
                                        AddColList(cEvent3.evtOiList, cEvent3.evtOi, ((PARAM_OBJECT) cParam5).oiList, ((PARAM_OBJECT) cParam4).oi);
                                        AddColList(((PARAM_OBJECT) cParam4).oiList, ((PARAM_OBJECT) cParam4).oi, cEvent3.evtOiList, cEvent3.evtOi);
                                        if (isTypeRealSprite(EVTTYPE(cEvent3.evtCode))) {
                                            s14 = 384;
                                        } else {
                                            s14 = 4480;
                                        }
                                        if (isTypeRealSprite(((PARAM_OBJECT) cParam4).type)) {
                                            s6 = 384;
                                        } else {
                                            s6 = 4480;
                                        }
                                        if ((this.rhPtr.rhApp.hdr2Options2 & 2) != 0) {
                                            replaceBoxCollisionModes(cEvent3.evtOiList, cEvent3.evtOi, ((PARAM_OBJECT) cParam4).oiList, ((PARAM_OBJECT) cParam4).oi);
                                        }
                                        s13 = s6;
                                        i45 = 3;
                                        s11 = s15;
                                        break;
                                    case -851968:
                                        i33 = i35;
                                        s13 = 512;
                                        i45 = 1;
                                        s11 = s11;
                                        break;
                                    case -786432:
                                    case -720896:
                                        i33 = i35;
                                        s13 = 1024;
                                        i45 = 1;
                                        s11 = s11;
                                        break;
                                    case -262144:
                                        i33 = i35;
                                        if (isTypeRealSprite(EVTTYPE(cEvent3.evtCode))) {
                                            s7 = 256;
                                        } else {
                                            s7 = 4352;
                                        }
                                        short s16 = s11;
                                        CParam cParam6 = cEvent3.evtParams[0];
                                        if (isTypeRealSprite(((PARAM_OBJECT) cEvent3.evtParams[0]).type)) {
                                            s13 = 256;
                                        } else {
                                            s13 = 4352;
                                        }
                                        if ((this.rhPtr.rhApp.hdr2Options2 & 2) != 0) {
                                            replaceBoxCollisionModes(cEvent3.evtOiList, cEvent3.evtOi, ((PARAM_OBJECT) cParam6).oiList, ((PARAM_OBJECT) cParam6).oi);
                                        }
                                        i45 = 3;
                                        cParam4 = cParam6;
                                        s11 = s16;
                                        s14 = s7;
                                        break;
                                    case 262144:
                                    case 589824:
                                        short s17 = (short) (s11 | 2048);
                                        short s18 = cEvent3.evtOi;
                                        if ((s18 & Short.MIN_VALUE) != 0) {
                                            short sQual_GetFirstOiList5 = qual_GetFirstOiList2(cEvent3.evtOiList);
                                            while (true) {
                                                i33 = i35;
                                                if (sQual_GetFirstOiList5 != -1) {
                                                    iMake_ColList1 = make_ColList1(cEventGroup, iMake_ColList1, this.rhPtr.rhOiList[sQual_GetFirstOiList5].oilOi);
                                                    sQual_GetFirstOiList5 = qual_GetNextOiList2();
                                                    i35 = i33;
                                                } else {
                                                    s11 = s17;
                                                }
                                            }
                                        } else {
                                            i33 = i35;
                                            iMake_ColList1 = make_ColList1(cEventGroup, iMake_ColList1, s18);
                                            s11 = s17;
                                        }
                                        break;
                                    case 1638400:
                                        s11 = (short) (s11 | 16);
                                        i33 = i35;
                                        break;
                                    default:
                                        i33 = i35;
                                        break;
                                }
                            } else {
                                short s19 = s11;
                                i33 = i35;
                                switch (i44) {
                                    case -393222:
                                        s14 = 256;
                                        cParam4 = cEvent3.evtParams[z3 ? 1 : 0];
                                        i45 = 2;
                                        s11 = s19;
                                        break;
                                    case -393217:
                                        s12 = (short) (s12 | 8);
                                        s11 = s19;
                                        i45 = 0;
                                        break;
                                    case -327681:
                                        s12 = (short) (s12 & (-2));
                                        s11 = s19;
                                        i45 = 0;
                                        break;
                                    case -262145:
                                        s12 = (short) (s12 | 8);
                                        s11 = s19;
                                        i45 = 0;
                                        break;
                                    case -196614:
                                        s14 = 256;
                                        cParam4 = cEvent3.evtParams[0];
                                        i45 = 2;
                                        s11 = s19;
                                        break;
                                    case -196609:
                                        s12 = (short) (s12 | 6);
                                        s11 = s19;
                                        i45 = 0;
                                        break;
                                    default:
                                        s11 = s19;
                                        i45 = 0;
                                        break;
                                }
                            }
                            if ((i45 & 1) != 0) {
                                short sQual_GetFirstOiList6 = qual_GetFirstOiList(cEvent3.evtOiList);
                                while (sQual_GetFirstOiList6 != -1) {
                                    CObjInfo cObjInfo = this.rhPtr.rhOiList[sQual_GetFirstOiList6];
                                    cObjInfo.oilLimitFlags = (short) (cObjInfo.oilLimitFlags | s13);
                                    sQual_GetFirstOiList6 = qual_GetNextOiList();
                                    s11 = s11;
                                }
                                s5 = s11;
                            } else {
                                s5 = s11;
                            }
                            if ((i45 & 2) != 0) {
                                short sQual_GetFirstOiList7 = qual_GetFirstOiList(((PARAM_OBJECT) cParam4).oiList);
                                while (sQual_GetFirstOiList7 != -1) {
                                    CObjInfo cObjInfo2 = this.rhPtr.rhOiList[sQual_GetFirstOiList7];
                                    cObjInfo2.oilLimitFlags = (short) (cObjInfo2.oilLimitFlags | s14);
                                    sQual_GetFirstOiList7 = qual_GetNextOiList();
                                }
                            }
                            s11 = s5;
                        }
                        i43++;
                        i34 = i34;
                        i35 = i33;
                    }
                    i31 = i34;
                    i32 = i35;
                    cEventGroup.evgFlags = (short) (cEventGroup.evgFlags & (~s12));
                    cEventGroup.evgFlags = (short) (cEventGroup.evgFlags | s11);
                }
                i37++;
                z = z3 ? 1 : 0;
                i34 = i31;
                i35 = i32;
                s9 = 0;
            } else {
                int i46 = i34;
                this.colBuffer[iMake_ColList1] = -1;
                Boolean boolValueOf = Boolean.valueOf(z3);
                Boolean boolValueOf2 = Boolean.valueOf(z3);
                for (int i47 = 0; i47 < this.events.length && (boolValueOf.booleanValue() || boolValueOf2.booleanValue()); i47++) {
                    CEventGroup cEventGroup2 = this.events[i47];
                    if (cEventGroup2 != null) {
                        for (int i48 = 0; i48 < cEventGroup2.evgNCond; i48++) {
                            CEvent cEvent4 = cEventGroup2.evgEvents[i48];
                            if (cEvent4 != null && (sEVTTYPE2 = EVTTYPE(cEvent4.evtCode)) >= 2 && getEventCode(cEvent4.evtCode) == -2686976 && cEvent4.evtParams[0].code != 11) {
                                if (sEVTTYPE2 == 2) {
                                    boolValueOf = false;
                                } else {
                                    boolValueOf2 = false;
                                }
                            }
                        }
                        for (int i49 = 0; i49 < cEventGroup2.evgNAct && (boolValueOf.booleanValue() || boolValueOf2.booleanValue()); i49++) {
                            CEvent cEvent5 = cEventGroup2.evgEvents[cEventGroup2.evgNCond + i49];
                            if (cEvent5 != null && (sEVTTYPE = EVTTYPE(cEvent5.evtCode)) >= 2 && getEventCode(cEvent5.evtCode) == 5046272 && cEvent5.evtParams[z3 ? 1 : 0].code != 11) {
                                if (sEVTTYPE == 2) {
                                    boolValueOf = false;
                                } else {
                                    boolValueOf2 = false;
                                }
                            }
                        }
                    }
                }
                int[] iArr3 = new int[i46 + 7 + 1];
                int numberOfConditions = 0;
                int i50 = 0;
                short s20 = -7;
                while (s20 < 0) {
                    iArr3[i50] = numberOfConditions;
                    numberOfConditions += this.nConditions[s20 + 7];
                    s20 = (short) (s20 + 1);
                    i50++;
                }
                int i51 = 0;
                while (i51 < this.rhPtr.rhMaxOI) {
                    iArr3[i50] = numberOfConditions;
                    numberOfConditions += (this.rhPtr.rhOiList[i51].oilType < 32 ? this.nConditions[this.rhPtr.rhOiList[i51].oilType + 7] : this.rhPtr.rhApp.extLoader.getNumberOfConditions(this.rhPtr.rhOiList[i51].oilType)) + 80 + 1;
                    i51++;
                    i50++;
                }
                int i52 = numberOfConditions;
                this.listPointers = new int[i52];
                int i53 = 0;
                while (i53 < i52) {
                    this.listPointers[i53] = 0;
                    i53++;
                }
                int i54 = 0;
                int i55 = 0;
                short[] sArr = new short[this.rhPtr.rhFrame.maxObjects];
                int i56 = 0;
                while (true) {
                    Boolean bool2 = boolValueOf;
                    if (i56 < this.nEvents) {
                        CEventGroup cEventGroup3 = this.events[i56];
                        if (cEventGroup3 == null) {
                            bool = boolValueOf2;
                            i22 = i56;
                        } else {
                            cEventGroup3.evgFlags = (short) (cEventGroup3.evgFlags & (-1025));
                            int i57 = 1;
                            int i58 = 0;
                            bool = boolValueOf2;
                            int i59 = 0;
                            while (true) {
                                i22 = i56;
                                if (i59 < cEventGroup3.evgNCond) {
                                    CEvent cEvent6 = cEventGroup3.evgEvents[i59];
                                    if (cEvent6 == null) {
                                        i23 = i59;
                                        iArr2 = iArr3;
                                        i24 = i53;
                                    } else {
                                        i23 = i59;
                                        short sEVTTYPE4 = EVTTYPE(cEvent6.evtCode);
                                        int iForEachLoopIDToConditionCode = cEvent6.evtCode;
                                        iArr2 = iArr3;
                                        int i60 = -EVTNUM(iForEachLoopIDToConditionCode);
                                        if (sEVTTYPE4 >= 2) {
                                            i24 = i53;
                                            if (getEventCode(iForEachLoopIDToConditionCode) == -2686976 && ((sEVTTYPE4 == 2 && bool2.booleanValue()) || (sEVTTYPE4 > 2 && bool.booleanValue()))) {
                                                iForEachLoopIDToConditionCode = forEachLoopIDToConditionCode(sEVTTYPE4, ((PARAM_SHORT) cEvent6.evtParams[0]).value) + sEVTTYPE4;
                                                i25 = -EVTNUM(iForEachLoopIDToConditionCode);
                                                cEvent6.evtCode = iForEachLoopIDToConditionCode;
                                            }
                                            if (i57 != 0) {
                                                s2 = sEVTTYPE4;
                                                if (cEvent6.evtCode == -2686977) {
                                                    if ((cEvent6.evtFlags & 32) != 0) {
                                                        i54++;
                                                        if ((cEventGroup3.evgFlags & Short.MIN_VALUE) == 0) {
                                                            i55++;
                                                        }
                                                    }
                                                    if (s2 < 0) {
                                                        int[] iArr4 = this.listPointers;
                                                        int i61 = iArr2[s2 + 7] + i25;
                                                        iArr4[i61] = iArr4[i61] + 1;
                                                    } else {
                                                        i27 = 0;
                                                        sQual_GetFirstOiList3 = qual_GetFirstOiList(cEvent6.evtOiList);
                                                        while (true) {
                                                            i28 = i27;
                                                            if (sQual_GetFirstOiList3 != -1) {
                                                                int[] iArr5 = this.listPointers;
                                                                int i62 = iArr2[sQual_GetFirstOiList3 + 7] + i25;
                                                                iArr5[i62] = iArr5[i62] + 1;
                                                                i27 = i28 + 1;
                                                                sArr[i28] = sQual_GetFirstOiList3;
                                                                sQual_GetFirstOiList3 = qual_GetNextOiList();
                                                            } else {
                                                                sArr[i28] = -1;
                                                                i29 = i25;
                                                                if (getEventCode(iForEachLoopIDToConditionCode) == -917504) {
                                                                    cParam = cEvent6.evtParams[0];
                                                                    sQual_GetFirstOiList4 = qual_GetFirstOiList(((PARAM_OBJECT) cParam).oiList);
                                                                    while (true) {
                                                                        cParam2 = cParam;
                                                                        if (sQual_GetFirstOiList4 != -1) {
                                                                            i30 = 0;
                                                                            while (true) {
                                                                                if (sArr[i30] != sQual_GetFirstOiList4) {
                                                                                    s3 = sQual_GetFirstOiList4;
                                                                                    s4 = -1;
                                                                                    if (sArr[i30] != -1) {
                                                                                        i30++;
                                                                                        sQual_GetFirstOiList4 = s3;
                                                                                    }
                                                                                } else {
                                                                                    s3 = sQual_GetFirstOiList4;
                                                                                    s4 = -1;
                                                                                }
                                                                            }
                                                                            if (sArr[i30] == s4) {
                                                                                int[] iArr6 = this.listPointers;
                                                                                int i63 = iArr2[s3 + 7] + i29;
                                                                                iArr6[i63] = iArr6[i63] + 1;
                                                                            }
                                                                            sQual_GetFirstOiList4 = qual_GetNextOiList();
                                                                            cParam = cParam2;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                s2 = sEVTTYPE4;
                                            }
                                            i26 = 0;
                                            if (cEvent6.evtCode != -1507329 || cEvent6.evtCode == -1572865) {
                                                i26 = 1;
                                                cEventGroup3.evgFlags = (short) (cEventGroup3.evgFlags | 1024);
                                                if (i58 == 0) {
                                                    i58 = cEvent6.evtCode;
                                                } else {
                                                    cEvent6.evtCode = i58;
                                                }
                                                if (i58 == -1572865) {
                                                    cEventGroup3.evgFlags = (short) (cEventGroup3.evgFlags | 4096);
                                                }
                                            }
                                            if (cEvent6.evtCode == -2686977) {
                                                i57 = i26;
                                            } else {
                                                i54++;
                                                cEventGroup3.evgFlags = (short) (cEventGroup3.evgFlags | 16384);
                                                i57 = i26;
                                            }
                                        } else {
                                            i24 = i53;
                                        }
                                        i25 = i60;
                                        if (i57 != 0) {
                                            s2 = sEVTTYPE4;
                                            if (cEvent6.evtCode == -2686977) {
                                                if ((cEvent6.evtFlags & 32) != 0) {
                                                    i54++;
                                                    if ((cEventGroup3.evgFlags & Short.MIN_VALUE) == 0) {
                                                        i55++;
                                                    }
                                                }
                                                if (s2 < 0) {
                                                    int[] iArr7 = this.listPointers;
                                                    int i64 = iArr2[s2 + 7] + i25;
                                                    iArr7[i64] = iArr7[i64] + 1;
                                                } else {
                                                    i27 = 0;
                                                    sQual_GetFirstOiList3 = qual_GetFirstOiList(cEvent6.evtOiList);
                                                    while (true) {
                                                        i28 = i27;
                                                        if (sQual_GetFirstOiList3 != -1) {
                                                            int[] iArr8 = this.listPointers;
                                                            int i65 = iArr2[sQual_GetFirstOiList3 + 7] + i25;
                                                            iArr8[i65] = iArr8[i65] + 1;
                                                            i27 = i28 + 1;
                                                            sArr[i28] = sQual_GetFirstOiList3;
                                                            sQual_GetFirstOiList3 = qual_GetNextOiList();
                                                        } else {
                                                            sArr[i28] = -1;
                                                            i29 = i25;
                                                            if (getEventCode(iForEachLoopIDToConditionCode) == -917504) {
                                                                cParam = cEvent6.evtParams[0];
                                                                sQual_GetFirstOiList4 = qual_GetFirstOiList(((PARAM_OBJECT) cParam).oiList);
                                                                while (true) {
                                                                    cParam2 = cParam;
                                                                    if (sQual_GetFirstOiList4 != -1) {
                                                                        i30 = 0;
                                                                        while (true) {
                                                                            if (sArr[i30] != sQual_GetFirstOiList4) {
                                                                                s3 = sQual_GetFirstOiList4;
                                                                                s4 = -1;
                                                                                if (sArr[i30] != -1) {
                                                                                    i30++;
                                                                                    sQual_GetFirstOiList4 = s3;
                                                                                }
                                                                            } else {
                                                                                s3 = sQual_GetFirstOiList4;
                                                                                s4 = -1;
                                                                            }
                                                                        }
                                                                        if (sArr[i30] == s4) {
                                                                            int[] iArr9 = this.listPointers;
                                                                            int i66 = iArr2[s3 + 7] + i29;
                                                                            iArr9[i66] = iArr9[i66] + 1;
                                                                        }
                                                                        sQual_GetFirstOiList4 = qual_GetNextOiList();
                                                                        cParam = cParam2;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            s2 = sEVTTYPE4;
                                        }
                                        i26 = 0;
                                        if (cEvent6.evtCode != -1507329) {
                                            i26 = 1;
                                            cEventGroup3.evgFlags = (short) (cEventGroup3.evgFlags | 1024);
                                            if (i58 == 0) {
                                                i58 = cEvent6.evtCode;
                                            } else {
                                                cEvent6.evtCode = i58;
                                            }
                                            if (i58 == -1572865) {
                                                cEventGroup3.evgFlags = (short) (cEventGroup3.evgFlags | 4096);
                                            }
                                        } else {
                                            i26 = 1;
                                            cEventGroup3.evgFlags = (short) (cEventGroup3.evgFlags | 1024);
                                            if (i58 == 0) {
                                                i58 = cEvent6.evtCode;
                                            } else {
                                                cEvent6.evtCode = i58;
                                            }
                                            if (i58 == -1572865) {
                                                cEventGroup3.evgFlags = (short) (cEventGroup3.evgFlags | 4096);
                                            }
                                        }
                                        if (cEvent6.evtCode == -2686977) {
                                            i57 = i26;
                                        } else {
                                            i54++;
                                            cEventGroup3.evgFlags = (short) (cEventGroup3.evgFlags | 16384);
                                            i57 = i26;
                                        }
                                    }
                                    i59 = i23 + 1;
                                    i56 = i22;
                                    iArr3 = iArr2;
                                    i53 = i24;
                                }
                            }
                        }
                        i56 = i22 + 1;
                        boolValueOf = bool2;
                        boolValueOf2 = bool;
                        iArr3 = iArr3;
                        i53 = i53;
                    } else {
                        int[] iArr10 = iArr3;
                        int i67 = i54 + 1;
                        int i68 = 0;
                        while (i68 < i52) {
                            if (this.listPointers[i68] != 0) {
                                int i69 = this.listPointers[i68];
                                this.listPointers[i68] = i67;
                                i67 += i69 + 1;
                                numberOfConditions = i69;
                            }
                            i68++;
                        }
                        this.eventPointersGroup = new CEventGroup[i67];
                        this.eventPointersCnd = new short[i67];
                        for (int i70 = 0; i70 < i67; i70++) {
                            this.eventPointersGroup[i70] = null;
                            this.eventPointersCnd[i70] = 0;
                        }
                        int[] iArr11 = new int[i52];
                        int i71 = 0;
                        while (i71 < i52) {
                            iArr11[i71] = this.listPointers[i71];
                            i71++;
                        }
                        int i72 = 0;
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        int i73 = i55 + 1;
                        this.complexOnLoop = false;
                        int i74 = 0;
                        boolean z4 = z3;
                        while (true) {
                            int i75 = i68;
                            if (i74 >= this.nEvents) {
                                ArrayList arrayList11 = arrayList9;
                                int i76 = this.listPointers[iArr10[3] - EVTNUM(-131076)];
                                this.limitBuffer = new short[i46 + 1 + (iMake_ColList1 / 2)];
                                int i77 = 0;
                                int i78 = 0;
                                while (i78 < this.rhPtr.rhMaxOI) {
                                    CObjInfo cObjInfo3 = this.rhPtr.rhOiList[i78];
                                    int i79 = iArr10[i78 + 7];
                                    cObjInfo3.oilEvents = i79;
                                    if ((cObjInfo3.oilOEFlags & 16) == 0) {
                                        i2 = i79;
                                        arrayList = arrayList11;
                                    } else {
                                        short s21 = 0;
                                        int i80 = this.listPointers[i79 - EVTNUM(-786432)];
                                        if (i80 == 0) {
                                            i2 = i79;
                                        } else {
                                            while (this.eventPointersGroup[i80] != null) {
                                                CEventGroup cEventGroup4 = this.eventPointersGroup[i80];
                                                int i81 = i79;
                                                CEvent cEvent7 = cEventGroup4.evgEvents[this.eventPointersCnd[i80]];
                                                short s22 = ((PARAM_SHORT) cEvent7.evtParams[0]).value;
                                                int iEvg_FindAction = evg_FindAction(cEventGroup4, 0);
                                                i71 = cEventGroup4.evgNAct;
                                                CEvent cEvent8 = cEvent7;
                                                while (i71 > 0) {
                                                    CEvent cEvent9 = cEventGroup4.evgEvents[iEvg_FindAction];
                                                    int i82 = i71;
                                                    if (cEvent9.evtCode == ((cObjInfo3.oilType & 65535) | 524288)) {
                                                        s21 = (short) (s21 | s22);
                                                    }
                                                    i71 = i82 - 1;
                                                    iEvg_FindAction++;
                                                    cEvent8 = cEvent9;
                                                }
                                                i80++;
                                                i79 = i81;
                                            }
                                            i2 = i79;
                                        }
                                        cObjInfo3.oilWrap = (byte) s21;
                                        short s23 = cObjInfo3.oilOi;
                                        int i83 = 0;
                                        int i84 = 0;
                                        while (true) {
                                            int i85 = i71;
                                            arrayList = arrayList11;
                                            if (this.colBuffer[i83] != -1) {
                                                if (this.colBuffer[i83] != s23) {
                                                    s = s23;
                                                } else {
                                                    short s24 = this.colBuffer[i83 + 1];
                                                    if ((s24 & Short.MIN_VALUE) != 0) {
                                                        cObjInfo3.oilLimitFlags = (short) (cObjInfo3.oilLimitFlags | s24);
                                                        s = s23;
                                                    } else {
                                                        int i86 = 0;
                                                        while (true) {
                                                            if (i86 < i84) {
                                                                s = s23;
                                                                if (this.limitBuffer[i77 + i86] != s24) {
                                                                    i86++;
                                                                    s23 = s;
                                                                }
                                                            } else {
                                                                s = s23;
                                                            }
                                                        }
                                                        if (i86 == i84) {
                                                            this.limitBuffer[i84 + i77] = s24;
                                                            i84++;
                                                        }
                                                    }
                                                }
                                                i83 += 2;
                                                i71 = i85;
                                                arrayList11 = arrayList;
                                                s23 = s;
                                            } else if (i84 > 0) {
                                                cObjInfo3.oilLimitList = i77;
                                                this.limitBuffer[i84 + i77] = -1;
                                                i77 += i84 + 1;
                                                i71 = i85;
                                            } else {
                                                i71 = i85;
                                            }
                                        }
                                    }
                                    i78++;
                                    arrayList11 = arrayList;
                                }
                                this.rhEvents[0] = 0;
                                for (int i87 = 1; i87 <= 7; i87++) {
                                    this.rhEvents[i87] = iArr10[7 - i87];
                                }
                                for (int i88 = 0; i88 < this.rhPtr.rhMaxOI; i88++) {
                                    CObjInfo cObjInfo4 = this.rhPtr.rhOiList[i88];
                                    short s25 = cObjInfo4.oilObject;
                                    if ((s25 & Short.MIN_VALUE) == 0) {
                                        do {
                                            CObject cObject = this.rhPtr.rhObjectList[s25];
                                            cObject.hoEvents = cObjInfo4.oilEvents;
                                            cObject.hoOiList = cObjInfo4;
                                            cObject.hoLimitFlags = cObjInfo4.oilLimitFlags;
                                            if ((cObject.hoOEFlags & 16) != 0) {
                                                cObject.rom.rmWrapping = cObjInfo4.oilWrap;
                                            }
                                            if ((cObject.hoOEFlags & 512) != 0 && (cObject.hoLimitFlags & 256) == 0 && cObject.roc.rcSprite != null) {
                                                cObject.roc.rcSprite.setSpriteColFlag(0);
                                            }
                                            if ((cObject.hoOEFlags & 32768) == 0) {
                                                cObject.hoOEFlags &= -16385;
                                                if ((cObject.hoLimitFlags & 512) != 0 && (this.rhPtr.rhFrame.leFlags & 32) != 0) {
                                                    cObject.hoOEFlags |= 16384;
                                                }
                                                if ((cObject.hoLimitFlags & 1280) != 0) {
                                                    cObject.hoOEFlags |= 16384;
                                                }
                                            }
                                            s25 = cObject.hoNumNext;
                                        } while ((s25 & Short.MIN_VALUE) == 0);
                                    }
                                }
                                if (i55 != 0) {
                                    this.rhEventAlways = true;
                                    i = 0;
                                } else {
                                    i = 0;
                                    this.rhEventAlways = false;
                                }
                                if (i76 != 0) {
                                    this.rh4TimerEventsBase = i76;
                                } else {
                                    this.rh4TimerEventsBase = i;
                                }
                                this.colBuffer = null;
                                this.bReady = true;
                                return;
                            }
                            CEventGroup cEventGroup5 = this.events[i74];
                            if (cEventGroup5 == null) {
                                iArr = iArr11;
                                i3 = i72;
                                i4 = iMake_ColList1;
                                i5 = i50;
                                arrayList2 = arrayList7;
                                i6 = i51;
                                i7 = i52;
                                i8 = i54;
                                arrayList3 = arrayList9;
                                arrayList4 = arrayList10;
                                i9 = numberOfConditions;
                            } else {
                                int i89 = i73;
                                int i90 = 1;
                                int i91 = i71;
                                int i92 = 0;
                                ?? r16 = z4;
                                while (true) {
                                    iArr = iArr11;
                                    if (i92 < cEventGroup5.evgNCond) {
                                        CEvent cEvent10 = cEventGroup5.evgEvents[i92];
                                        if (cEvent10 == null) {
                                            i10 = i72;
                                            i11 = iMake_ColList1;
                                            i12 = i50;
                                            arrayList5 = arrayList7;
                                            i13 = i51;
                                            i14 = i52;
                                            i15 = i54;
                                            arrayList6 = arrayList9;
                                            arrayList10 = arrayList10;
                                            numberOfConditions = numberOfConditions;
                                        } else {
                                            i10 = i72;
                                            short sEVTTYPE5 = EVTTYPE(cEvent10.evtCode);
                                            int i93 = cEvent10.evtCode;
                                            int i94 = -EVTNUM(i93);
                                            if (i90 != 0) {
                                                i11 = iMake_ColList1;
                                                if (cEvent10.evtCode == -2686977) {
                                                    i12 = i50;
                                                    arrayList5 = arrayList7;
                                                    i13 = i51;
                                                    i14 = i52;
                                                    i15 = i54;
                                                    arrayList6 = arrayList9;
                                                    numberOfConditions = numberOfConditions;
                                                } else {
                                                    if ((cEvent10.evtFlags & 32) == 0) {
                                                        arrayList6 = arrayList9;
                                                    } else {
                                                        if ((cEventGroup5.evgFlags & Short.MIN_VALUE) != 0) {
                                                            if (arrayList8.size() <= 0) {
                                                                arrayList6 = arrayList9;
                                                            } else {
                                                                ((ArrayList) arrayList8.get(arrayList8.size() - 1)).add(cEventGroup5);
                                                                arrayList6 = arrayList9;
                                                                ((ArrayList) arrayList6.get(arrayList9.size() - 1)).add(Integer.valueOf(i92));
                                                            }
                                                        } else {
                                                            arrayList6 = arrayList9;
                                                            numberOfConditions = numberOfConditions;
                                                            this.eventPointersGroup[i10] = cEventGroup5;
                                                            this.eventPointersCnd[i10] = (short) i92;
                                                            i16 = i10 + 1;
                                                        }
                                                        if (sEVTTYPE5 < 0) {
                                                            int i95 = iArr10[sEVTTYPE5 + 7] + i94;
                                                            i10 = i16;
                                                            this.eventPointersGroup[iArr[i95]] = cEventGroup5;
                                                            this.eventPointersCnd[iArr[i95]] = (short) i92;
                                                            iArr[i95] = iArr[i95] + 1;
                                                            if (cEvent10.evtCode == -983041) {
                                                                i12 = i50;
                                                                arrayList5 = arrayList7;
                                                                i13 = i51;
                                                                i14 = i52;
                                                                i15 = i54;
                                                            } else {
                                                                i91 = 0;
                                                                z2 = false;
                                                                cEvent = cEventGroup5.evgEvents[0];
                                                                while (true) {
                                                                    i12 = i50;
                                                                    if (i91 < cEventGroup5.evgNCond) {
                                                                        i13 = i51;
                                                                        if (cEvent.evtCode == -1507329 && cEvent.evtCode != -1572865) {
                                                                            i91++;
                                                                            cEvent = cEventGroup5.evgEvents[i91];
                                                                            i50 = i12;
                                                                            i51 = i13;
                                                                        }
                                                                    } else {
                                                                        i13 = i51;
                                                                    }
                                                                }
                                                                if (i91 < cEventGroup5.evgNCond) {
                                                                    z2 = true;
                                                                }
                                                                if (cEvent10.evtParams[0].code == 11) {
                                                                    i21 = ((PARAM_SHORT) cEvent10.evtParams[0]).value - 1;
                                                                    if (i21 < 0 && i21 < this.numberOfIndexedFastLoops) {
                                                                        CPosOnLoop cPosOnLoop2 = this.rhPtr.rh4PosOnLoop.get(i21);
                                                                        cPosOnLoop2.addOnLoop(cEventGroup5);
                                                                        cPosOnLoop2.m_bOR |= z2;
                                                                    }
                                                                    arrayList5 = arrayList7;
                                                                    i14 = i52;
                                                                    i15 = i54;
                                                                } else {
                                                                    i91 = i91;
                                                                    cParamExpression = (CParamExpression) cEvent10.evtParams[0];
                                                                    if (cParamExpression.tokens[0].code == 262143 || cParamExpression.tokens[r16].code != 0) {
                                                                        arrayList5 = arrayList7;
                                                                        i14 = i52;
                                                                        i15 = i54;
                                                                        this.complexOnLoop = r16;
                                                                    } else {
                                                                        CPosOnLoop cPosOnLoop3 = null;
                                                                        String lowerCase = ((EXP_STRING) cParamExpression.tokens[0]).string.toLowerCase();
                                                                        this.rhPtr.addFastLoop(lowerCase);
                                                                        int size = arrayList7.size();
                                                                        int i96 = 0;
                                                                        int i97 = 0;
                                                                        while (i97 < size) {
                                                                            int i98 = size;
                                                                            CPosStartLoop cPosStartLoop = (CPosStartLoop) arrayList7.get(i97);
                                                                            int i99 = i97;
                                                                            if (!cPosStartLoop.m_name.equalsIgnoreCase(lowerCase)) {
                                                                                arrayList7 = arrayList7;
                                                                                i19 = i52;
                                                                                i20 = i54;
                                                                            } else {
                                                                                ArrayList<CPosOnLoop> arrayList12 = this.rhPtr.rh4PosOnLoop;
                                                                                if (arrayList12 == null) {
                                                                                    CRun cRun2 = this.rhPtr;
                                                                                    ArrayList<CPosOnLoop> arrayList13 = new ArrayList<>();
                                                                                    cRun2.rh4PosOnLoop = arrayList13;
                                                                                    arrayList12 = arrayList13;
                                                                                }
                                                                                if (cPosOnLoop3 != null) {
                                                                                    i19 = i52;
                                                                                    i20 = i54;
                                                                                } else {
                                                                                    int size2 = arrayList12.size();
                                                                                    CPosOnLoop cPosOnLoop4 = cPosOnLoop3;
                                                                                    int i100 = 0;
                                                                                    while (true) {
                                                                                        if (i100 < size2) {
                                                                                            i19 = i52;
                                                                                            CPosOnLoop cPosOnLoop5 = arrayList12.get(i100);
                                                                                            i20 = i54;
                                                                                            if (!lowerCase.equalsIgnoreCase(cPosOnLoop5.m_name)) {
                                                                                                i100++;
                                                                                                cPosOnLoop4 = cPosOnLoop5;
                                                                                                i54 = i20;
                                                                                                i52 = i19;
                                                                                            } else {
                                                                                                cPosOnLoop4 = cPosOnLoop5;
                                                                                            }
                                                                                        } else {
                                                                                            i19 = i52;
                                                                                            i20 = i54;
                                                                                        }
                                                                                    }
                                                                                    if (i100 != size2) {
                                                                                        cPosOnLoop = cPosOnLoop4;
                                                                                    } else {
                                                                                        cPosOnLoop = new CPosOnLoop(lowerCase);
                                                                                        arrayList12.add(cPosOnLoop);
                                                                                    }
                                                                                    cPosOnLoop.addOnLoop(cEventGroup5);
                                                                                    cPosOnLoop.m_bOR |= z2;
                                                                                    i96 = i100;
                                                                                    cPosOnLoop3 = cPosOnLoop;
                                                                                }
                                                                                cPosStartLoop.m_expPtr.comparaison = (short) (i96 + 1);
                                                                            }
                                                                            i97 = i99 + 1;
                                                                            size = i98;
                                                                            i54 = i20;
                                                                            arrayList7 = arrayList7;
                                                                            i52 = i19;
                                                                        }
                                                                        arrayList5 = arrayList7;
                                                                        i14 = i52;
                                                                        i15 = i54;
                                                                        if (cPosOnLoop3 == null) {
                                                                            ArrayList<CPosOnLoop> arrayList14 = this.rhPtr.rh4PosOnLoop;
                                                                            if (arrayList14 == null) {
                                                                                CRun cRun3 = this.rhPtr;
                                                                                ArrayList<CPosOnLoop> arrayList15 = new ArrayList<>();
                                                                                arrayList14 = arrayList15;
                                                                                cRun3.rh4PosOnLoop = arrayList15;
                                                                            }
                                                                            int size3 = arrayList14.size();
                                                                            for (int i101 = 0; i101 < size3; i101++) {
                                                                                cPosOnLoop3 = arrayList14.get(i101);
                                                                                if (lowerCase.equalsIgnoreCase(cPosOnLoop3.m_name)) {
                                                                                    if (i101 == size3) {
                                                                                        cPosOnLoop3 = new CPosOnLoop(lowerCase);
                                                                                        arrayList14.add(cPosOnLoop3);
                                                                                    }
                                                                                    cPosOnLoop3.addOnLoop(cEventGroup5);
                                                                                    cPosOnLoop3.m_bOR |= z2;
                                                                                }
                                                                            }
                                                                            if (i101 == size3) {
                                                                                cPosOnLoop3 = new CPosOnLoop(lowerCase);
                                                                                arrayList14.add(cPosOnLoop3);
                                                                            }
                                                                            cPosOnLoop3.addOnLoop(cEventGroup5);
                                                                            cPosOnLoop3.m_bOR |= z2;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            i10 = i16;
                                                            i12 = i50;
                                                            arrayList5 = arrayList7;
                                                            i13 = i51;
                                                            i14 = i52;
                                                            i15 = i54;
                                                            i17 = 0;
                                                            sQual_GetFirstOiList = qual_GetFirstOiList(cEvent10.evtOiList);
                                                            while (sQual_GetFirstOiList != -1) {
                                                                int i102 = iArr10[sQual_GetFirstOiList + 7] + i94;
                                                                this.eventPointersGroup[iArr[i102]] = cEventGroup5;
                                                                this.eventPointersCnd[iArr[i102]] = (short) i92;
                                                                iArr[i102] = iArr[i102] + 1;
                                                                sArr[i17] = sQual_GetFirstOiList;
                                                                sQual_GetFirstOiList = qual_GetNextOiList();
                                                                i17++;
                                                            }
                                                            sArr[i17] = -1;
                                                            if (getEventCode(i93) == -917504) {
                                                                sQual_GetFirstOiList2 = qual_GetFirstOiList(((PARAM_OBJECT) cEvent10.evtParams[0]).oiList);
                                                                while (sQual_GetFirstOiList2 != -1) {
                                                                    i18 = 0;
                                                                    while (sArr[i18] != sQual_GetFirstOiList2 && sArr[i18] != -1) {
                                                                        i18++;
                                                                    }
                                                                    if (sArr[i18] == -1) {
                                                                        int i103 = iArr10[sQual_GetFirstOiList2 + 7] + i94;
                                                                        this.eventPointersGroup[iArr[i103]] = cEventGroup5;
                                                                        this.eventPointersCnd[iArr[i103]] = (short) i92;
                                                                        iArr[i103] = iArr[i103] + 1;
                                                                    }
                                                                    sQual_GetFirstOiList2 = qual_GetNextOiList();
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i16 = i10;
                                                    if (sEVTTYPE5 < 0) {
                                                        int i910 = iArr10[sEVTTYPE5 + 7] + i94;
                                                        i10 = i16;
                                                        this.eventPointersGroup[iArr[i910]] = cEventGroup5;
                                                        this.eventPointersCnd[iArr[i910]] = (short) i92;
                                                        iArr[i910] = iArr[i910] + 1;
                                                        if (cEvent10.evtCode == -983041) {
                                                            i12 = i50;
                                                            arrayList5 = arrayList7;
                                                            i13 = i51;
                                                            i14 = i52;
                                                            i15 = i54;
                                                        } else {
                                                            i91 = 0;
                                                            z2 = false;
                                                            cEvent = cEventGroup5.evgEvents[0];
                                                            while (true) {
                                                                i12 = i50;
                                                                if (i91 < cEventGroup5.evgNCond) {
                                                                    i13 = i51;
                                                                    if (cEvent.evtCode == -1507329) {
                                                                    }
                                                                } else {
                                                                    i13 = i51;
                                                                }
                                                                i91++;
                                                                cEvent = cEventGroup5.evgEvents[i91];
                                                                i50 = i12;
                                                                i51 = i13;
                                                            }
                                                            if (i91 < cEventGroup5.evgNCond) {
                                                                z2 = true;
                                                            }
                                                            if (cEvent10.evtParams[0].code == 11) {
                                                                i21 = ((PARAM_SHORT) cEvent10.evtParams[0]).value - 1;
                                                                if (i21 < 0) {
                                                                }
                                                                arrayList5 = arrayList7;
                                                                i14 = i52;
                                                                i15 = i54;
                                                            } else {
                                                                i91 = i91;
                                                                cParamExpression = (CParamExpression) cEvent10.evtParams[0];
                                                                if (cParamExpression.tokens[0].code == 262143) {
                                                                    arrayList5 = arrayList7;
                                                                    i14 = i52;
                                                                    i15 = i54;
                                                                    this.complexOnLoop = r16;
                                                                } else {
                                                                    arrayList5 = arrayList7;
                                                                    i14 = i52;
                                                                    i15 = i54;
                                                                    this.complexOnLoop = r16;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        i10 = i16;
                                                        i12 = i50;
                                                        arrayList5 = arrayList7;
                                                        i13 = i51;
                                                        i14 = i52;
                                                        i15 = i54;
                                                        i17 = 0;
                                                        sQual_GetFirstOiList = qual_GetFirstOiList(cEvent10.evtOiList);
                                                        while (sQual_GetFirstOiList != -1) {
                                                            int i104 = iArr10[sQual_GetFirstOiList + 7] + i94;
                                                            this.eventPointersGroup[iArr[i104]] = cEventGroup5;
                                                            this.eventPointersCnd[iArr[i104]] = (short) i92;
                                                            iArr[i104] = iArr[i104] + 1;
                                                            sArr[i17] = sQual_GetFirstOiList;
                                                            sQual_GetFirstOiList = qual_GetNextOiList();
                                                            i17++;
                                                        }
                                                        sArr[i17] = -1;
                                                        if (getEventCode(i93) == -917504) {
                                                            sQual_GetFirstOiList2 = qual_GetFirstOiList(((PARAM_OBJECT) cEvent10.evtParams[0]).oiList);
                                                            while (sQual_GetFirstOiList2 != -1) {
                                                                i18 = 0;
                                                                while (sArr[i18] != sQual_GetFirstOiList2) {
                                                                    i18++;
                                                                }
                                                                if (sArr[i18] == -1) {
                                                                    int i105 = iArr10[sQual_GetFirstOiList2 + 7] + i94;
                                                                    this.eventPointersGroup[iArr[i105]] = cEventGroup5;
                                                                    this.eventPointersCnd[iArr[i105]] = (short) i92;
                                                                    iArr[i105] = iArr[i105] + 1;
                                                                }
                                                                sQual_GetFirstOiList2 = qual_GetNextOiList();
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                i11 = iMake_ColList1;
                                                i12 = i50;
                                                arrayList5 = arrayList7;
                                                i13 = i51;
                                                i14 = i52;
                                                i15 = i54;
                                                arrayList6 = arrayList9;
                                                numberOfConditions = numberOfConditions;
                                            }
                                            int i106 = 0;
                                            if (cEvent10.evtCode == -1507329 || cEvent10.evtCode == -1572865) {
                                                i106 = 1;
                                            }
                                            if (cEvent10.evtCode != -2686977 || arrayList8.size() <= 0) {
                                                i90 = i106;
                                            } else {
                                                int size4 = arrayList10.size() - 1;
                                                arrayList10 = arrayList10;
                                                ((PARAM_CHILDEVENT) arrayList10.get(size4)).evgOffsetList = i89;
                                                arrayList10.remove(size4);
                                                int size5 = arrayList8.size() - 1;
                                                ArrayList arrayList16 = (ArrayList) arrayList8.get(size5);
                                                ArrayList arrayList17 = (ArrayList) arrayList6.get(size5);
                                                int i107 = 0;
                                                while (true) {
                                                    int i108 = i89;
                                                    if (i107 < arrayList16.size()) {
                                                        this.eventPointersGroup[i108] = (CEventGroup) arrayList16.get(i107);
                                                        this.eventPointersCnd[i108] = (short) ((Integer) arrayList17.get(i107)).intValue();
                                                        i89 = i108 + 1;
                                                        i107++;
                                                    } else {
                                                        arrayList8.remove(size5);
                                                        arrayList6.remove(size5);
                                                        this.eventPointersGroup[i108] = null;
                                                        this.eventPointersCnd[i108] = 0;
                                                        i89 = i108 + 1;
                                                        i90 = i106;
                                                    }
                                                }
                                            }
                                        }
                                        i92++;
                                        arrayList10 = arrayList10;
                                        numberOfConditions = numberOfConditions;
                                        iArr11 = iArr;
                                        iMake_ColList1 = i11;
                                        i50 = i12;
                                        i51 = i13;
                                        i54 = i15;
                                        arrayList7 = arrayList5;
                                        i52 = i14;
                                        r16 = 1;
                                        arrayList9 = arrayList6;
                                        i72 = i10;
                                    } else {
                                        i3 = i72;
                                        i4 = iMake_ColList1;
                                        i5 = i50;
                                        arrayList2 = arrayList7;
                                        i6 = i51;
                                        i7 = i52;
                                        i8 = i54;
                                        arrayList3 = arrayList9;
                                        arrayList4 = arrayList10;
                                        i9 = numberOfConditions;
                                        if ((cEventGroup5.evgFlags & 64) != 0) {
                                            ArrayList arrayList18 = new ArrayList();
                                            ArrayList arrayList19 = new ArrayList();
                                            arrayList8.add(arrayList18);
                                            arrayList3.add(arrayList19);
                                            for (int i109 = 0; i109 < cEventGroup5.evgNAct; i109++) {
                                                CEvent cEvent11 = cEventGroup5.evgEvents[cEventGroup5.evgNCond + i109];
                                                if (cEvent11.evtCode == 2883583) {
                                                    if (cEvent11.evtNParams > 0) {
                                                        arrayList4.add((PARAM_CHILDEVENT) cEvent11.evtParams[0]);
                                                    }
                                                }
                                            }
                                        }
                                        i73 = i89;
                                        i71 = i91;
                                    }
                                }
                            }
                            i74++;
                            arrayList10 = arrayList4;
                            numberOfConditions = i9;
                            i68 = i75;
                            iArr11 = iArr;
                            iMake_ColList1 = i4;
                            i50 = i5;
                            i51 = i6;
                            i54 = i8;
                            arrayList7 = arrayList2;
                            i52 = i7;
                            z4 = true;
                            arrayList9 = arrayList3;
                            i72 = i3;
                        }
                    }
                }
            }
        }
    }

    public void AddColList(short oiList, short oiNum, short oiList2, short oiNum2) {
        short[] oilColList;
        int rhGameFlags = this.rhPtr.rhGameFlags;
        if ((rhGameFlags & 16) != 0) {
            return;
        }
        if (oiNum < 0) {
            if (this.qualToOiListFull != null) {
                CQualToOiList qoil = this.qualToOiListFull[oiList & ShortCompanionObject.MAX_VALUE];
                for (int index = 0; index < qoil.qoiList.length; index += 2) {
                    AddColList(qoil.qoiList[index + 1], qoil.qoiList[index], oiList2, oiNum2);
                }
                return;
            }
            return;
        }
        if (oiNum2 < 0) {
            if (this.qualToOiListFull != null) {
                CQualToOiList qoil2 = this.qualToOiListFull[oiList2 & ShortCompanionObject.MAX_VALUE];
                for (int index2 = 0; index2 < qoil2.qoiList.length; index2 += 2) {
                    AddColList(oiList, oiNum, qoil2.qoiList[index2 + 1], qoil2.qoiList[index2]);
                }
                return;
            }
            return;
        }
        CObjInfo oilPtr = this.rhPtr.rhOiList[oiList];
        int idx = 0;
        short[] oilColList2 = oilPtr.oilColList;
        if (oilColList2 == null) {
            oilColList = new short[2];
            oilPtr.oilColList = oilColList;
        } else {
            idx = oilColList2.length;
            for (int n = 0; n < idx; n += 2) {
                if (oiNum2 == oilColList2[n]) {
                    return;
                }
            }
            short[] newList = Arrays.copyOf(oilColList2, idx + 2);
            oilPtr.oilColList = newList;
            oilColList = newList;
        }
        oilColList[idx] = oiNum2;
        oilColList[idx + 1] = oiList2;
    }

    public void replaceBoxCollisionModes(short oiList, short oiNum, short oiList2, short oiNum2) {
        if ((this.rhPtr.rhGameFlags & 16) != 0) {
            return;
        }
        if (oiNum < 0) {
            if (this.qualToOiListFull != null) {
                CQualToOiList qoil = this.qualToOiListFull[oiList & ShortCompanionObject.MAX_VALUE];
                for (int index = 0; index < qoil.qoiList.length; index += 2) {
                    replaceBoxCollisionModes(qoil.qoiList[index + 1], qoil.qoiList[index], oiList2, oiNum2);
                }
                return;
            }
            return;
        }
        if (oiNum2 < 0) {
            if (this.qualToOiListFull != null) {
                CQualToOiList qoil2 = this.qualToOiListFull[oiList2 & ShortCompanionObject.MAX_VALUE];
                for (int index2 = 0; index2 < qoil2.qoiList.length; index2 += 2) {
                    replaceBoxCollisionModes(oiList, oiNum, qoil2.qoiList[index2 + 1], qoil2.qoiList[index2]);
                }
                return;
            }
            return;
        }
        CObjInfo oilPtr = this.rhPtr.rhOiList[oiList];
        CObjInfo oilPtr2 = this.rhPtr.rhOiList[oiList2];
        if (oilPtr.oilType == 2 && oilPtr2.oilType == 2 && (oilPtr.oilOCFlags2 & 4) != (oilPtr2.oilOCFlags2 & 4)) {
            short oi = oiNum;
            if ((oilPtr2.oilOCFlags2 & 4) != 0) {
                oilPtr = oilPtr2;
                oi = oiNum2;
            }
            COI oiPtr = this.rhPtr.rhApp.OIList.getOIFromHandle(oi);
            CObjectCommon ocPtr = (CObjectCommon) oiPtr.oiOC;
            boolean isPhysics = false;
            if ((ocPtr.ocOEFlags & 16) != 0 && ocPtr.ocMovements != null && ocPtr.ocMovements.nMovements > 0) {
                CMoveDef mvPtr = ocPtr.ocMovements.moveList[0];
                if (mvPtr.mvType == 14) {
                    CMoveDefExtension mvPtrExt = (CMoveDefExtension) mvPtr;
                    isPhysics = mvPtrExt.isPhysics;
                }
            }
            if (!isPhysics) {
                oilPtr.oilOCFlags2 = (short) (oilPtr.oilOCFlags2 & (-5));
                short i = oilPtr.oilObject;
                while (i >= 0) {
                    CActive pHo = (CActive) this.rhPtr.rhObjectList[i];
                    if (pHo != null && pHo.roc != null && pHo.roc.rcSprite != null) {
                        pHo.roc.rcSprite.sprFlags &= -257;
                    }
                    i = pHo.hoNumNext;
                }
                if (this.rhPtr.rhApp.OIList.oiLoaded != null && this.rhPtr.rhApp.OIList.oiLoaded[oi] != 0) {
                    oiPtr.enumElements(this, null);
                }
            }
        }
    }

    @Override // Banks.IEnum
    public int enumerate(int num) {
        CImage image = this.rhPtr.rhApp.imageBank.getImageFromHandle(num);
        if (image != null) {
            image.setOpaqueMask(true);
            return -1;
        }
        return -1;
    }

    public void unBranchPrograms() {
        this.bReady = false;
        this.limitBuffer = null;
        this.listPointers = null;
        this.eventPointersGroup = null;
        this.eventPointersCnd = null;
    }

    short get_OiListOffset(short oi, short type) {
        if ((oi & Short.MIN_VALUE) != 0) {
            int q = 0;
            while (true) {
                if (oi != this.qualifiers[q].qOi || type != this.qualifiers[q].qType) {
                    q++;
                } else {
                    return (short) (32768 | q);
                }
            }
        } else {
            int n = 0;
            while (n < this.rhPtr.rhMaxOI && this.rhPtr.rhOiList[n].oilOi != oi) {
                n++;
            }
            return (short) n;
        }
    }

    boolean isTypeRealSprite(short type) {
        for (int oil = 0; oil < this.rhPtr.rhMaxOI; oil++) {
            if (this.rhPtr.rhOiList[oil].oilOi != -1 && this.rhPtr.rhOiList[oil].oilType == type) {
                return (this.rhPtr.rhOiList[oil].oilOEFlags & 512) != 0 && (this.rhPtr.rhOiList[oil].oilOEFlags & 4096) == 0;
            }
        }
        return true;
    }

    short qual_GetFirstOiList(short o) {
        if ((Short.MIN_VALUE & o) == 0) {
            this.qualOilPtr = -1;
            return o;
        }
        if (o == -1) {
            return (short) -1;
        }
        this.qualOilPtr = (short) (o & ShortCompanionObject.MAX_VALUE);
        this.qualOilPos = 0;
        return qual_GetNextOiList();
    }

    short qual_GetNextOiList() {
        if (this.qualOilPtr == -1 || this.qualOilPos >= this.qualToOiListFull[this.qualOilPtr].qoiList.length) {
            return (short) -1;
        }
        short o = this.qualToOiListFull[this.qualOilPtr].qoiList[this.qualOilPos + 1];
        this.qualOilPos += 2;
        return o;
    }

    short qual_GetFirstOiList2(short o) {
        if ((Short.MIN_VALUE & o) == 0) {
            this.qualOilPtr2 = -1;
            return o;
        }
        if (o == -1) {
            return (short) -1;
        }
        this.qualOilPtr2 = (short) (o & ShortCompanionObject.MAX_VALUE);
        this.qualOilPos2 = 0;
        return qual_GetNextOiList2();
    }

    short qual_GetNextOiList2() {
        if (this.qualOilPtr2 == -1 || this.qualOilPos2 >= this.qualToOiListFull[this.qualOilPtr2].qoiList.length) {
            return (short) -1;
        }
        short o = this.qualToOiListFull[this.qualOilPtr2].qoiList[this.qualOilPos2 + 1];
        this.qualOilPos2 += 2;
        return o;
    }

    int make_ColList1(CEventGroup evgPtr, int colList, short oi1) {
        CObjInfo[] localOiList = this.rhPtr.rhOiList;
        int evgNCond = evgPtr.evgNCond;
        CEvent[] evgEvents = evgPtr.evgEvents;
        int colList2 = colList;
        for (int evt = 0; evt < evgNCond; evt++) {
            CEvent evtPtr = evgEvents[evt];
            if (EVTTYPE(evtPtr.evtCode) >= 2) {
                short flag = -32752;
                int code = getEventCode(evtPtr.evtCode);
                switch (code) {
                    case -917504:
                        CParam evpPtr = evtPtr.evtParams[0];
                        short oiList = ((PARAM_OBJECT) evpPtr).oiList;
                        HashSet<Pair> uniquePairs = new HashSet<>();
                        short o = qual_GetFirstOiList(evtPtr.evtOiList);
                        for (short s = -1; o != s; s = -1) {
                            short oi2 = localOiList[o].oilOi;
                            if (oi1 == oi2) {
                                flag = 0;
                                colList2 = make_ColList2(colList2, oi1, oiList, uniquePairs);
                            }
                            o = qual_GetNextOiList();
                        }
                        if (flag != 0) {
                            short o2 = qual_GetFirstOiList(oiList);
                            while (o2 != -1) {
                                short oi3 = localOiList[o2].oilOi;
                                if (oi1 == oi3) {
                                    colList2 = make_ColList2(colList2, oi1, evtPtr.evtOiList, uniquePairs);
                                }
                                o2 = qual_GetNextOiList();
                            }
                            continue;
                        }
                        break;
                    case -851968:
                        break;
                    case -786432:
                        CParam evpPtr2 = evtPtr.evtParams[0];
                        flag = (short) (((PARAM_SHORT) evpPtr2).value + Short.MIN_VALUE);
                        break;
                    default:
                        continue;
                }
                short o3 = qual_GetFirstOiList(evtPtr.evtOiList);
                while (o3 != -1) {
                    short oi4 = localOiList[o3].oilOi;
                    if (oi1 == oi4) {
                        int colList3 = colList2 + 1;
                        this.colBuffer[colList2] = oi1;
                        this.colBuffer[colList3] = flag;
                        colList2 = colList3 + 1;
                    }
                    o3 = qual_GetNextOiList();
                }
            }
        }
        return colList2;
    }

    int make_ColList2(int colList, short oi1, short ol, HashSet<Pair> uniquePairs) {
        CObjInfo[] localOiList = this.rhPtr.rhOiList;
        short o = qual_GetFirstOiList(ol);
        while (o != -1) {
            short oi2 = localOiList[o].oilOi;
            Pair pair = new Pair(oi1, oi2);
            if (!uniquePairs.contains(pair)) {
                uniquePairs.add(pair);
                int colList2 = colList + 1;
                this.colBuffer[colList] = oi1;
                this.colBuffer[colList2] = oi2;
                colList = colList2 + 1;
            }
            o = qual_GetNextOiList();
        }
        return colList;
    }

    class Pair {
        private final short oi1;
        private final short oi2;

        public Pair(short oi1, short oi2) {
            this.oi1 = oi1;
            this.oi2 = oi2;
        }

        public int hashCode() {
            return this.oi1 ^ this.oi2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pair)) {
                return false;
            }
            Pair other = (Pair) obj;
            return this.oi1 == other.oi1 && this.oi2 == other.oi2;
        }
    }

    public int getCollisionFlags() {
        int flag = 0;
        if (this.events == null) {
            return 0;
        }
        for (CEventGroup evgPtr : this.events) {
            if (evgPtr != null) {
                int i = evgPtr.evgNAct + evgPtr.evgNCond;
                for (CEvent evtPtr : evgPtr.evgEvents) {
                    if (evtPtr != null && evtPtr.evtNParams > 0) {
                        for (CParam evpPtr : evtPtr.evtParams) {
                            if (evpPtr != null && evpPtr.code == 43) {
                                PARAM_SHORT p = (PARAM_SHORT) evpPtr;
                                int value = p.value;
                                int i2 = 1;
                                if (value != 1) {
                                    i2 = 2;
                                    if (value != 2) {
                                        i2 = 0;
                                    }
                                }
                                flag = i2 | flag;
                            }
                        }
                    }
                }
            }
        }
        return flag;
    }

    public void enumSounds(IEnum musics, IEnum sounds) {
        for (int evg = 0; evg < this.nEvents; evg++) {
            CEventGroup evgPtr = this.events[evg];
            int evgPtr_size = evgPtr.evgNCond + evgPtr.evgNAct;
            for (int evt = 0; evt < evgPtr_size; evt++) {
                CEvent evtPtr = evgPtr.evgEvents[evt];
                if (evtPtr != null) {
                    for (int p = 0; p < evtPtr.evtNParams; p++) {
                        switch (evtPtr.evtParams[p].code) {
                            case 6:
                            case 35:
                                PARAM_SAMPLE pSample = (PARAM_SAMPLE) evtPtr.evtParams[p];
                                sounds.enumerate(pSample.sndHandle);
                                break;
                            case 7:
                            case 36:
                                PARAM_SAMPLE pSample2 = (PARAM_SAMPLE) evtPtr.evtParams[p];
                                musics.enumerate(pSample2.sndHandle);
                                break;
                        }
                    }
                }
            }
        }
    }

    int evg_FindAction(CEventGroup evgPtr, int n) {
        return evgPtr.evgNCond + n;
    }

    public short EVTTYPE(int code) {
        return (short) (65535 & code);
    }

    public short EVTNUM(int code) {
        return (short) ((code >>> 16) & 65535);
    }

    public int getEventCode(int code) {
        return (-65536) & code;
    }

    public void endForEach() {
        this.callEndForEach = false;
        CForEach saveForEach = this.rhPtr.rh4CurrentForEach;
        CForEach saveForEach2 = this.rhPtr.rh4CurrentForEach2;
        while (true) {
            CForEach pForEach = this.rhPtr.rh4ForEachs;
            CForEach pForEach2 = null;
            CForEach pPrevious = null;
            while (pForEach != null) {
                if (pForEach.index < 0) {
                    pForEach2 = pForEach.next;
                    if (pForEach2 == null) {
                        break;
                    }
                    if (pForEach2.named.booleanValue()) {
                        if (!pForEach.named.booleanValue() || !pForEach.name.equalsIgnoreCase(pForEach2.name)) {
                            pForEach2 = null;
                            break;
                        }
                        break;
                    }
                    if (pForEach.nID == pForEach2.nID) {
                        break;
                    }
                    pForEach2 = null;
                    break;
                }
                pPrevious = pForEach;
                pForEach = pForEach.next;
            }
            if (pForEach != null) {
                int nCondition = -2686976;
                int nCondition2 = -2686976;
                if (!pForEach.named.booleanValue() && pForEach.number > 0) {
                    CObject pHo = pForEach.objects[0];
                    nCondition = this.rhPtr.rhEvtProg.forEachLoopIDToConditionCode(pHo.hoType, pForEach.nID);
                }
                if (pForEach2 != null && !pForEach2.named.booleanValue() && pForEach2.number > 0) {
                    CObject pHo2 = pForEach2.objects[0];
                    nCondition2 = this.rhPtr.rhEvtProg.forEachLoopIDToConditionCode(pHo2.hoType, pForEach2.nID);
                }
                pForEach.stop = false;
                pForEach.index = 0;
                while (pForEach.index < pForEach.number) {
                    this.rhPtr.rh4CurrentForEach = pForEach;
                    this.rhPtr.rh4CurrentForEach2 = pForEach2;
                    if (pForEach2 != null) {
                        pForEach2.index = pForEach.index;
                    }
                    this.rh2ActionOn = false;
                    handle_Event(pForEach.objects[pForEach.index], nCondition);
                    if (pForEach.stop.booleanValue()) {
                        break;
                    } else {
                        pForEach.index++;
                    }
                }
                if (pForEach2 != null) {
                    pForEach2.stop = false;
                    pForEach2.index = 0;
                    while (pForEach2.index < pForEach2.number) {
                        this.rhPtr.rh4CurrentForEach = pForEach2;
                        this.rhPtr.rh4CurrentForEach2 = pForEach;
                        if (pForEach != null) {
                            pForEach.index = pForEach2.index;
                        }
                        this.rh2ActionOn = false;
                        handle_Event(pForEach2.objects[pForEach2.index], nCondition2);
                        if (pForEach2.stop.booleanValue()) {
                            break;
                        } else {
                            pForEach2.index++;
                        }
                    }
                }
                if (pForEach2 != null) {
                    pForEach.next = pForEach2.next;
                }
                if (pPrevious == null) {
                    this.rhPtr.rh4ForEachs = pForEach.next;
                } else {
                    pPrevious.next = pForEach.next;
                }
            } else {
                this.rhPtr.rh4CurrentForEach = saveForEach;
                this.rhPtr.rh4CurrentForEach2 = saveForEach2;
                return;
            }
        }
    }

    public void addForEach(String pName, int nID, CObject pHo, short oi) {
        CForEach pForEachPrevious = null;
        for (CForEach pForEach = this.rhPtr.rh4ForEachs; pForEach != null; pForEach = pForEach.next) {
            if (pForEach.oi == oi && ((pName == null && pForEach.nID == nID) || (pName != null && pName.equalsIgnoreCase(pForEach.name)))) {
                pForEach.addObject(pHo);
                return;
            }
            pForEachPrevious = pForEach;
        }
        CForEach pForEach2 = new CForEach();
        if (pForEachPrevious != null) {
            pForEachPrevious.next = pForEach2;
        } else {
            this.rhPtr.rh4ForEachs = pForEach2;
        }
        pForEach2.next = null;
        pForEach2.oi = oi;
        pForEach2.addObject(pHo);
        pForEach2.index = -1;
        pForEach2.name = null;
        pForEach2.named = false;
        if (pName != null) {
            pForEach2.name = pName.toLowerCase();
            pForEach2.named = true;
        }
        pForEach2.nID = nID;
    }
}
