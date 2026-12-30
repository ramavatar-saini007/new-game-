package Conditions;

import Application.CRunApp;
import Events.CEvent;
import Events.CEventGroup;
import Expressions.CValue;
import Expressions.EXP_STRING;
import Objects.CObject;
import Params.CParam;
import Params.CParamExpression;
import Params.PARAM_OBJECT;
import Params.PARAM_SHORT;
import RunLoop.CRun;
import Runtime.Log;
import androidx.core.internal.view.SupportMenu;
import com.google.android.play.core.assetpacks.model.AssetPackErrorCode;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes14.dex */
public abstract class CCnd extends CEvent {
    public static final int NUM_ONEVENT = 6;
    public static short[] oiOneObjectList = new short[2];
    public short evtIdentifier;

    public abstract boolean eva1(CRun cRun, CObject cObject);

    public abstract boolean eva2(CRun cRun);

    public static CCnd create(CRunApp app) {
        boolean bCompareG = false;
        long debut = app.file.getFilePointer();
        short size = app.file.readAShort();
        CCnd cnd = null;
        int c = app.file.readAInt();
        switch (c) {
            case -5505022:
            case -5505015:
            case -5439486:
            case -5439484:
            case -5439479:
            case -5373950:
            case -5373943:
            case -5308414:
            case -5308407:
            case -1638401:
            case -1441797:
            case -1376261:
            case -1376257:
            case -1310725:
            case -1310721:
            case -1245189:
            case -1179653:
            case -1114117:
            case -1048581:
            case -983045:
            case -917509:
            case -851973:
            case -786437:
            case -786433:
            case -720901:
            case -720897:
            case -655365:
            case -589830:
            case -589827:
            case -524294:
            case -524291:
            case -524290:
            case -524289:
            case -458758:
            case -458757:
            case -458755:
            case -458754:
            case -393221:
            case -393218:
            case -327685:
            case -327684:
            case -327683:
            case -327682:
            case -262151:
            case -262149:
            case -262148:
            case -262147:
            case -262146:
            case -262145:
            case -196615:
            case -196614:
            case -196613:
            case -196612:
            case -196611:
            case -196610:
            case -196609:
            case -131078:
            case -131077:
            case -131076:
            case -131075:
            case -131074:
            case -65542:
            case -65541:
            case -65540:
            case -65538:
            case AssetPackErrorCode.ACCESS_DENIED /* -7 */:
            case AssetPackErrorCode.NETWORK_ERROR /* -6 */:
            case AssetPackErrorCode.API_NOT_AVAILABLE /* -5 */:
                break;
            case -5373948:
                cnd = new CND_QFALSE();
                break;
            case -5308412:
                cnd = new CND_QEXACT();
                break;
            case -5308409:
                cnd = new CND_CCOUNTER();
                break;
            case -2752513:
                cnd = new CND_STARTCHILDEVENT();
                break;
            case -2686977:
                cnd = new CND_NEVER();
                break;
            case -2555905:
                cnd = new CND_RUNNINGAS();
                break;
            case -2490369:
                cnd = new CND_COMPAREGDBL_GT();
                bCompareG = true;
                break;
            case -2424833:
                cnd = new CND_COMPAREGDBL_GE();
                bCompareG = true;
                break;
            case -2359297:
                cnd = new CND_COMPAREGDBL_LT();
                bCompareG = true;
                break;
            case -2293761:
                cnd = new CND_COMPAREGDBL_LE();
                bCompareG = true;
                break;
            case -2228225:
                cnd = new CND_COMPAREGDBL_NE();
                bCompareG = true;
                break;
            case -2162689:
                cnd = new CND_COMPAREGDBL_EQ();
                bCompareG = true;
                break;
            case -2097153:
                cnd = new CND_COMPAREGINT_GT();
                bCompareG = true;
                break;
            case -2031617:
                cnd = new CND_COMPAREGINT_GE();
                bCompareG = true;
                break;
            case -1966081:
                cnd = new CND_COMPAREGINT_LT();
                bCompareG = true;
                break;
            case -1900545:
                cnd = new CND_COMPAREGINT_LE();
                bCompareG = true;
                break;
            case -1835009:
                cnd = new CND_COMPAREGINT_NE();
                bCompareG = true;
                break;
            case -1769473:
                cnd = new CND_COMPAREGINT_EQ();
                bCompareG = true;
                break;
            case -1572865:
                cnd = new CND_ORLOGICAL();
                break;
            case -1507329:
                cnd = new CND_OR();
                break;
            case -1441793:
                cnd = new CND_GROUPSTART();
                break;
            case -1245185:
                cnd = new CND_COMPAREGSTRING();
                break;
            case -983041:
                cnd = new CND_ONLOOP();
                break;
            case -655361:
                cnd = new CND_ENDGROUP();
                break;
            case -589825:
                cnd = new CND_GROUP();
                break;
            case -458756:
                cnd = new CND_EVERY2();
                break;
            case -458753:
                cnd = new CND_COMPAREG();
                break;
            case -393222:
                cnd = new CND_MCLICKONOBJECT();
                break;
            case -393220:
                cnd = new CND_TIMEREQUALS();
                break;
            case -393217:
                cnd = new CND_NOTALWAYS();
                break;
            case -327687:
                cnd = new CND_JOYPUSHED();
                break;
            case -327686:
                cnd = new CND_MCLICKINZONE();
                break;
            case -327681:
                cnd = new CND_ONCE();
                break;
            case -262150:
                cnd = new CND_MCLICK();
                break;
            case -131079:
                cnd = new CND_LIVE();
                break;
            case -131073:
                cnd = new CND_COMPARE();
                break;
            case -65543:
                cnd = new CND_SCORE();
                break;
            case -65539:
                cnd = new CND_END();
                break;
            case -65537:
                cnd = new CND_NEVER();
                break;
            case -4:
                cnd = new CND_TIMERSUP();
                break;
            case -3:
                cnd = new CND_START();
                break;
            case -2:
                cnd = new CND_NOSPSAMPLAYING();
                break;
            case -1:
                cnd = new CND_ALWAYS();
                break;
            default:
                switch ((-65536) & c) {
                    case -3211264:
                    case -3145728:
                    case -3080192:
                    case -3014656:
                    case -2949120:
                    case -2883584:
                    case -2686976:
                    case -2621440:
                    case -2555904:
                    case -2490368:
                    case -2424832:
                    case -2359296:
                    case -2293760:
                    case -2031616:
                    case -1966080:
                    case -1703936:
                    case -1441792:
                    case -1376256:
                    case -1310720:
                    case -1245184:
                    case -1179648:
                    case -786432:
                    case -720896:
                    case -655360:
                    case -393216:
                    case -327680:
                        break;
                    case -2818048:
                        cnd = new CND_EXTCMPVARDBL();
                        break;
                    case -2752512:
                        cnd = new CND_EXTCMPVARINT();
                        break;
                    case -2228224:
                        cnd = new CND_EXTCHOOSE();
                        break;
                    case -2162688:
                        cnd = new CND_EXTNOMOREOBJECT();
                        break;
                    case -2097152:
                        cnd = new CND_EXTNUMOFOBJECT();
                        break;
                    case -1900544:
                        cnd = new CND_EXTSHOWN();
                        break;
                    case -1835008:
                        cnd = new CND_EXTHIDDEN();
                        break;
                    case -1769472:
                        cnd = new CND_EXTCMPVAR();
                        break;
                    case -1638400:
                        cnd = new CND_EXTFLAGSET();
                        break;
                    case -1572864:
                        cnd = new CND_EXTFLAGRESET();
                        break;
                    case -1507328:
                        cnd = new CND_EXTISCOLBACK();
                        break;
                    case -1114112:
                        cnd = new CND_EXTCMPX();
                        break;
                    case -1048576:
                        cnd = new CND_EXTCMPY();
                        break;
                    case -983040:
                        cnd = new CND_EXTCMPSPEED();
                        break;
                    case -917504:
                        cnd = new CND_EXTCOLLISION();
                        break;
                    case -851968:
                        cnd = new CND_EXTCOLBACK();
                        break;
                    case -589824:
                        cnd = new CND_EXTISIN();
                        break;
                    case -524288:
                        cnd = new CND_EXTFACING();
                        break;
                    case -458752:
                        cnd = new CND_EXTSTOPPED();
                        break;
                    case -262144:
                        cnd = new CND_EXTISCOLLIDING();
                        break;
                    case -196608:
                        cnd = new CND_EXTANIMPLAYING();
                        break;
                    case -131072:
                        cnd = new CND_EXTANIMENDOF();
                        break;
                    case SupportMenu.CATEGORY_MASK /* -65536 */:
                        cnd = new CND_EXTCMPFRAME();
                        break;
                    default:
                        cnd = new CCndExtension();
                        break;
                }
                break;
        }
        if (cnd != null) {
            cnd.evtCode = c;
            cnd.evtOi = app.file.readAShort();
            cnd.evtOiList = app.file.readAShort();
            cnd.evtFlags = app.file.readByte();
            cnd.evtFlags2 = app.file.readByte();
            cnd.evtNParams = app.file.readByte();
            cnd.evtDefType = app.file.readByte();
            cnd.evtIdentifier = app.file.readAShort();
            if (cnd.evtNParams > 0) {
                cnd.evtParams = new CParam[cnd.evtNParams];
                for (int n = 0; n < cnd.evtNParams; n++) {
                    cnd.evtParams[n] = CParam.create(app);
                }
            }
            if ((cnd instanceof CND_ONLOOP) && cnd.evtParams[0].code != 11) {
                CParamExpression pExp = (CParamExpression) cnd.evtParams[0];
                if (pExp.tokens.length == 2 && pExp.tokens[0].code == 262143 && pExp.tokens[1].code == 0) {
                    ((CND_ONLOOP) cnd).bDeterminedName = true;
                    ((CND_ONLOOP) cnd).name = ((EXP_STRING) pExp.tokens[0]).string.toLowerCase();
                }
            }
            if (bCompareG) {
                CParam pParam = cnd.evtParams[0];
                int num = ((PARAM_SHORT) pParam).value;
                CParamExpression pExp1 = (CParamExpression) cnd.evtParams[1];
                switch (c) {
                    case -2490369:
                        ((CND_COMPAREGDBL_GT) cnd).varNum = num;
                        ((CND_COMPAREGDBL_GT) cnd).value = pExp1.tokens[0].getDouble();
                        break;
                    case -2424833:
                        ((CND_COMPAREGDBL_GE) cnd).varNum = num;
                        ((CND_COMPAREGDBL_GE) cnd).value = pExp1.tokens[0].getDouble();
                        break;
                    case -2359297:
                        ((CND_COMPAREGDBL_LT) cnd).varNum = num;
                        ((CND_COMPAREGDBL_LT) cnd).value = pExp1.tokens[0].getDouble();
                        break;
                    case -2293761:
                        ((CND_COMPAREGDBL_LE) cnd).varNum = num;
                        ((CND_COMPAREGDBL_LE) cnd).value = pExp1.tokens[0].getDouble();
                        break;
                    case -2228225:
                        ((CND_COMPAREGDBL_NE) cnd).varNum = num;
                        ((CND_COMPAREGDBL_NE) cnd).value = pExp1.tokens[0].getDouble();
                        break;
                    case -2162689:
                        ((CND_COMPAREGDBL_EQ) cnd).varNum = num;
                        ((CND_COMPAREGDBL_EQ) cnd).value = pExp1.tokens[0].getDouble();
                        break;
                    case -2097153:
                        ((CND_COMPAREGINT_GT) cnd).varNum = num;
                        ((CND_COMPAREGINT_GT) cnd).value = pExp1.tokens[0].getInt();
                        break;
                    case -2031617:
                        ((CND_COMPAREGINT_GE) cnd).varNum = num;
                        ((CND_COMPAREGINT_GE) cnd).value = pExp1.tokens[0].getInt();
                        break;
                    case -1966081:
                        ((CND_COMPAREGINT_LT) cnd).varNum = num;
                        ((CND_COMPAREGINT_LT) cnd).value = pExp1.tokens[0].getInt();
                        break;
                    case -1900545:
                        ((CND_COMPAREGINT_LE) cnd).varNum = num;
                        ((CND_COMPAREGINT_LE) cnd).value = pExp1.tokens[0].getInt();
                        break;
                    case -1835009:
                        ((CND_COMPAREGINT_NE) cnd).varNum = num;
                        ((CND_COMPAREGINT_NE) cnd).value = pExp1.tokens[0].getInt();
                        break;
                    case -1769473:
                        ((CND_COMPAREGINT_EQ) cnd).varNum = num;
                        ((CND_COMPAREGINT_EQ) cnd).value = pExp1.tokens[0].getInt();
                        break;
                }
            }
        } else {
            Log.Log("Missing condition: " + Integer.toHexString(c));
        }
        app.file.seek(((long) size) + debut);
        return cnd;
    }

