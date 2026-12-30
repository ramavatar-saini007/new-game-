package Expressions;

import Application.CRunApp;
import RunLoop.CRun;
import Runtime.Log;
import Services.CFile;
import androidx.core.internal.view.SupportMenu;
import androidx.profileinstaller.ProfileVerifier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class CExp {
    public static final int NEXP_EXTGETANGLE = 9984;
    public static final int NEXP_EXTGETANGULARVELOCITY = 11008;
    public static final int NEXP_EXTGETDENSITY = 9472;
    public static final int NEXP_EXTGETFRICTION = 8960;
    public static final int NEXP_EXTGETMASS = 10752;
    public static final int NEXP_EXTGETRESTITUTION = 9216;
    public static final int NEXP_EXTGETVELOCITY = 9728;
    public int code;

    public abstract void evaluate(CRun cRun);

    public static CExp create(CRunApp app, CFile file) {
        long debut = file.getFilePointer();
        CExp exp = null;
        int c = file.readAInt();
        switch (c) {
            case -131073:
                exp = new EXP_VIRGULE();
                break;
            case -65537:
                exp = new EXP_PARENTH2();
                break;
            case -1:
                exp = new EXP_PARENTH1();
                break;
            case 0:
                exp = new EXP_END();
                break;
            case 65529:
                exp = new EXP_PLASCORE();
                break;
            case 65530:
            case 65531:
            case 65532:
            case 65533:
            case 65534:
            case 131065:
            case 131066:
            case 131067:
            case 131068:
            case 131069:
            case 131070:
            case 196601:
            case 196602:
            case 196604:
            case 196607:
            case 262137:
            case 262140:
            case 262142:
            case 327673:
            case 327676:
            case 327678:
            case 393212:
            case 393214:
            case 458749:
            case 458750:
            case 458751:
            case 524285:
            case 524286:
            case 524287:
            case 589822:
            case 589823:
            case 655357:
            case 655358:
            case 655359:
            case 720893:
            case 720894:
            case 786429:
            case 786430:
            case 851965:
            case 851966:
            case 851967:
            case 917501:
            case 917504:
            case 983039:
            case 1048575:
            case 1048576:
            case 1114109:
            case 1114111:
            case 1179645:
            case 1179647:
            case 1179648:
            case 1245183:
            case 1441791:
            case 2031615:
            case 2097151:
            case 2162687:
            case 2228223:
            case 2293759:
            case 2359295:
            case 2424831:
            case 2490367:
            case 2555903:
            case 2621439:
            case 2686975:
            case 2752511:
            case 2818047:
            case 2883583:
            case 2949119:
            case 3014655:
            case 3145727:
            case 3276799:
            case 3407871:
            case 3473407:
            case 3538943:
            case 3604479:
            case 3670015:
            case 3735551:
            case 3801087:
            case 3866623:
            case 3932159:
            case 4128767:
            case 4194303:
            case 4259839:
            case 4456447:
            case 4521983:
            case 4587519:
            case 4653055:
            case 4718591:
            case 5242882:
            case 5242883:
            case 5242889:
            case 5308418:
            case 5308419:
            case 5308423:
            case 5308425:
            case 5373955:
            case 5373961:
            case 5439491:
            case 5439495:
            case 5505027:
            case 5505031:
                break;
            case 65535:
                exp = new EXP_LONG();
                break;
            case 131071:
                exp = new EXP_RANDOM();
                break;
            case 131072:
                exp = new EXP_PLUS();
                break;
            case 196605:
                exp = new EXP_PLAYXLEFT();
                break;
            case 196606:
                exp = new EXP_GETCHANNELVOL();
                break;
            case 262141:
                exp = new EXP_PLAYXRIGHT();
                break;
            case 262143:
                exp = new EXP_STRING();
                break;
            case 262144:
                exp = new EXP_MINUS();
                break;
            case 327677:
                exp = new EXP_PLAYYTOP();
                break;
            case 327679:
                exp = new EXP_STR();
                break;
            case 393213:
                exp = new EXP_PLAYYBOTTOM();
                break;
            case 393215:
                exp = new EXP_VAL();
                break;
            case 393216:
                exp = new EXP_MULT();
                break;
            case 524288:
                exp = new EXP_DIV();
                break;
            case 589821:
                exp = new EXP_GAMLEVELNEW();
                break;
            case 655360:
                exp = new EXP_MOD();
                break;
            case 720895:
                exp = new EXP_SIN();
                break;
            case 786431:
                exp = new EXP_COS();
                break;
            case 786432:
                exp = new EXP_POW();
                break;
            case 917503:
                exp = new EXP_SQR();
                break;
            case 1245181:
                exp = new EXP_FRAMEEFFECTPARAM();
                break;
            case 1310719:
                exp = new EXP_LEFT();
                break;
            case 1376255:
                exp = new EXP_RIGHT();
                break;
            case 1507327:
                exp = new EXP_LEN();
                break;
            case 1572863:
                exp = new EXP_DOUBLE();
                break;
            case 1638399:
                exp = new EXP_VARGLONAMED();
                break;
            case 1900543:
                exp = new EXP_INT();
                break;
            case 1966079:
                exp = new EXP_ABS();
                break;
            case 3080191:
                exp = new EXP_LOOPINDEXOPT();
                ((EXP_LOOPINDEXOPT) exp).pLoop = null;
                break;
            case 3211263:
                exp = new EXP_ROUND();
                break;
            case 3342335:
                exp = new EXP_STRINGGLONAMED();
                break;
            case 3997695:
                exp = new EXP_ZERO();
                break;
            case 4063231:
                exp = new EXP_EMPTY();
                break;
            case 4325375:
                exp = new EXP_RANDOMRANGE();
                break;
            case 5242887:
                exp = new EXP_CVALUE();
                break;
            case 5373954:
                exp = new EXP_GETSCALEY();
                break;
            case 5373959:
                exp = new EXP_CGETMAX();
                break;
            case 5439490:
                exp = new EXP_GETANGLE();
                break;
            default:
                switch (c & SupportMenu.CATEGORY_MASK) {
                    case 65536:
                        exp = new EXP_EXTYSPR();
                        break;
                    case 131072:
                        exp = new EXP_EXTISPR();
                        break;
                    case ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE /* 196608 */:
                    case 262144:
                    case ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_NO_PROFILE_EMBEDDED /* 327680 */:
                    case 458752:
                    case 524288:
                    case 589824:
                    case 655360:
                    case 786432:
                    case 851968:
                    case 983040:
                    case 1114112:
                    case 1179648:
                    case 1310720:
                    case 1376256:
                    case 1441792:
                    case 1507328:
                    case 1572864:
                    case 1638400:
                    case 1703936:
                    case 1769472:
                    case 1835008:
                    case 1900544:
                    case 2097152:
                    case 2162688:
                    case 2228224:
                    case 2293760:
                    case 2359296:
                    case 2424832:
                    case 2490368:
                    case 2555904:
                    case 2752512:
                    case 2818048:
                    case 2883584:
                    case 2949120:
                    case 3014656:
                        break;
                    case 393216:
                        exp = new EXP_EXTDIR();
                        break;
                    case 720896:
                        exp = new EXP_EXTXSPR();
                        break;
                    case 917504:
                        exp = new EXP_EXTNANI();
                        break;
                    case 1048576:
                        exp = new EXP_EXTVAR();
                        break;
                    case 1245184:
                        exp = new EXP_EXTVARSTRING();
                        break;
                    case 1966080:
                        exp = new EXP_EXTVARBYINDEX();
                        break;
                    case 2031616:
                        exp = new EXP_EXTVARSTRINGBYINDEX();
                        break;
                    case 2621440:
                        exp = new EXP_EXTWIDTH();
                        break;
                    case 2686976:
                        exp = new EXP_EXTHEIGHT();
                        break;
                    default:
                        exp = new CExpExtension();
                        break;
                }
                break;
        }
        if (exp != null) {
            exp.code = c;
            if (c != 0) {
                short size = file.readAShort();
                switch (c) {
                    case 65535:
                        ((EXP_LONG) exp).value = file.readAInt();
                        break;
                    case 262143:
                        ((EXP_STRING) exp).string = file.readAString();
                        break;
                    case 1572863:
                        ((EXP_DOUBLE) exp).value = file.readADouble();
                        break;
                    case 1638399:
                        file.skipBytes(4);
                        ((EXP_VARGLONAMED) exp).number = file.readAShort();
                        break;
                    case 3342335:
                        file.skipBytes(4);
                        ((EXP_STRINGGLONAMED) exp).number = file.readAShort();
                        break;
                    default:
                        short type = (short) c;
                        if (type >= 2 || type == -7) {
                            CExpOi expOi = (CExpOi) exp;
                            expOi.oi = file.readAShort();
                            expOi.oiList = file.readAShort();
                            switch ((-65536) & c) {
                                case 1048576:
                                    ((EXP_EXTVAR) exp).number = file.readAShort();
                                    break;
                                case 1245184:
                                    ((EXP_EXTVARSTRING) exp).number = file.readAShort();
                                    break;
                            }
                        }
                        break;
                }
                file.seek(((long) size) + debut);
            }
        } else {
            Log.Log("Missing expression! c=" + Integer.toHexString(c));
        }
        return exp;
    }

    public boolean isNumericalConstant() {
        return false;
    }

    public int getInt() {
        return 0;
    }

    public double getDouble() {
        return 0.0d;
    }
}
