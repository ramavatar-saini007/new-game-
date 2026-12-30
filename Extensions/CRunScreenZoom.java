package Extensions;

import Actions.CActExtension;
import Conditions.CCndExtension;
import Expressions.CValue;
import Frame.CLayer;
import Params.CPositionInfo;
import RunLoop.CCreateObjectInfo;
import Services.CBinaryFile;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public class CRunScreenZoom extends CRunExtension {
    public static final int ACT_LAANGLE = 19;
    public static final int ACT_LADEST = 41;
    public static final int ACT_LAELANGLE = 27;
    public static final int ACT_LAELSCALE = 28;
    public static final int ACT_LAELXSCALE = 29;
    public static final int ACT_LAELYSCALE = 30;
    public static final int ACT_LALIANGLE = 34;
    public static final int ACT_LALISCALE = 35;
    public static final int ACT_LALIXSCALE = 36;
    public static final int ACT_LALIYSCALE = 37;
    public static final int ACT_LAPIVOT = 31;
    public static final int ACT_LASCALE = 20;
    public static final int ACT_LASHAKEX = 46;
    public static final int ACT_LASHAKEY = 47;
    public static final int ACT_LASMANGLE = 23;
    public static final int ACT_LASMSCALE = 24;
    public static final int ACT_LASMXSCALE = 25;
    public static final int ACT_LASMYSCALE = 26;
    public static final int ACT_LAXDEST = 42;
    public static final int ACT_LAXPIVOT = 32;
    public static final int ACT_LAXSCALE = 21;
    public static final int ACT_LAYDEST = 43;
    public static final int ACT_LAYPIVOT = 33;
    public static final int ACT_LAYSCALE = 22;
    public static final int ACT_SCANGLE = 0;
    public static final int ACT_SCDEST = 38;
    public static final int ACT_SCELANGLE = 8;
    public static final int ACT_SCELSCALE = 9;
    public static final int ACT_SCELXSCALE = 10;
    public static final int ACT_SCELYSCALE = 11;
    public static final int ACT_SCLIANGLE = 15;
    public static final int ACT_SCLISCALE = 16;
    public static final int ACT_SCLIXSCALE = 17;
    public static final int ACT_SCLIYSCALE = 18;
    public static final int ACT_SCPIVOT = 12;
    public static final int ACT_SCSCALE = 1;
    public static final int ACT_SCSHAKEX = 44;
    public static final int ACT_SCSHAKEY = 45;
    public static final int ACT_SCSMANGLE = 4;
    public static final int ACT_SCSMSCALE = 5;
    public static final int ACT_SCSMXSCALE = 6;
    public static final int ACT_SCSMYSCALE = 7;
    public static final int ACT_SCXDEST = 39;
    public static final int ACT_SCXPIVOT = 13;
    public static final int ACT_SCXSCALE = 2;
    public static final int ACT_SCYDEST = 40;
    public static final int ACT_SCYPIVOT = 14;
    public static final int ACT_SCYSCALE = 3;
    public static final int CND_LAANGLEOVER = 2;
    public static final int CND_LASCALEOVER = 3;
    public static final int CND_LASHAKEOVER = 5;
    public static final int CND_LAST = 6;
    public static final int CND_SCANGLEOVER = 0;
    public static final int CND_SCSCALEOVER = 1;
    public static final int CND_SCSHAKEOVER = 4;
    public static final int EXP_LAANGLE = 8;
    public static final int EXP_LASCALE = 13;
    public static final int EXP_LAXDEST = 14;
    public static final int EXP_LAXPIVOT = 11;
    public static final int EXP_LAXSCALE = 9;
    public static final int EXP_LAYDEST = 15;
    public static final int EXP_LAYPIVOT = 12;
    public static final int EXP_LAYSCALE = 10;
    public static final int EXP_SCANGLE = 0;
    public static final int EXP_SCSCALE = 5;
    public static final int EXP_SCXDEST = 6;
    public static final int EXP_SCXPIVOT = 3;
    public static final int EXP_SCXSCALE = 1;
    public static final int EXP_SCYDEST = 7;
    public static final int EXP_SCYPIVOT = 4;
    public static final int EXP_SCYSCALE = 2;
    private CRunScreenZoomAnim scAngleAnim = null;
    private CRunScreenZoomAnim scScaleAnim = null;
    private CRunScreenZoomAnim scScaleXAnim = null;
    private CRunScreenZoomAnim scScaleYAnim = null;
    private CRunScreenZoomAnim scShakeXAnim = null;
    private CRunScreenZoomAnim scShakeYAnim = null;
    private final ArrayList<CRunScreenZoomAnim> laAngleAnim = new ArrayList<>();
    private final ArrayList<CRunScreenZoomAnim> laScaleAnim = new ArrayList<>();
    private final ArrayList<CRunScreenZoomAnim> laScaleXAnim = new ArrayList<>();
    private final ArrayList<CRunScreenZoomAnim> laScaleYAnim = new ArrayList<>();
    private final ArrayList<CRunScreenZoomAnim> laShakeXAnim = new ArrayList<>();
    private final ArrayList<CRunScreenZoomAnim> laShakeYAnim = new ArrayList<>();
    private CLayer currentLayer = null;

    @Override // Extensions.CRunExtension
    public int getNumberOfConditions() {
        return 6;
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        file.skipBytes(16);
        this.rh.rhApp.scScaleX = file.readFloat();
        this.rh.rhApp.scScaleY = file.readFloat();
        this.rh.rhApp.scScale = (this.rh.rhApp.scScaleX + this.rh.rhApp.scScaleY) / 2.0f;
        file.skipBytes(8);
        this.rh.rhApp.scAngle = file.readFloat();
        int temp = file.readInt();
        if (temp == 124076833) {
            temp = this.rh.rhApp.gaCxWin / 2;
        }
        this.rh.rhApp.scXSpot = temp;
        int temp2 = file.readInt();
        if (temp2 == 124076833) {
            temp2 = this.rh.rhApp.gaCyWin / 2;
        }
        this.rh.rhApp.scYSpot = temp2;
        int temp3 = file.readInt();
        if (temp3 == 124076833) {
            temp3 = this.rh.rhApp.gaCxWin / 2;
        }
        this.rh.rhApp.scXDest = temp3;
        int temp4 = file.readInt();
        if (temp4 == 124076833) {
            temp4 = this.rh.rhApp.gaCyWin / 2;
        }
        this.rh.rhApp.scYDest = temp4;
        this.rh.rhApp.bZoom = true;
        return false;
    }

    @Override // Extensions.CRunExtension
    public void destroyRunObject(boolean bFast) {
        this.scAngleAnim = null;
        this.scScaleAnim = null;
        this.scScaleXAnim = null;
        this.scScaleYAnim = null;
        this.scShakeXAnim = null;
        this.scShakeYAnim = null;
    }

    @Override // Extensions.CRunExtension
    public int handleRunObject() {
        if (this.scAngleAnim != null) {
            this.rh.rhApp.scAngle = this.scAngleAnim.animate();
            this.rh.rhApp.bZoom = true;
            if (this.scAngleAnim.completed.booleanValue()) {
                this.scAngleAnim = null;
                this.ho.generateEvent(0, 0);
            }
        }
        if (this.scScaleAnim != null) {
            this.rh.rhApp.scScale = this.scScaleAnim.animate();
            this.rh.rhApp.scScaleX = this.rh.rhApp.scScale;
            this.rh.rhApp.scScaleY = this.rh.rhApp.scScale;
            this.rh.rhApp.bZoom = true;
            if (this.scScaleAnim.completed.booleanValue()) {
                this.scScaleAnim = null;
                this.ho.generateEvent(1, 0);
            }
        }
        if (this.scScaleXAnim != null) {
            this.rh.rhApp.scScaleX = this.scScaleXAnim.animate();
            this.rh.rhApp.bZoom = true;
            if (this.scScaleXAnim.completed.booleanValue()) {
                this.scScaleXAnim = null;
                this.ho.generateEvent(1, 0);
            }
        }
        if (this.scScaleYAnim != null) {
            this.rh.rhApp.scScaleY = this.scScaleYAnim.animate();
            this.rh.rhApp.bZoom = true;
            if (this.scScaleYAnim.completed.booleanValue()) {
                this.scScaleYAnim = null;
                this.ho.generateEvent(1, 0);
            }
        }
        if (this.scShakeXAnim != null) {
            this.rh.rhApp.scXDest = (int) this.scShakeXAnim.animate();
            this.rh.rhApp.bZoom = true;
            if (this.scShakeXAnim.completed.booleanValue()) {
                this.scShakeXAnim = null;
                this.ho.generateEvent(4, 0);
            }
        }
        if (this.scShakeYAnim != null) {
            this.rh.rhApp.scYDest = (int) this.scShakeYAnim.animate();
            this.rh.rhApp.bZoom = true;
            if (this.scShakeYAnim.completed.booleanValue()) {
                this.scShakeYAnim = null;
                this.ho.generateEvent(4, 0);
            }
        }
        if (this.rh.rhApp.bZoom) {
            this.rh.rhApp.bZoom = false;
            for (CLayer pLayer : this.rh.rhFrame.layers) {
                if (pLayer != null) {
                    pLayer.calculateTransformation(this.rh.rhApp);
                }
            }
        }
        int n = 0;
        while (n < this.laAngleAnim.size()) {
            CRunScreenZoomAnim anim = this.laAngleAnim.get(n);
            anim.layer.angle = anim.animate();
            anim.layer.calculateTransformation(this.rh.rhApp);
            if (anim.completed.booleanValue()) {
                this.laAngleAnim.remove(n);
                this.currentLayer = anim.layer;
                this.ho.generateEvent(2, 0);
                n--;
            }
            n++;
        }
        int n2 = 0;
        while (n2 < this.laScaleAnim.size()) {
            CRunScreenZoomAnim anim2 = this.laScaleAnim.get(n2);
            anim2.layer.scale = anim2.animate();
            anim2.layer.scaleX = anim2.layer.scale;
            anim2.layer.scaleY = anim2.layer.scale;
            anim2.layer.calculateTransformation(this.rh.rhApp);
            if (anim2.completed.booleanValue()) {
                this.laScaleAnim.remove(n2);
                this.currentLayer = anim2.layer;
                this.ho.generateEvent(3, 0);
                n2--;
            }
            n2++;
        }
        int n3 = 0;
        while (n3 < this.laScaleXAnim.size()) {
            CRunScreenZoomAnim anim3 = this.laScaleXAnim.get(n3);
            anim3.layer.scaleX = anim3.animate();
            anim3.layer.calculateTransformation(this.rh.rhApp);
            if (anim3.completed.booleanValue()) {
                this.laScaleXAnim.remove(n3);
                this.currentLayer = anim3.layer;
                this.ho.generateEvent(3, 0);
                n3--;
            }
            n3++;
        }
        int n4 = 0;
        while (n4 < this.laScaleYAnim.size()) {
            CRunScreenZoomAnim anim4 = this.laScaleYAnim.get(n4);
            anim4.layer.scaleY = anim4.animate();
            anim4.layer.calculateTransformation(this.rh.rhApp);
            if (anim4.completed.booleanValue()) {
                this.laScaleYAnim.remove(n4);
                this.currentLayer = anim4.layer;
                this.ho.generateEvent(3, 0);
                n4--;
            }
            n4++;
        }
        int n5 = 0;
        while (n5 < this.laShakeXAnim.size()) {
            CRunScreenZoomAnim anim5 = this.laShakeXAnim.get(n5);
            anim5.layer.xDest = (int) anim5.animate();
            anim5.layer.calculateTransformation(this.rh.rhApp);
            if (anim5.completed.booleanValue()) {
                this.laShakeXAnim.remove(n5);
                this.currentLayer = anim5.layer;
                this.ho.generateEvent(5, 0);
                n5--;
            }
            n5++;
        }
        int n6 = 0;
        while (n6 < this.laShakeYAnim.size()) {
            CRunScreenZoomAnim anim6 = this.laShakeYAnim.get(n6);
            anim6.layer.yDest = (int) anim6.animate();
            anim6.layer.calculateTransformation(this.rh.rhApp);
            if (anim6.completed.booleanValue()) {
                this.laShakeYAnim.remove(n6);
                this.currentLayer = anim6.layer;
                this.ho.generateEvent(5, 0);
                n6--;
            }
            n6++;
        }
        return 0;
    }

    @Override // Extensions.CRunExtension
    public boolean condition(int num, CCndExtension cnd) {
        switch (num) {
            case 0:
            case 1:
            case 4:
                return true;
            case 2:
            case 3:
            case 5:
                String name = cnd.getParamExpString(this.rh, 0);
                return name.equalsIgnoreCase(this.currentLayer.pName);
            default:
                return false;
        }
    }

    private CLayer getLayer(String pName) {
        for (int nLayer = 0; nLayer < this.ho.hoAdRunHeader.rhFrame.nLayers; nLayer++) {
            CLayer pLayer = this.ho.hoAdRunHeader.rhFrame.layers[nLayer];
            if (pLayer.pName.equalsIgnoreCase(pName)) {
                return pLayer;
            }
        }
        return null;
    }

    @Override // Extensions.CRunExtension
    public void action(int num, CActExtension act) {
        switch (num) {
            case 0:
                this.rh.rhApp.scAngle = act.getParamExpFloat(this.rh, 0);
                this.rh.rhApp.bZoom = true;
                break;
            case 1:
                this.rh.rhApp.scScale = act.getParamExpFloat(this.rh, 0);
                this.rh.rhApp.scScaleX = this.rh.rhApp.scScale;
                this.rh.rhApp.scScaleY = this.rh.rhApp.scScale;
                this.rh.rhApp.bZoom = true;
                break;
            case 2:
                this.rh.rhApp.scScaleX = act.getParamExpFloat(this.rh, 0);
                this.rh.rhApp.bZoom = true;
                break;
            case 3:
                this.rh.rhApp.scScaleY = act.getParamExpFloat(this.rh, 0);
                this.rh.rhApp.bZoom = true;
                break;
            case 4:
                this.scAngleAnim = new CRunScreenZoomAnimSmooth(this.rh.rhApp.scAngle, act.getParamExpFloat(this.rh, 0), act.getParamExpression(this.rh, 1));
                break;
            case 5:
                this.scScaleAnim = new CRunScreenZoomAnimSmooth(this.rh.rhApp.scScale, act.getParamExpFloat(this.rh, 0), act.getParamExpression(this.rh, 1));
                break;
            case 6:
                this.scScaleXAnim = new CRunScreenZoomAnimSmooth(this.rh.rhApp.scScaleX, act.getParamExpFloat(this.rh, 0), act.getParamExpression(this.rh, 1));
                break;
            case 7:
                this.scScaleYAnim = new CRunScreenZoomAnimSmooth(this.rh.rhApp.scScaleY, act.getParamExpFloat(this.rh, 0), act.getParamExpression(this.rh, 1));
                break;
            case 8:
                this.scAngleAnim = new CRunScreenZoomAnimElastic(this.rh.rhApp.scAngle, act.getParamExpFloat(this.rh, 0), act.getParamExpression(this.rh, 1), act.getParamExpression(this.rh, 2));
                break;
            case 9:
                this.scScaleAnim = new CRunScreenZoomAnimElastic(this.rh.rhApp.scScale, act.getParamExpFloat(this.rh, 0), act.getParamExpression(this.rh, 1), act.getParamExpression(this.rh, 2));
                break;
            case 10:
                this.scScaleXAnim = new CRunScreenZoomAnimElastic(this.rh.rhApp.scScaleX, act.getParamExpFloat(this.rh, 0), act.getParamExpression(this.rh, 1), act.getParamExpression(this.rh, 2));
                break;
            case 11:
                this.scScaleXAnim = new CRunScreenZoomAnimElastic(this.rh.rhApp.scScaleY, act.getParamExpFloat(this.rh, 0), act.getParamExpression(this.rh, 1), act.getParamExpression(this.rh, 2));
                break;
            case 12:
                CPositionInfo position = act.getParamPosition(this.rh, 0);
                this.rh.rhApp.scXSpot = position.x;
                this.rh.rhApp.scYSpot = position.y;
                this.rh.rhApp.bZoom = true;
                break;
            case 13:
                this.rh.rhApp.scXSpot = act.getParamExpression(this.rh, 0);
                this.rh.rhApp.bZoom = true;
                break;
            case 14:
                this.rh.rhApp.scYSpot = act.getParamExpression(this.rh, 0);
                this.rh.rhApp.bZoom = true;
                break;
            case 15:
                this.scAngleAnim = new CRunScreenZoomAnimLinear(this.rh.rhApp.scAngle, act.getParamExpFloat(this.rh, 0), act.getParamExpression(this.rh, 1));
                break;
            case 16:
                this.scScaleAnim = new CRunScreenZoomAnimLinear(this.rh.rhApp.scScale, act.getParamExpFloat(this.rh, 0), act.getParamExpression(this.rh, 1));
                break;
            case 17:
                this.scScaleXAnim = new CRunScreenZoomAnimLinear(this.rh.rhApp.scScaleX, act.getParamExpFloat(this.rh, 0), act.getParamExpression(this.rh, 1));
                break;
            case 18:
                this.scScaleYAnim = new CRunScreenZoomAnimLinear(this.rh.rhApp.scScaleY, act.getParamExpFloat(this.rh, 0), act.getParamExpression(this.rh, 1));
                break;
            case 19:
                CLayer layer = getLayer(act.getParamExpString(this.rh, 0));
                if (layer != null) {
                    layer.angle = act.getParamExpFloat(this.rh, 1);
                    layer.calculateTransformation(this.rh.rhApp);
                }
                break;
            case 20:
                CLayer layer2 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer2 != null) {
                    layer2.scale = act.getParamExpFloat(this.rh, 1);
                    layer2.scaleX = layer2.scale;
                    layer2.scaleY = layer2.scale;
                    layer2.calculateTransformation(this.rh.rhApp);
                }
                break;
            case 21:
                CLayer layer3 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer3 != null) {
                    layer3.scaleX = act.getParamExpFloat(this.rh, 1);
                    layer3.calculateTransformation(this.rh.rhApp);
                }
                break;
            case 22:
                CLayer layer4 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer4 != null) {
                    layer4.scaleY = act.getParamExpFloat(this.rh, 1);
                    layer4.calculateTransformation(this.rh.rhApp);
                }
                break;
            case 23:
                CLayer layer5 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer5 != null) {
                    CRunScreenZoomAnim anim = new CRunScreenZoomAnimSmooth(layer5.angle, act.getParamExpFloat(this.rh, 1), act.getParamExpression(this.rh, 2));
                    anim.layer = layer5;
                    this.laAngleAnim.add(anim);
                }
                break;
            case 24:
                CLayer layer6 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer6 != null) {
                    CRunScreenZoomAnim anim2 = new CRunScreenZoomAnimSmooth(layer6.scale, act.getParamExpFloat(this.rh, 1), act.getParamExpression(this.rh, 2));
                    anim2.layer = layer6;
                    this.laScaleAnim.add(anim2);
                }
                break;
            case 25:
                CLayer layer7 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer7 != null) {
                    CRunScreenZoomAnim anim3 = new CRunScreenZoomAnimSmooth(layer7.scaleX, act.getParamExpFloat(this.rh, 1), act.getParamExpression(this.rh, 2));
                    anim3.layer = layer7;
                    this.laScaleXAnim.add(anim3);
                }
                break;
            case 26:
                CLayer layer8 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer8 != null) {
                    CRunScreenZoomAnim anim4 = new CRunScreenZoomAnimSmooth(layer8.scaleY, act.getParamExpFloat(this.rh, 1), act.getParamExpression(this.rh, 2));
                    anim4.layer = layer8;
                    this.laScaleYAnim.add(anim4);
                }
                break;
            case 27:
                CLayer layer9 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer9 != null) {
                    CRunScreenZoomAnim anim5 = new CRunScreenZoomAnimElastic(layer9.angle, act.getParamExpFloat(this.rh, 1), act.getParamExpression(this.rh, 2), act.getParamExpression(this.rh, 3));
                    anim5.layer = layer9;
                    this.laAngleAnim.add(anim5);
                }
                break;
            case 28:
                CLayer layer10 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer10 != null) {
                    CRunScreenZoomAnim anim6 = new CRunScreenZoomAnimElastic(layer10.scale, act.getParamExpFloat(this.rh, 1), act.getParamExpression(this.rh, 2), act.getParamExpression(this.rh, 3));
                    anim6.layer = layer10;
                    this.laScaleAnim.add(anim6);
                }
                break;
            case 29:
                CLayer layer11 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer11 != null) {
                    CRunScreenZoomAnim anim7 = new CRunScreenZoomAnimElastic(layer11.scaleX, act.getParamExpFloat(this.rh, 1), act.getParamExpression(this.rh, 2), act.getParamExpression(this.rh, 3));
                    anim7.layer = layer11;
                    this.laScaleXAnim.add(anim7);
                }
                break;
            case 30:
                CLayer layer12 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer12 != null) {
                    CRunScreenZoomAnim anim8 = new CRunScreenZoomAnimElastic(layer12.scaleY, act.getParamExpFloat(this.rh, 1), act.getParamExpression(this.rh, 2), act.getParamExpression(this.rh, 3));
                    anim8.layer = layer12;
                    this.laScaleYAnim.add(anim8);
                }
                break;
            case 31:
                CLayer layer13 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer13 != null) {
                    CPositionInfo position2 = act.getParamPosition(this.rh, 1);
                    layer13.xSpot = position2.x;
                    layer13.ySpot = position2.y;
                    layer13.calculateTransformation(this.rh.rhApp);
                }
                break;
            case 32:
                CLayer layer14 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer14 != null) {
                    layer14.xSpot = act.getParamExpression(this.rh, 1);
                    layer14.calculateTransformation(this.rh.rhApp);
                }
                break;
            case 33:
                CLayer layer15 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer15 != null) {
                    layer15.ySpot = act.getParamExpression(this.rh, 1);
                    layer15.calculateTransformation(this.rh.rhApp);
                }
                break;
            case 34:
                CLayer layer16 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer16 != null) {
                    CRunScreenZoomAnim anim9 = new CRunScreenZoomAnimLinear(layer16.angle, act.getParamExpFloat(this.rh, 1), act.getParamExpression(this.rh, 2));
                    anim9.layer = layer16;
                    this.laAngleAnim.add(anim9);
                }
                break;
            case 35:
                CLayer layer17 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer17 != null) {
                    CRunScreenZoomAnim anim10 = new CRunScreenZoomAnimLinear(layer17.scale, act.getParamExpFloat(this.rh, 1), act.getParamExpression(this.rh, 2));
                    anim10.layer = layer17;
                    this.laScaleAnim.add(anim10);
                }
                break;
            case 36:
                CLayer layer18 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer18 != null) {
                    CRunScreenZoomAnim anim11 = new CRunScreenZoomAnimLinear(layer18.scaleX, act.getParamExpFloat(this.rh, 1), act.getParamExpression(this.rh, 2));
                    anim11.layer = layer18;
                    this.laScaleXAnim.add(anim11);
                }
                break;
            case 37:
                CLayer layer19 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer19 != null) {
                    CRunScreenZoomAnim anim12 = new CRunScreenZoomAnimLinear(layer19.scaleY, act.getParamExpFloat(this.rh, 1), act.getParamExpression(this.rh, 2));
                    anim12.layer = layer19;
                    this.laScaleYAnim.add(anim12);
                }
                break;
            case 38:
                CPositionInfo position3 = act.getParamPosition(this.rh, 0);
                this.rh.rhApp.scXDest = position3.x;
                this.rh.rhApp.scYDest = position3.y;
                this.rh.rhApp.bZoom = true;
                break;
            case 39:
                this.rh.rhApp.scXDest = act.getParamExpression(this.rh, 0);
                this.rh.rhApp.bZoom = true;
                break;
            case 40:
                this.rh.rhApp.scYDest = act.getParamExpression(this.rh, 0);
                this.rh.rhApp.bZoom = true;
                break;
            case 41:
                CLayer layer20 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer20 != null) {
                    CPositionInfo position4 = act.getParamPosition(this.rh, 1);
                    layer20.xDest = position4.x;
                    layer20.yDest = position4.y;
                    layer20.calculateTransformation(this.rh.rhApp);
                }
                break;
            case 42:
                CLayer layer21 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer21 != null) {
                    layer21.xDest = act.getParamExpression(this.rh, 1);
                    layer21.calculateTransformation(this.rh.rhApp);
                }
                break;
            case 43:
                CLayer layer22 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer22 != null) {
                    layer22.yDest = act.getParamExpression(this.rh, 1);
                    layer22.calculateTransformation(this.rh.rhApp);
                }
                break;
            case 44:
                this.scShakeXAnim = new CRunScreenZoomAnimShake(this.rh.rhApp.scXDest, act.getParamExpFloat(this.rh, 0), act.getParamExpression(this.rh, 1), act.getParamExpression(this.rh, 2));
                break;
            case 45:
                this.scShakeYAnim = new CRunScreenZoomAnimShake(this.rh.rhApp.scYDest, act.getParamExpFloat(this.rh, 0), act.getParamExpression(this.rh, 1), act.getParamExpression(this.rh, 2));
                break;
            case 46:
                CLayer layer23 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer23 != null) {
                    CRunScreenZoomAnim anim13 = new CRunScreenZoomAnimShake(layer23.xDest, act.getParamExpFloat(this.rh, 1), act.getParamExpression(this.rh, 2), act.getParamExpression(this.rh, 3));
                    anim13.layer = layer23;
                    this.laShakeXAnim.add(anim13);
                }
                break;
            case 47:
                CLayer layer24 = getLayer(act.getParamExpString(this.rh, 0));
                if (layer24 != null) {
                    CRunScreenZoomAnim anim14 = new CRunScreenZoomAnimShake(layer24.yDest, act.getParamExpFloat(this.rh, 1), act.getParamExpression(this.rh, 2), act.getParamExpression(this.rh, 3));
                    anim14.layer = layer24;
                    this.laShakeYAnim.add(anim14);
                }
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // Extensions.CRunExtension
    public CValue expression(int num) {
        CValue ret = new CValue(0);
        switch (num) {
            case 0:
                ret.forceDouble((int) this.rh.rhApp.scAngle);
                return ret;
            case 1:
                ret.forceDouble(this.rh.rhApp.scScaleX);
                return ret;
            case 2:
                ret.forceDouble(this.rh.rhApp.scScaleY);
                return ret;
            case 3:
                ret.forceInt(this.rh.rhApp.scXSpot);
                return ret;
            case 4:
                ret.forceInt(this.rh.rhApp.scYSpot);
                return ret;
            case 5:
                ret.forceDouble(this.rh.rhApp.scScale);
                return ret;
            case 6:
                ret.forceInt(this.rh.rhApp.scXDest);
                return ret;
            case 7:
                ret.forceInt(this.rh.rhApp.scYDest);
                return ret;
            case 8:
                CLayer layer = getLayer(this.ho.getExpParam().getString());
                if (layer != null) {
                    ret.forceDouble(layer.angle);
                }
                return ret;
            case 9:
                CLayer layer2 = getLayer(this.ho.getExpParam().getString());
                if (layer2 != null) {
                    ret.forceDouble(layer2.scaleX);
                }
                return ret;
            case 10:
                CLayer layer3 = getLayer(this.ho.getExpParam().getString());
                if (layer3 != null) {
                    ret.forceDouble(layer3.scaleY);
                }
                return ret;
            case 11:
                CLayer layer4 = getLayer(this.ho.getExpParam().getString());
                if (layer4 != null) {
                    ret.forceInt(layer4.xSpot);
                }
                return ret;
            case 12:
                CLayer layer5 = getLayer(this.ho.getExpParam().getString());
                if (layer5 != null) {
                    ret.forceInt(layer5.ySpot);
                }
                return ret;
            case 13:
                CLayer layer6 = getLayer(this.ho.getExpParam().getString());
                if (layer6 != null) {
                    ret.forceDouble(layer6.scale);
                }
                return ret;
            case 14:
                CLayer layer7 = getLayer(this.ho.getExpParam().getString());
                if (layer7 != null) {
                    ret.forceInt(layer7.xDest);
                }
                return ret;
            case 15:
                CLayer layer8 = getLayer(this.ho.getExpParam().getString());
                if (layer8 != null) {
                    ret.forceInt(layer8.yDest);
                }
                return ret;
            default:
                return ret;
        }
    }
}
