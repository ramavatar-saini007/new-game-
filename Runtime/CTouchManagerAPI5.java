package Runtime;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes7.dex */
public class CTouchManagerAPI5 extends CTouchManager {
    int nSizeCount = 0;

    @Override // Runtime.CTouchManager
    public boolean process(MotionEvent event) {
        int pointerIndex = event.getActionIndex();
        int pointer = event.getPointerId(pointerIndex);
        int actionCode = event.getActionMasked();
        switch (actionCode) {
            case 0:
            case 5:
                newTouch(pointer, event.getX(pointerIndex), event.getY(pointerIndex));
                return true;
            case 1:
            case 6:
                endTouch(pointer);
                return true;
            case 2:
                int size = event.getPointerCount();
                for (int i = 0; i < size; i++) {
                    touchMoved(event.getPointerId(i), event.getX(i), event.getY(i));
                }
                return true;
            case 3:
                endTouch(-1);
                return true;
            case 4:
            default:
                return false;
        }
    }
}
