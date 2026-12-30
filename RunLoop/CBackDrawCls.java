package RunLoop;

import OpenGL.GLRenderer;

/* JADX INFO: loaded from: classes11.dex */
public class CBackDrawCls extends CBackDraw {
    public int color;

    @Override // RunLoop.CBackDraw
    public void execute(CRun rhPtr) {
        GLRenderer.inst.fillZone(0, 0, rhPtr.rhApp.gaCxWin, rhPtr.rhApp.gaCyWin, this.color);
    }
}
