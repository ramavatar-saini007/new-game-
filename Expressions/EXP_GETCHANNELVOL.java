package Expressions;

import RunLoop.CRun;

/* JADX INFO: loaded from: classes3.dex */
public class EXP_GETCHANNELVOL extends CExp {
    @Override // Expressions.CExp
    public void evaluate(CRun rhPtr) {
        rhPtr.rh4CurToken++;
        int channel = rhPtr.get_ExpressionInt();
        rhPtr.rh4Results[rhPtr.rh4PosPile].forceInt(Math.round(rhPtr.rhApp.soundPlayer.getVolumeChannel(channel - 1) * 100.0f));
    }
}
