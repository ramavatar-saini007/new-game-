package Runtime;

import android.view.MotionEvent;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class CTouchManager {
    public int lastTouch;
    protected Set<ITouchAware> touchAwareSet = new HashSet();
    protected Set<ITouchAware> pendingAdd = new HashSet();
    protected Set<ITouchAware> pendingRemove = new HashSet();
    protected Set<Integer> activeTouches = new HashSet();

    private void procPending() {
        if (!this.pendingAdd.isEmpty()) {
            this.touchAwareSet.addAll(this.pendingAdd);
            this.pendingAdd.clear();
        }
        if (!this.pendingRemove.isEmpty()) {
            for (ITouchAware it : this.pendingRemove) {
                if (it != null) {
                    this.touchAwareSet.remove(it);
                }
            }
            this.pendingRemove.clear();
        }
    }

    protected void newTouch(int id, float x, float y) {
        if (this.activeTouches.contains(Integer.valueOf(id))) {
            return;
        }
        this.activeTouches.add(Integer.valueOf(id));
        this.lastTouch = id;
        float x2 = x - MMFRuntime.inst.viewportX;
        float y2 = y - MMFRuntime.inst.viewportY;
        float x3 = x2 / MMFRuntime.inst.scaleX;
        float y3 = y2 / MMFRuntime.inst.scaleY;
        procPending();
        for (ITouchAware i : this.touchAwareSet) {
            if (i != null) {
                i.newTouch(id, x3, y3);
            }
        }
    }

    protected void touchMoved(int id, float x, float y) {
        this.lastTouch = id;
        float x2 = x - MMFRuntime.inst.viewportX;
        float y2 = y - MMFRuntime.inst.viewportY;
        float x3 = x2 / MMFRuntime.inst.scaleX;
        float y3 = y2 / MMFRuntime.inst.scaleY;
        procPending();
        for (ITouchAware i : this.touchAwareSet) {
            if (i != null) {
                i.touchMoved(id, x3, y3);
            }
        }
    }

    protected void endTouch(int id) {
        if (this.lastTouch == id) {
            this.lastTouch = -1;
        }
        if (!this.activeTouches.contains(Integer.valueOf(id)) && id != -1) {
            return;
        }
        this.activeTouches.remove(Integer.valueOf(id));
        if (id == -1) {
            this.activeTouches.clear();
        }
        procPending();
        for (ITouchAware i : this.touchAwareSet) {
            if (i != null) {
                i.endTouch(id);
            }
        }
    }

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

    public void addTouchAware(ITouchAware touchAware) {
        Log.Log("Adding touch aware: " + touchAware.getClass().getName());
        this.pendingRemove.remove(touchAware);
        this.pendingAdd.add(touchAware);
    }

    public void removeTouchAware(ITouchAware touchAware) {
        Log.Log("Removing touch aware: " + touchAware.getClass().getName());
        this.pendingAdd.remove(touchAware);
        this.pendingRemove.add(touchAware);
    }
}