    public boolean negaTRUE() {
        return (this.evtFlags2 & 1) == 0;
    }

    public boolean negaFALSE() {
        return (this.evtFlags2 & 1) != 0;
    }

    public boolean compute_GlobalNoRepeat(CRun rhPtr) {
        CEventGroup evgPtr = rhPtr.rhEvtProg.rhEventGroup;
        int inhibit = evgPtr.evgInhibit;
        evgPtr.evgInhibit = rhPtr.rhLoopCount;
        int loopCount = rhPtr.rhLoopCount;
        if (loopCount == inhibit || loopCount - 1 == inhibit) {
            return false;
        }
        return true;
    }

    boolean compute_NoRepeatCol(int identifier, CObject pHo) {
        ArrayList<Integer> pArray = pHo.hoBaseNoRepeat;
        if (pArray == null) {
            pArray = new ArrayList<>();
            pHo.hoBaseNoRepeat = pArray;
        } else {
            int pArray_size = pArray.size();
            for (int n = 0; n < pArray_size; n++) {
                Integer id = pArray.get(n);
                if (id.intValue() == identifier) {
                    return false;
                }
            }
        }
        Integer id2 = Integer.valueOf(identifier);
        pArray.add(id2);
        ArrayList<Integer> pArray2 = pHo.hoPrevNoRepeat;
        if (pArray2 == null) {
            return true;
        }
        int pArray_size2 = pArray2.size();
        for (int n2 = 0; n2 < pArray_size2; n2++) {
            Integer id3 = pArray2.get(n2);
            if (id3.intValue() == identifier) {
                return false;
            }
        }
        return true;
    }

