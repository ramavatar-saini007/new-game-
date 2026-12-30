package Actions;

import Application.CRunApp;
import Events.CEvent;
import Params.CParam;
import Params.CParamExpression;
import Params.PARAM_SHORT;
import RunLoop.CRun;
import Runtime.Log;
import androidx.profileinstaller.ProfileVerifier;
import kotlinx.coroutines.scheduling.CoroutineScheduler;

/* JADX INFO: loaded from: classes10.dex */
public abstract class CAct extends CEvent {
    public static final byte ACTFLAGS_REPEAT = 1;
    public static final int NACT_EXTAPPLYANGULARIMPULSE = 18176;
    public static final int NACT_EXTAPPLYFORCE = 18432;
    public static final int NACT_EXTAPPLYIMPULSE = 17920;
    public static final int NACT_EXTAPPLYTORQUE = 18688;
    public static final int NACT_EXTSETANGULARVELOCITY = 19200;
    public static final int NACT_EXTSETDENSITY = 20480;
    public static final int NACT_EXTSETELASTICITY = 17664;
    public static final int NACT_EXTSETFRICTION = 17408;
    public static final int NACT_EXTSETGRAVITYSCALE = 20736;
    public static final int NACT_EXTSETLINEARVELOCITY = 18944;
    public static final int NACT_EXTSTOPFORCE = 19968;
    public static final int NACT_EXTSTOPTORQUE = 20224;

    public abstract void execute(CRun cRun);

