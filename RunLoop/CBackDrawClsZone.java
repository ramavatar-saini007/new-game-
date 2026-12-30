package RunLoop;

import OpenGL.GLRenderer;

/* JADX INFO: loaded from: classes11.dex */
public class CBackDrawClsZone extends CBackDraw {
    public int color;
    public int x1;
    public int x2;
    public int y1;
    public int y2;

    @Override // RunLoop.CBackDraw
    public void execute(CRun rhPtr) {
        GLRenderer.inst.fillZone(this.x1, this.y1, this.x2 - this.x1, this.y2 - this.y1, this.color);
    }
}
