package Conditions;

import Expressions.CValue;
import Objects.CExtension;
import Objects.CObject;
import Params.CParam;
import Params.CParamExpression;
import Params.CPosition;
import Params.CPositionInfo;
import Params.PARAM_CMPTIME;
import Params.PARAM_COLOUR;
import Params.PARAM_EVERY;
import Params.PARAM_INT;
import Params.PARAM_KEY;
import Params.PARAM_OBJECT;
import Params.PARAM_SHORT;
import Params.PARAM_STRING;
import Params.PARAM_TIME;
import RunLoop.CRun;

/* JADX INFO: loaded from: classes14.dex */
public class CCndExtension extends CCnd {
    int paramIndex;

    @Override // Conditions.CCnd
    public boolean eva1(CRun rhPtr, CObject pHo) {
        if (pHo == null) {
            return eva2(rhPtr);
        }
        CExtension extPtr = (CExtension) pHo;
        pHo.hoFlags = (short) (pHo.hoFlags | 2);
        int cond = ((-((short) (this.evtCode >>> 16))) - 80) - 1;
        this.paramIndex = 0;
        if (!extPtr.condition(cond, this)) {
            return false;
        }
        rhPtr.rhEvtProg.evt_AddCurrentObject(pHo);
        return true;
    }

    @Override // Conditions.CCnd
    public boolean eva2(CRun rhPtr) {
        CObject pHo = rhPtr.rhEvtProg.evt_FirstObject(this.evtOiList);
        int cpt = rhPtr.rhEvtProg.evtNSelectedObjects;
        int cond = ((-((short) (this.evtCode >>> 16))) - 80) - 1;
        while (pHo != null) {
            CExtension pExt = (CExtension) pHo;
            pHo.hoFlags = (short) (pHo.hoFlags & (-3));
            this.paramIndex = 0;
            if (pExt.condition(cond, this)) {
                if ((this.evtFlags2 & 1) != 0) {
                    cpt--;
                    rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                }
            } else if ((this.evtFlags2 & 1) == 0) {
                cpt--;
                rhPtr.rhEvtProg.evt_DeleteCurrentObject();
            }
            pHo = rhPtr.rhEvtProg.evt_NextObject();
        }
        return cpt != 0;
    }

    public PARAM_OBJECT getParamObject(CRun rhPtr, int _num) {
        int i;
        CParam[] cParamArr = this.evtParams;
        if (_num == -1) {
            i = this.paramIndex;
            this.paramIndex = i + 1;
        } else {
            i = _num;
        }
        return (PARAM_OBJECT) cParamArr[i];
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

    public short getParamAltValue(CRun rhPtr, int _num) {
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

    public short getParamDirection(CRun rhPtr, int _num) {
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

    public PARAM_EVERY getParamEvery(CRun rhPtr, int _num) {
        int i;
        CParam[] cParamArr = this.evtParams;
        if (_num == -1) {
            i = this.paramIndex;
            this.paramIndex = i + 1;
        } else {
            i = _num;
        }
        return (PARAM_EVERY) cParamArr[i];
    }

    public int getParamKey(CRun rhPtr, int _num) {
        int i;
        CParam[] cParamArr = this.evtParams;
        if (_num == -1) {
            i = this.paramIndex;
            this.paramIndex = i + 1;
        } else {
            i = _num;
        }
        return ((PARAM_KEY) cParamArr[i]).key;
    }

    public int getParamSpeed(CRun rhPtr, int _num) {
        int i;
        CParam[] cParamArr = this.evtParams;
        if (_num == -1) {
            i = this.paramIndex;
            this.paramIndex = i + 1;
        } else {
            i = _num;
        }
        return rhPtr.get_EventExpressionInt((CParamExpression) cParamArr[i]);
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

    public int getParamExpression(CRun rhPtr, int _num) {
        int i;
        CParam[] cParamArr = this.evtParams;
        if (_num == -1) {
            i = this.paramIndex;
            this.paramIndex = i + 1;
        } else {
            i = _num;
        }
        return rhPtr.get_EventExpressionInt((CParamExpression) cParamArr[i]);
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
        return rhPtr.get_EventExpressionInt((CParamExpression) this.evtParams[num]);
    }

    public short getParamFrame(CRun rhPtr, int _num) {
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
        int i;
        CParam[] cParamArr = this.evtParams;
        if (_num == -1) {
            i = this.paramIndex;
            this.paramIndex = i + 1;
        } else {
            i = _num;
        }
        return rhPtr.get_EventExpressionString((CParamExpression) cParamArr[i]);
    }

    public double getParamExpDouble(CRun rhPtr, int _num) {
        int i;
        CParam[] cParamArr = this.evtParams;
        if (_num == -1) {
            i = this.paramIndex;
            this.paramIndex = i + 1;
        } else {
            i = _num;
        }
        CValue value = rhPtr.get_EventExpressionAny_WithoutNewValue((CParamExpression) cParamArr[i]);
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

    public boolean compareValues(CRun rhPtr, int _num, CValue value) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        CValue value2 = rhPtr.get_EventExpressionAny_WithoutNewValue((CParamExpression) this.evtParams[num]);
        short comp = ((CParamExpression) this.evtParams[num]).comparaison;
        return CRun.compareTo(value, value2, comp);
    }

    public boolean compareTime(CRun rhPtr, int _num, int t) {
        int num;
        if (_num == -1) {
            num = this.paramIndex;
            this.paramIndex = num + 1;
        } else {
            num = _num;
        }
        PARAM_CMPTIME p = (PARAM_CMPTIME) this.evtParams[num];
        CValue value2 = new CValue(p.timer);
        short comp = p.comparaison;
        CValue value = new CValue(t);
        return CRun.compareTo(value, value2, comp);
    }
}