    boolean compute_NoRepeat(CObject pHo) {
        return compute_NoRepeatCol(this.evtIdentifier, pHo);
    }

    public boolean evaChooseValueOld(CRun rhPtr, IChooseValue1 pRoutine) {
        int cpt = 0;
        CParamExpression p = (CParamExpression) this.evtParams[0];
        CObject pHo = rhPtr.rhEvtProg.evt_FirstObjectFromType((short) 2);
        if (p.tokens.length == 2 && p.tokens[0].isNumericalConstant()) {
            int value = p.tokens[0].getInt();
            while (pHo != null) {
                cpt++;
                if (!pRoutine.evaluate(pHo, value)) {
                    cpt--;
                    rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                }
                pHo = rhPtr.rhEvtProg.evt_NextObjectFromType();
            }
        } else {
            while (pHo != null) {
                cpt++;
                int value2 = rhPtr.get_EventExpressionInt(p);
                if (!pRoutine.evaluate(pHo, value2)) {
                    cpt--;
                    rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                }
                pHo = rhPtr.rhEvtProg.evt_NextObjectFromType();
            }
        }
        return cpt != 0;
    }

    public boolean evaChooseValue(CRun rhPtr, IChooseValue1 pRoutine) {
        int cpt = 0;
        CParamExpression p = (CParamExpression) this.evtParams[0];
        CObject pHo = rhPtr.rhEvtProg.evt_FirstObjectFromType((short) -1);
        if (p.tokens.length == 2 && p.tokens[0].isNumericalConstant()) {
            int value = p.tokens[0].getInt();
            while (pHo != null) {
                cpt++;
                if (!pRoutine.evaluate(pHo, value)) {
                    cpt--;
                    rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                }
                pHo = rhPtr.rhEvtProg.evt_NextObjectFromType();
            }
        } else {
            while (pHo != null) {
                cpt++;
                int value2 = rhPtr.get_EventExpressionInt(p);
                if (!pRoutine.evaluate(pHo, value2)) {
                    cpt--;
                    rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                }
                pHo = rhPtr.rhEvtProg.evt_NextObjectFromType();
            }
        }
        return cpt != 0;
    }