    /* JADX WARN: Code duplicated, block: B:363:0x081a  */
    /* JADX WARN: Multi-variable type inference failed */
    public static CAct create(CRunApp app) {
        char c;
        char c2;
        boolean bExtSubVar;
        boolean bExtSetFlag;
        boolean bExtClrFlag;
        boolean bExtChgFlag;
        CAct newAct;
        CAct newAct2;
        boolean bExtSetVar = false;
        boolean bExtAddVar = false;
        boolean bExtSubVar2 = false;
        boolean bExtSetFlag2 = false;
        boolean bExtClrFlag2 = false;
        boolean bExtChgFlag2 = false;
        boolean bActVarInt = false;
        boolean bActVarDbl = false;
        boolean bExtra = false;
        long debut = app.file.getFilePointer();
        short size = app.file.readAShort();
        CAct act = null;
        int c3 = app.file.readAInt();
        switch (c3) {
            case 65529:
                act = new ACT_SETSCORE();
                break;
            case 65531:
                act = new ACT_CREATE();
                break;
            case 65532:
            case 131067:
            case 131068:
            case 131071:
            case 196601:
            case 196603:
            case 196604:
            case 196606:
            case 262137:
            case 262139:
            case 262141:
            case 262142:
            case 327673:
            case 327677:
            case 327679:
            case 393209:
            case 393213:
            case 393214:
            case 524281:
            case 589817:
            case 655353:
            case 655358:
            case 720889:
            case 720894:
            case 851965:
            case 917501:
            case 917502:
            case 983038:
            case 1114109:
            case 1114110:
            case 1114111:
            case 1179645:
            case 1179647:
            case 1245181:
            case 1245182:
            case 1310718:
            case 1376255:
            case 1441789:
            case 1441790:
            case 1441791:
            case 1507325:
            case 1572862:
            case 1572863:
            case 1638397:
            case 1638399:
            case 1703933:
            case 1769469:
            case 1769470:
            case 1835005:
            case 1835006:
            case 1900542:
            case 1966078:
            case 2031614:
            case CoroutineScheduler.MAX_SUPPORTED_POOL_SIZE /* 2097150 */:
            case 2162686:
            case 2228222:
            case 2424830:
            case 2424831:
            case 2490365:
            case 2555903:
            case 5242882:
            case 5242883:
            case 5242889:
            case 5308418:
            case 5308419:
            case 5308425:
            case 5373954:
            case 5373955:
            case 5373961:
            case 5439490:
            case 5439491:
            case 5439495:
            case 5439497:
            case 5505026:
            case 5505031:
            case 5505033:
            case 5570563:
            case 5570569:
            case 5636099:
            case 5636103:
            case 5636105:
            case 5701635:
            case 5701641:
            case 5767171:
            case 5767177:
            case 5832713:
            case 5898249:
            case 5963785:
            case 6029321:
            case 6094857:
            case 6160393:
                break;
            case 65533:
                act = new ACT_NEXTLEVEL();
                break;
            case 65534:
                act = new ACT_PLAYSAMPLE();
                break;
            case 65535:
                act = new ACT_SKIP();
                break;
            case 131065:
                act = new ACT_SETLIVES();
                break;
            case 131069:
                act = new ACT_PREVLEVEL();
                break;
            case 131070:
                act = new ACT_STOPSAMPLE();
                break;
            case 196605:
                act = new ACT_GOLEVEL();
                break;
            case 262143:
                act = new ACT_SETVARG();
                break;
            case 327678:
                act = new ACT_PLAYLOOPSAMPLE();
                break;
            case 393215:
                act = new ACT_ADDVARG();
                break;
            case 458745:
                act = new ACT_SUBSCORE();
                break;
            case 458749:
                act = new ACT_RESTARTLEVEL();
                break;
            case 458750:
                act = new ACT_STOPSPESAMPLE();
                break;
            case 458751:
                act = new ACT_GRPACTIVATE();
                break;
            case 524285:
                act = new ACT_CDISPLAY();
                break;
            case 524286:
                act = new ACT_PAUSESAMPLE();
                break;
            case 524287:
                act = new ACT_GRPDEACTIVATE();
                break;
            case 589821:
                act = new ACT_CDISPLAYX();
                break;
            case 589822:
                act = new ACT_RESUMESAMPLE();
                break;
            case 655357:
                act = new ACT_CDISPLAYY();
                break;
            case 786430:
                act = new ACT_PLAYCHANNEL();
                break;
            case 851966:
                act = new ACT_PLAYLOOPCHANNEL();
                break;
            case 983039:
                act = new ACT_STARTLOOP();
                break;
            case 1048574:
                act = new ACT_STOPCHANNEL();
                break;
            case 1048575:
                act = new ACT_STOPLOOP();
                break;
            case 1179646:
                act = new ACT_SETCHANNELVOL();
                break;
            case 1310719:
                act = new ACT_SETGLOBALSTRING();
                break;
            case 1376254:
                act = new ACT_SETSAMPLEMAINVOL();
                break;
            case 1507326:
                act = new ACT_SETSAMPLEMAINPAN();
                break;
            case 1572861:
                act = new ACT_SETFRAMEBDKCOLOR();
                break;
            case 1638398:
                act = new ACT_PAUSEALLCHANNELS();
                break;
            case 1703934:
                act = new ACT_RESUMEALLCHANNELS();
                break;
            case 1835007:
                act = new ACT_SETVARGINT();
                bActVarInt = true;
                break;
            case 1900543:
                act = new ACT_SETVARG();
                break;
            case 1966079:
                act = new ACT_SETVARGDBL();
                bActVarDbl = true;
                break;
            case 2031615:
                act = new ACT_SETVARG();
                break;
            case 2097149:
                act = new ACT_SKIP();
                break;
            case 2097151:
                act = new ACT_ADDVARGINT();
                bActVarInt = true;
                break;
            case 2162685:
                act = new ACT_SETFRAMEEFFECT();
                break;
            case 2162687:
                act = new ACT_ADDVARG();
                break;
            case 2228221:
                act = new ACT_SETFRAMEEFFECTPARAM();
                break;
            case 2228223:
                act = new ACT_ADDVARGDBL();
                bActVarDbl = true;
                break;
            case 2293757:
                act = new ACT_SETFRAMEEFFECTPARAMTEXTURE();
                break;
            case 2293759:
                act = new ACT_ADDVARG();
                break;
            case 2359293:
                act = new ACT_SETFRAMEALPHACOEF();
                break;
            case 2359295:
                act = new ACT_SUBVARGINT();
                bActVarInt = true;
                break;
            case 2424829:
                act = new ACT_SETFRAMERGBCOEF();
                break;
            case 2490367:
                act = new ACT_SUBVARGDBL();
                bActVarDbl = true;
                break;
            case 2883583:
                act = new ACT_EXECUTECHILDEVENTS();
                break;
            case 2949119:
                act = new ACT_SKIP();
                break;
            case 5242884:
                act = new ACT_QASK();
                break;
            case 5242887:
                act = new ACT_CSETVALUE();
                break;
            case 5308423:
                act = new ACT_CADDVALUE();
                break;
            case 5373959:
                act = new ACT_CSUBVALUE();
                break;
            case 5505027:
                act = new ACT_STRSET();
                break;
            case 5570562:
                act = new ACT_SPRSETSCALE();
                break;
            case 5570567:
                act = new ACT_CSETCOLOR1();
                break;
            case 5636098:
                act = new ACT_SPRSETSCALEX();
                break;
            case 5701634:
                act = new ACT_SPRSETSCALEY();
                break;
            case 5767170:
                act = new ACT_SPRSETANGLE();
                break;
            default:
                switch ((-65536) & c3) {
                    case 0:
                        bExtra = true;
                        break;
                    case 65536:
                        act = new ACT_EXTSETPOS();
                        break;
                    case 131072:
                        act = new ACT_EXTSETX();
                        break;
                    case ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE /* 196608 */:
                        act = new ACT_EXTSETY();
                        break;
                    case 262144:
                        act = new ACT_EXTSTOP();
                        break;
                    case ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_NO_PROFILE_EMBEDDED /* 327680 */:
                        act = new ACT_EXTSTART();
                        break;
                    case 393216:
                        act = new ACT_EXTSPEED();
                        break;
                    case 458752:
                    case 524288:
                    case 655360:
                    case 786432:
                    case 851968:
                    case 1048576:
                    case 1376256:
                    case 1638400:
                    case 1900544:
                    case 1966080:
                    case 2228224:
                    case 2490368:
                    case 2752512:
                    case 2818048:
                    case 2883584:
                    case 2949120:
                    case 3014656:
                    case 3080192:
                    case 3145728:
                    case 3211264:
                    case 3276800:
                    case 3342336:
                    case 3407872:
                    case 3473408:
                    case 3538944:
                    case 3604480:
                    case 3670016:
                    case 4063232:
                    case 4128768:
                    case 4194304:
                    case 4390912:
                    case 4456448:
                    case 4521984:
                    case 4587520:
                    case 4653056:
                    case 4718592:
                    case 4784128:
                    case 4849664:
                    case 4915200:
                    case 4980736:
                    case 5046272:
                    case 5111808:
                    case 5177344:
                        break;
                    case 589824:
                        act = new ACT_EXTBOUNCE();
                        break;
                    case 720896:
                        act = new ACT_EXTNEXTMOVE();
                        break;
                    case 917504:
                        act = new ACT_EXTLOOKAT();
                        break;
                    case 983040:
                        act = new ACT_EXTSTOPANIM();
                        break;
                    case 1114112:
                        act = new ACT_EXTFORCEANIM();
                        break;
                    case 1179648:
                        act = new ACT_EXTFORCEDIR();
                        break;
                    case 1245184:
                        act = new ACT_EXTFORCESPEED();
                        break;
                    case 1310720:
                        act = new ACT_EXTRESTANIM();
                        break;
                    case 1441792:
                        act = new ACT_EXTRESTSPEED();
                        break;
                    case 1507328:
                        act = new ACT_EXTSETDIR();
                        break;
                    case 1572864:
                        act = new ACT_EXTDESTROY();
                        break;
                    case 1703936:
                        act = new ACT_EXTHIDE();
                        break;
                    case 1769472:
                        act = new ACT_EXTSHOW();
                        break;
                    case 1835008:
                        act = new ACT_EXTDISPLAYDURING();
                        break;
                    case 2031616:
                        act = new ACT_EXTSETVAR();
                        bExtSetVar = true;
                        break;
                    case 2097152:
                        act = new ACT_EXTADDVAR();
                        bExtAddVar = true;
                        break;
                    case 2162688:
                        act = new ACT_EXTSUBVAR();
                        bExtSubVar2 = true;
                        break;
                    case 2293760:
                        act = new ACT_EXTSETFLAG();
                        bExtSetFlag2 = true;
                        break;
                    case 2359296:
                        act = new ACT_EXTCLRFLAG();
                        bExtClrFlag2 = true;
                        break;
                    case 2424832:
                        act = new ACT_EXTCHGFLAG();
                        bExtChgFlag2 = true;
                        break;
                    case 2555904:
                        act = new ACT_EXTSETSEMITRANSPARENCY();
                        break;
                    case 2621440:
                        act = new ACT_EXTFORCEFRAME();
                        break;
                    case 2686976:
                        act = new ACT_EXTRESTFRAME();
                        break;
                    case 3735552:
                        act = new ACT_EXTSPRFRONT();
                        break;
                    case 3801088:
                        act = new ACT_EXTSPRBACK();
                        break;
                    case 3866624:
                        act = new ACT_EXTMOVEBEFORE();
                        break;
                    case 3932160:
                        act = new ACT_EXTMOVEAFTER();
                        break;
                    case 3997696:
                        act = new ACT_EXTMOVETOLAYER();
                        break;
                    case 4259840:
                        act = new ACT_EXTSETALPHACOEF();
                        break;
                    case 4325376:
                        act = new ACT_EXTSETRGBCOEF();
                        break;
                    default:
                        act = new CActExtension();
                        break;
                }
                break;
        }
        if (act != null) {
            act.evtCode = c3;
            act.evtOi = app.file.readAShort();
            act.evtOiList = app.file.readAShort();
            act.evtFlags = app.file.readByte();
            act.evtFlags2 = app.file.readByte();
            act.evtNParams = app.file.readByte();
            act.evtDefType = app.file.readByte();
            short subaction = 0;
            boolean bExtSetVar2 = bExtSetVar;
            if (bExtra) {
                c = 1;
                act.evtNParams = (byte) (act.evtNParams - 1);
                int paramstart = app.file.getFilePointer();
                short paramsize = app.file.readAShort();
                app.file.readAShort();
                subaction = app.file.readAShort();
                app.file.seek(paramstart + paramsize);
            } else {
                c = 1;
            }
            if (act.evtNParams > 0) {
                act.evtParams = new CParam[act.evtNParams];
                for (int n = 0; n < act.evtNParams; n++) {
                    act.evtParams[n] = CParam.create(app);
                }
            }
            if (subaction != 0) {
                CAct newAct3 = null;
                if (0 != 0) {
                    newAct3.evtCode = act.evtCode;
                    newAct3.evtOi = act.evtOi;
                    newAct3.evtOiList = act.evtOiList;
                    newAct3.evtFlags = act.evtFlags;
                    newAct3.evtFlags2 = act.evtFlags2;
                    newAct3.evtNParams = act.evtNParams;
                    newAct3.evtDefType = act.evtDefType;
                    newAct3.evtParams = act.evtParams;
                    act = null;
                }
            }
            if (!(act instanceof ACT_SPRSETANGLE)) {
                c2 = 0;
                bExtSubVar = bExtSubVar2;
            } else {
                ((ACT_SPRSETANGLE) act).bAntiADetermined = false;
                CParamExpression pExp1 = (CParamExpression) act.evtParams[c];
                c2 = 0;
                bExtSubVar = bExtSubVar2;
                if (pExp1.tokens[0].code == 65535 && (pExp1.tokens[c].code <= 0 || pExp1.tokens[c].code >= 1310720)) {
                    ((ACT_SPRSETANGLE) act).bAntiADetermined = c;
                    ((ACT_SPRSETANGLE) act).bAntiA = pExp1.tokens[0].getInt() != 0;
                }
            }
            if (act instanceof ACT_SPRSETSCALE) {
                ((ACT_SPRSETSCALE) act).bResampleDetermined = c2;
                CParamExpression pExp2 = (CParamExpression) act.evtParams[1];
                if (pExp2.tokens[c2].code == 65535 && (pExp2.tokens[1].code <= 0 || pExp2.tokens[1].code >= 1310720)) {
                    ((ACT_SPRSETSCALE) act).bResampleDetermined = true;
                    ((ACT_SPRSETSCALE) act).bResample = pExp2.tokens[0].getInt() != 0;
                }
            }
            if (act instanceof ACT_SPRSETSCALEX) {
                ((ACT_SPRSETSCALEX) act).bResampleDetermined = false;
                CParamExpression pExp3 = (CParamExpression) act.evtParams[1];
                if (pExp3.tokens[0].code == 65535 && (pExp3.tokens[1].code <= 0 || pExp3.tokens[1].code >= 1310720)) {
                    ((ACT_SPRSETSCALEX) act).bResampleDetermined = true;
                    ((ACT_SPRSETSCALEX) act).bResample = pExp3.tokens[0].getInt() != 0;
                }
            }
            if (act instanceof ACT_SPRSETSCALEY) {
                ((ACT_SPRSETSCALEY) act).bResampleDetermined = false;
                CParamExpression pExp4 = (CParamExpression) act.evtParams[1];
                if (pExp4.tokens[0].code == 65535 && (pExp4.tokens[1].code <= 0 || pExp4.tokens[1].code >= 1310720)) {
                    ((ACT_SPRSETSCALEY) act).bResampleDetermined = true;
                    ((ACT_SPRSETSCALEY) act).bResample = pExp4.tokens[0].getInt() != 0;
                }
            }
            if (bActVarInt) {
                int num = ((PARAM_SHORT) act.evtParams[0]).value;
                int value = ((CParamExpression) act.evtParams[1]).tokens[0].getInt();
                switch (c3) {
                    case 1835007:
                        ((ACT_SETVARGINT) act).varNum = num;
                        ((ACT_SETVARGINT) act).value = value;
                        break;
                    case 2097151:
                        ((ACT_ADDVARGINT) act).varNum = num;
                        ((ACT_ADDVARGINT) act).value = value;
                        break;
                    case 2359295:
                        ((ACT_SUBVARGINT) act).varNum = num;
                        ((ACT_SUBVARGINT) act).value = value;
                        break;
                }
            }
            if (!bActVarDbl) {
                bExtSetFlag = bExtSetFlag2;
            } else {
                int num2 = ((PARAM_SHORT) act.evtParams[0]).value;
                bExtSetFlag = bExtSetFlag2;
                double value2 = ((CParamExpression) act.evtParams[1]).tokens[0].getDouble();
                switch (c3) {
                    case 1966079:
                        ((ACT_SETVARGDBL) act).varNum = num2;
                        ((ACT_SETVARGDBL) act).value = value2;
                        break;
                    case 2228223:
                        ((ACT_ADDVARGDBL) act).varNum = num2;
                        ((ACT_ADDVARGDBL) act).value = value2;
                        break;
                    case 2490367:
                        ((ACT_SUBVARGDBL) act).varNum = num2;
                        ((ACT_SUBVARGDBL) act).value = value2;
                        break;
                }
            }
            if (bExtSetVar2 || bExtAddVar || bExtSubVar) {
                CParam pParam = act.evtParams[0];
                if (pParam.code != 53) {
                    int num3 = ((PARAM_SHORT) pParam).value;
                    CParamExpression pExp5 = (CParamExpression) act.evtParams[1];
                    if (num3 >= 0) {
                        newAct = null;
                        if (pExp5.tokens.length != 2) {
                            bExtClrFlag = bExtClrFlag2;
                            bExtChgFlag = bExtChgFlag2;
                        } else if (pExp5.tokens[1].code <= 0 || pExp5.tokens[1].code >= 1310720) {
                            if (pExp5.tokens[0].code == 65535) {
                                if (bExtSetVar2) {
                                    CAct newAct4 = new ACT_EXTSETVARINT();
                                    ((ACT_EXTSETVARINT) newAct4).varNum = num3;
                                    ((ACT_EXTSETVARINT) newAct4).value = pExp5.tokens[0].getInt();
                                    bExtClrFlag = bExtClrFlag2;
                                    bExtChgFlag = bExtChgFlag2;
                                    newAct2 = newAct4;
                                } else if (bExtAddVar != 0) {
                                    CAct newAct5 = new ACT_EXTADDVARINT();
                                    ((ACT_EXTADDVARINT) newAct5).varNum = num3;
                                    ((ACT_EXTADDVARINT) newAct5).value = pExp5.tokens[0].getInt();
                                    bExtClrFlag = bExtClrFlag2;
                                    bExtChgFlag = bExtChgFlag2;
                                    newAct2 = newAct5;
                                } else if (bExtSubVar) {
                                    CAct newAct6 = new ACT_EXTSUBVARINT();
                                    ((ACT_EXTSUBVARINT) newAct6).varNum = num3;
                                    ((ACT_EXTSUBVARINT) newAct6).value = pExp5.tokens[0].getInt();
                                    bExtClrFlag = bExtClrFlag2;
                                    bExtChgFlag = bExtChgFlag2;
                                    newAct2 = newAct6;
                                } else {
                                    bExtClrFlag = bExtClrFlag2;
                                    bExtChgFlag = bExtChgFlag2;
                                }
                            } else if (pExp5.tokens[0].code != 1572863) {
                                bExtClrFlag = bExtClrFlag2;
                                bExtChgFlag = bExtChgFlag2;
                            } else if (bExtSetVar2) {
                                CAct newAct7 = new ACT_EXTSETVARDBL();
                                ((ACT_EXTSETVARDBL) newAct7).varNum = num3;
                                bExtClrFlag = bExtClrFlag2;
                                bExtChgFlag = bExtChgFlag2;
                                ((ACT_EXTSETVARDBL) newAct7).value = pExp5.tokens[0].getDouble();
                                newAct2 = newAct7;
                            } else {
                                bExtClrFlag = bExtClrFlag2;
                                bExtChgFlag = bExtChgFlag2;
                                if (bExtAddVar != 0) {
                                    newAct2 = new ACT_EXTADDVARDBL();
                                    ((ACT_EXTADDVARDBL) newAct2).varNum = num3;
                                    ((ACT_EXTADDVARDBL) newAct2).value = pExp5.tokens[0].getDouble();
                                } else if (bExtSubVar) {
                                    newAct2 = new ACT_EXTSUBVARDBL();
                                    ((ACT_EXTSUBVARDBL) newAct2).varNum = num3;
                                    ((ACT_EXTSUBVARDBL) newAct2).value = pExp5.tokens[0].getDouble();
                                }
                            }
                            if (newAct2 != null) {
                                newAct2.evtCode = act.evtCode;
                                newAct2.evtOi = act.evtOi;
                                newAct2.evtOiList = act.evtOiList;
                                newAct2.evtFlags = act.evtFlags;
                                newAct2.evtFlags2 = act.evtFlags2;
                                newAct2.evtNParams = act.evtNParams;
                                newAct2.evtDefType = act.evtDefType;
                                newAct2.evtParams = act.evtParams;
                                act = newAct2;
                            }
                        } else {
                            bExtClrFlag = bExtClrFlag2;
                            bExtChgFlag = bExtChgFlag2;
                        }
                    } else {
                        newAct = null;
                        bExtClrFlag = bExtClrFlag2;
                        bExtChgFlag = bExtChgFlag2;
                    }
                    newAct2 = newAct;
                    if (newAct2 != null) {
                        newAct2.evtCode = act.evtCode;
                        newAct2.evtOi = act.evtOi;
                        newAct2.evtOiList = act.evtOiList;
                        newAct2.evtFlags = act.evtFlags;
                        newAct2.evtFlags2 = act.evtFlags2;
                        newAct2.evtNParams = act.evtNParams;
                        newAct2.evtDefType = act.evtDefType;
                        newAct2.evtParams = act.evtParams;
                        act = newAct2;
                    }
                } else {
                    bExtClrFlag = bExtClrFlag2;
                    bExtChgFlag = bExtChgFlag2;
                }
            } else {
                bExtClrFlag = bExtClrFlag2;
                bExtChgFlag = bExtChgFlag2;
            }
            if (bExtSetFlag || bExtClrFlag || bExtChgFlag) {
                CAct newAct8 = null;
                CParamExpression pExp = (CParamExpression) act.evtParams[0];
                if (pExp.tokens[0].code == 65535 && (pExp.tokens[1].code <= 0 || pExp.tokens[1].code >= 1310720)) {
                    if (bExtSetFlag) {
                        newAct8 = new ACT_EXTSETFLAGINT();
                        ((ACT_EXTSETFLAGINT) newAct8).mask = 1 << pExp.tokens[0].getInt();
                    } else if (bExtClrFlag) {
                        newAct8 = new ACT_EXTCLRFLAGINT();
                        ((ACT_EXTCLRFLAGINT) newAct8).mask = 1 << pExp.tokens[0].getInt();
                    } else if (bExtChgFlag) {
                        newAct8 = new ACT_EXTCHGFLAGINT();
                        ((ACT_EXTCHGFLAGINT) newAct8).mask = 1 << pExp.tokens[0].getInt();
                    }
                }
                if (newAct8 != null) {
                    newAct8.evtCode = act.evtCode;
                    newAct8.evtOi = act.evtOi;
                    newAct8.evtOiList = act.evtOiList;
                    newAct8.evtFlags = act.evtFlags;
                    newAct8.evtFlags2 = act.evtFlags2;
                    newAct8.evtNParams = act.evtNParams;
                    newAct8.evtDefType = act.evtDefType;
                    newAct8.evtParams = act.evtParams;
                    act = newAct8;
                }
            }
        } else {
            Log.Log("Missing action: " + Integer.toHexString(c3));
        }
        app.file.seek(((long) size) + debut);
        return act;
    }
}
