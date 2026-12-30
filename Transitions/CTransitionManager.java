package Transitions;

import Application.CRunApp;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes7.dex */
public class CTransitionManager {
    CRunApp app;

    public CTransitionManager(CRunApp a) {
        this.app = a;
    }

    public CTrans createTransition(CTransitionData pData, Bitmap display, Bitmap surfaceStart, Bitmap surfaceEnd) {
        String dllName = "CTransition" + pData.dllName;
        try {
            Class<?> c = Class.forName(dllName);
            CTransitions transitions = (CTransitions) c.newInstance();
            CTrans trans = transitions.getTrans(pData);
            this.app.file.seek(pData.dataOffset);
            try {
                trans.init(pData, this.app.file, display, surfaceStart, surfaceEnd);
                return trans;
            } catch (ClassNotFoundException e) {
                return null;
            } catch (IllegalAccessException e2) {
                return null;
            } catch (InstantiationException e3) {
                return null;
            }
        } catch (ClassNotFoundException e4) {
            return null;
        } catch (IllegalAccessException e5) {
            return null;
        } catch (InstantiationException e6) {
            return null;
        }
    }
}