    public boolean evaExpObject(CRun rhPtr, IEvaExpObject pRoutine) {
        int value;
        CObject pHo = rhPtr.rhEvtProg.evt_FirstObject(this.evtOiList);
        int cpt = rhPtr.rhEvtProg.evtNSelectedObjects;
        CParamExpression p = (CParamExpression) this.evtParams[0];
        if ((this.evtFlags2 & 32) != 0) {
            if (p.tokens.length == 2 && p.tokens[0].isNumericalConstant()) {
                value = p.tokens[0].getInt();
            } else {
                value = rhPtr.get_EventExpressionInt(p);
            }
            while (pHo != null) {
                if (!pRoutine.evaExpRoutine(pHo, value, p.comparaison)) {
                    cpt--;
                    rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                }
                pHo = rhPtr.rhEvtProg.evt_NextObject();
            }
        } else {
            while (pHo != null) {
                int value2 = rhPtr.get_EventExpressionInt(p);
                if (!pRoutine.evaExpRoutine(pHo, value2, p.comparaison)) {
                    cpt--;
                    rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                }
                pHo = rhPtr.rhEvtProg.evt_NextObject();
            }
        }
        return cpt != 0;
    }

    public boolean evaExpObjectDouble(CRun rhPtr, IEvaExpObjectDouble pRoutine) {
        double value;
        CObject pHo = rhPtr.rhEvtProg.evt_FirstObject(this.evtOiList);
        int cpt = rhPtr.rhEvtProg.evtNSelectedObjects;
        CParamExpression p = (CParamExpression) this.evtParams[0];
        if ((this.evtFlags2 & 32) != 0) {
            if (p.tokens.length == 2 && p.tokens[0].isNumericalConstant()) {
                value = p.tokens[0].getDouble();
            } else {
                value = rhPtr.get_EventExpressionDouble(p);
            }
            while (pHo != null) {
                if (!pRoutine.evaExpRoutineDouble(pHo, value, p.comparaison)) {
                    cpt--;
                    rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                }
                pHo = rhPtr.rhEvtProg.evt_NextObject();
            }
        } else {
            while (pHo != null) {
                double value2 = rhPtr.get_EventExpressionDouble(p);
                if (!pRoutine.evaExpRoutineDouble(pHo, value2, p.comparaison)) {
                    cpt--;
                    rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                }
                pHo = rhPtr.rhEvtProg.evt_NextObject();
            }
        }
        return cpt != 0;
    }

