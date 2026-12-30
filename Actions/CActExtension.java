package Actions;

import Events.CEventProgram;
import Expressions.CValue;
import Objects.CExtension;
import Objects.CObject;
import Params.CParam;
import Params.CParamExpression;
import Params.CPosition;
import Params.CPositionInfo;
import Params.PARAM_COLOUR;
import Params.PARAM_CREATE;
import Params.PARAM_EVERY;
import Params.PARAM_EXTENSION;
import Params.PARAM_INT;
import Params.PARAM_KEY;
import Params.PARAM_OBJECT;
import Params.PARAM_SHOOT;
import Params.PARAM_SHORT;
import Params.PARAM_STRING;
import Params.PARAM_TIME;
import Params.PARAM_ZONE;
import RunLoop.CRun;
import Services.CBinaryFile;
import Services.CServices;

/* JADX INFO: loaded from: classes10.dex */
public class CActExtension extends CAct {
    int paramIndex;

    @Override // Actions.CAct
    public void execute(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.get_ActionObjects(this);
        if (pHo == null) {
            return;
        }
        this.paramIndex = 0;
        int act = ((short) (this.evtCode >>> 16)) - 80;
        CExtension pExt = (CExtension) pHo;
        pExt.action(act, this);
    }

    public CValue getParamValue(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return rhPtr.get_EventExpressionAny((CParamExpression) this.evtParams[num]);
    }

    public CObject getParamObject(CRun rhPtr, int _num) {
        int i;
        CEventProgram cEventProgram = rhPtr.rhEvtProg;
        CParam[] cParamArr = this.evtParams;
        if (_num == -1) {
            i = this.paramIndex;
            this.paramIndex = i + 1;
        } else {
            i = _num;
        }
        return cEventProgram.get_ParamActionObjects(((PARAM_OBJECT) cParamArr[i]).oiList, this);
    }

    public int getParamTime(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        if (this.evtParams[num].code == 2) {
            return ((PARAM_TIME) this.evtParams[num]).timer;
        }
        return rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[num]);
    }

    public short getParamBorder(CRun rhPtr, int _num) {
        int i;
        CParam[] cParamArr = this.evtParams;
        if (_num == -1) {
            i = this.paramIndex;
            this.paramIndex = i + 1;
        } else {
            i = _num;
        }
        return ((PARAM_SHORT) cParamArr[i]).value;
    }

    public short getParamShort(CRun rhPtr, int _num) {
        int i;
        CParam[] cParamArr = this.evtParams;
        if (_num == -1) {
            i = this.paramIndex;
            this.paramIndex = i + 1;
        } else {
            i = _num;
        }
        return ((PARAM_SHORT) cParamArr[i]).value;
    }

    public short getParamAltValue(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return ((PARAM_SHORT) this.evtParams[num]).value;
    }

    public short getParamDirection(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return ((PARAM_SHORT) this.evtParams[num]).value;
    }

    public PARAM_CREATE getParamCreate(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return (PARAM_CREATE) this.evtParams[num];
    }

    public int getParamAnimation(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        if (this.evtParams[num].code == 10) {
            return ((PARAM_SHORT) this.evtParams[num]).value;
        }
        return rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[num]);
    }

    public short getParamPlayer(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return ((PARAM_SHORT) this.evtParams[num]).value;
    }

    public PARAM_EVERY getParamEvery(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return (PARAM_EVERY) this.evtParams[num];
    }

    public int getParamKey(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return ((PARAM_KEY) this.evtParams[num]).key;
    }

    public int getParamSpeed(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[num]);
    }

    public CPositionInfo getParamPosition(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        CPosition position = (CPosition) this.evtParams[num];
        CPositionInfo pInfo = new CPositionInfo();
        position.read_Position(rhPtr, 0, pInfo);
        return pInfo;
    }

    public short getParamJoyDirection(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return ((PARAM_SHORT) this.evtParams[num]).value;
    }

    public PARAM_SHOOT getParamShoot(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return (PARAM_SHOOT) this.evtParams[num];
    }

    public PARAM_ZONE getParamZone(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return (PARAM_ZONE) this.evtParams[num];
    }

    public int getParamExpression(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[num]);
    }

    public int getParamColour(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        if (this.evtParams[num].code == 24) {
            return ((PARAM_COLOUR) this.evtParams[num]).color;
        }
        return CServices.swapRGB(rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[num]));
    }

    public short getParamFrame(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return ((PARAM_SHORT) this.evtParams[num]).value;
    }

    public int getParamNewDirection(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        if (this.evtParams[num].code == 29) {
            return ((PARAM_INT) this.evtParams[num]).value;
        }
        return rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[num]);
    }

    public short getParamClick(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return ((PARAM_SHORT) this.evtParams[num]).value;
    }

    public String getParamFilename(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        if (this.evtParams[num].code == 40) {
            return ((PARAM_STRING) this.evtParams[num]).string;
        }
        return rhPtr.get_EventExpressionString((CParamExpression) this.evtParams[num]);
    }

    public String getParamExpString(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        return rhPtr.get_EventExpressionString((CParamExpression) this.evtParams[num]);
    }

    public double getParamExpDouble(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        CValue value = rhPtr.get_EventExpressionAny_WithoutNewValue((CParamExpression) this.evtParams[num]);
        return value.getDouble();
    }

    public float getParamExpFloat(CRun rhPtr, int _num) {
        return (float) getParamExpDouble(rhPtr, _num);
    }

    public String getParamFilename2(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        if (this.evtParams[num].code == 63) {
            return ((PARAM_STRING) this.evtParams[num]).string;
        }
        return rhPtr.get_EventExpressionString((CParamExpression) this.evtParams[num]);
    }

    public CBinaryFile getParamExtension(CRun rhPtr, int _num) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        PARAM_EXTENSION p = (PARAM_EXTENSION) this.evtParams[num];
        if (p.data != null) {
            return new CBinaryFile(p.data, rhPtr.rhApp.bUnicode);
        }
        return null;
    }
}