    public boolean evaObject(CRun rhPtr, IEvaObject pRoutine) {
        CObject pHo = rhPtr.rhEvtProg.evt_FirstObject(this.evtOiList);
        int cpt = rhPtr.rhEvtProg.evtNSelectedObjects;
        while (pHo != null) {
            if (!pRoutine.evaObjectRoutine(pHo)) {
                cpt--;
                rhPtr.rhEvtProg.evt_DeleteCurrentObject();
            }
            pHo = rhPtr.rhEvtProg.evt_NextObject();
        }
        if (cpt != 0) {
            return true;
        }
        return false;
    }

    public boolean compareCondition(CRun rhPtr, int param, int v) {
        CValue value2 = rhPtr.get_EventExpressionAny_WithoutNewValue((CParamExpression) this.evtParams[param]);
        short comp = ((CParamExpression) this.evtParams[param]).comparaison;
        return CRun.compareIntTo(v, value2, comp);
    }

    public boolean checkMark(CRun rhPtr, int mark) {
        if (mark == 0) {
            return false;
        }
        return mark == rhPtr.rhLoopCount || mark == rhPtr.rhLoopCount - 1;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0113  */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean isColliding(CRun cRun) {
        byte b;
        short[] sArr;
        int i;
        int i2;
        boolean z;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        int i3;
        boolean z4 = false;
        if (cRun.rhEvtProg.rh4ConditionsFalse) {
            cRun.rhEvtProg.evt_FirstObject(this.evtOiList);
            cRun.rhEvtProg.evt_FirstObject(((PARAM_OBJECT) this.evtParams[0]).oiList);
            return false;
        }
        boolean z5 = true;
        if ((this.evtFlags2 & 1) == 0) {
            b = false;
        } else {
            b = true;
        }
        CObject cObjectEvt_FirstObject = cRun.rhEvtProg.evt_FirstObject(this.evtOiList);
        if (cObjectEvt_FirstObject == null) {
            return negaFALSE();
        }
        int i4 = cRun.rhEvtProg.evtNSelectedObjects;
        short s = ((PARAM_OBJECT) this.evtParams[0]).oi;
        if (s < 0) {
            sArr = cRun.rhEvtProg.qualToOiList[((PARAM_OBJECT) this.evtParams[0]).oiList & 32767].qoiList;
        } else {
            short[] sArr2 = oiOneObjectList;
            sArr2[0] = s;
            sArr2[1] = ((PARAM_OBJECT) this.evtParams[0]).oiList;
            sArr = sArr2;
        }
        ArrayList arrayList2 = new ArrayList();
        int i5 = i4;
        boolean z6 = false;
        while (true) {
            int i6 = cObjectEvt_FirstObject.hoX;
            int i7 = cObjectEvt_FirstObject.hoY;
            if (this.evtNParams < 3) {
                i = i6;
                i2 = i7;
            } else {
                i = cRun.get_EventExpressionInt((CParamExpression) this.evtParams[z5 ? 1 : 0]);
                i2 = cRun.get_EventExpressionInt((CParamExpression) this.evtParams[2]);
            }
            z = z4;
            arrayList = arrayList2;
            ArrayList<CObject> arrayListObjectAllCol_IXY = cRun.objectAllCol_IXY(cObjectEvt_FirstObject, cObjectEvt_FirstObject.roc.rcImage, cObjectEvt_FirstObject.roc.rcAngle, cObjectEvt_FirstObject.roc.rcScaleX, cObjectEvt_FirstObject.roc.rcScaleY, i, i2, sArr);
            if (arrayListObjectAllCol_IXY == null) {
                if (b != false) {
                    i3 = i5;
                    z3 = z6;
                    z2 = z5 ? 1 : 0;
                } else {
                    cRun.rhEvtProg.evt_DeleteCurrentObject();
                    i3 = i5 - 1;
                    z3 = z6;
                    z2 = z5 ? 1 : 0;
                }
            } else {
                boolean z7 = false;
                int i8 = 0;
                while (i8 < arrayListObjectAllCol_IXY.size()) {
                    CObject cObject = arrayListObjectAllCol_IXY.get(i8);
                    boolean z8 = z5;
                    if ((cObject.hoFlags & 1) == 0) {
                        arrayList.add(cObject);
                        z7 = true;
                    }
                    i8++;
                    z5 = z8 ? 1 : 0;
                }
                z2 = z5;
                arrayListObjectAllCol_IXY.clear();
                if (b != false) {
                    if (z7) {
                        cRun.rhEvtProg.evt_DeleteCurrentObject();
                        z3 = z7;
                        i3 = i5 - 1;
                    } else {
                        z3 = z7;
                        i3 = i5;
                    }
                } else if (!z7) {
                    cRun.rhEvtProg.evt_DeleteCurrentObject();
                    z3 = z7;
                    i3 = i5 - 1;
                } else {
                    z3 = z7;
                    i3 = i5;
                }
            }
            cObjectEvt_FirstObject = cRun.rhEvtProg.evt_NextObject();
            if (cObjectEvt_FirstObject == null) {
                break;
            }
            i5 = i3;
            arrayList2 = arrayList;
            z5 = z2;
            z4 = z ? 1 : 0;
            z6 = z3;
        }
        if (b == false) {
            if (i3 == 0) {
                arrayList.clear();
                return z;
            }
        } else if (i3 < i4) {
            arrayList.clear();
            return z;
        }
        CObject cObjectEvt_FirstObject2 = cRun.rhEvtProg.evt_FirstObject(((PARAM_OBJECT) this.evtParams[z ? 1 : 0]).oiList);
        if (cObjectEvt_FirstObject2 == null) {
            return z;
        }
        int i9 = cRun.rhEvtProg.evtNSelectedObjects;
        int size = arrayList.size();
        if (b == false) {
            do {
                int i10 = 0;
                while (i10 < size && cObjectEvt_FirstObject2 != ((CObject) arrayList.get(i10))) {
                    i10++;
                }
                if (i10 == size) {
                    i9--;
                    cRun.rhEvtProg.evt_DeleteCurrentObject();
                }
                cObjectEvt_FirstObject2 = cRun.rhEvtProg.evt_NextObject();
            } while (cObjectEvt_FirstObject2 != null);
            if (i9 != 0) {
                return z2;
            }
            return z;
        }
        do {
            for (int i11 = 0; i11 < size; i11++) {
                if (cObjectEvt_FirstObject2 == ((CObject) arrayList.get(i11))) {
                    i9--;
                    cRun.rhEvtProg.evt_DeleteCurrentObject();
                    break;
                }
            }
            cObjectEvt_FirstObject2 = cRun.rhEvtProg.evt_NextObject();
        } while (cObjectEvt_FirstObject2 != null);
        if (i9 != 0) {
            return z2;
        }
        return z;
    }
}
