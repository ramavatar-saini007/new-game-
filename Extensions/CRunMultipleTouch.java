package Extensions;

import Actions.CActExtension;
import Conditions.CCndExtension;
import Events.CEventProgram;
import Expressions.CValue;
import Objects.CExtension;
import Objects.CObject;
import Params.PARAM_OBJECT;
import Params.PARAM_ZONE;
import RunLoop.CCreateObjectInfo;
import RunLoop.CObjInfo;
import RunLoop.CRun;
import Runtime.ITouchAware;
import Runtime.MMFRuntime;
import Services.CArrayList;
import Services.CBinaryFile;
import Services.CFuncVal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public class CRunMultipleTouch extends CRunExtension {
    public static final int ACT_CLEARGESTURES = 8;
    public static final int ACT_LOADINI = 6;
    public static final int ACT_RECOGNIZE = 2;
    public static final int ACT_RECOGNIZEG = 7;
    public static final int ACT_SETRECOGNITION = 3;
    public static final int ACT_SETZONE = 4;
    public static final int ACT_SETZONECOORD = 5;
    public static final int CND_LAST = 11;
    public static final int CND_NEWGESTURE = 10;
    public static final int CND_NEWPITCH = 8;
    public static final int CND_NEWTOUCHOBJECT = 6;
    public static final int CND_PITCHACTIVE = 9;
    public static final int CND_TOUCHACTIVEOBJECT = 7;
    public static final int EXP_PITCHANGLE = 13;
    public static final int EXP_PITCHDISTANCE = 12;
    public static final int EXP_PITCHPERCENTAGE = 14;
    public static final int EXP_RECOGNIZEDNAME = 15;
    public static final int EXP_RECOGNIZEDPERCENT = 16;
    public static final int MTFLAG_AUTO = 2;
    public static final int MTFLAG_RECOGNITION = 1;
    public static MultiTouch multiTouch = null;
    short OiUnder;
    int depth;
    private CValue expRet;
    int flags;
    String gestureName;
    int gestureNumber;
    double gesturePercent;
    int height;
    int hoUnder;
    int newPitchCount;
    int pitchDistance;
    PDollarRecognizer recognizer;
    CArrayList<CArrayList<Integer>> touchArray;
    boolean touchRecord;
    float touchXPrevious;
    float touchYPrevious;
    int width;
    int pitch1 = -1;
    int pitch2 = -1;
    int newTouchCount = -1;
    int endTouchCount = -1;
    int movedTouchCount = -1;
    int newGestureCount = -1;

    public static class MultiTouch implements ITouchAware {
        public ArrayList<CRunMultipleTouchItem> touches = new ArrayList<>();
        public int lastTouch = -1;
        public int lastNewTouch = -1;
        public int lastEndTouch = -1;
        public int touchCount = 0;
        public int lastNewTouchId = -1;
        public Set<CRunMultipleTouch> objects = new HashSet();
        private final Object lock = new Object();

        public MultiTouch() {
            MMFRuntime.inst.touchManager.addTouchAware(this);
        }

        public void reset() {
            this.touches.clear();
            this.touchCount = 0;
            this.lastTouch = -1;
            this.lastNewTouch = -1;
            this.lastEndTouch = -1;
            this.lastNewTouchId = -1;
        }

        @Override // Runtime.ITouchAware
        public void newTouch(int id, float x, float y) {
            synchronized (this.lock) {
                boolean found = false;
                CRunMultipleTouchItem touch = null;
                Iterator<CRunMultipleTouchItem> iterator = CRunMultipleTouch.multiTouch.touches.iterator();
                while (iterator.hasNext()) {
                    touch = iterator.next();
                    int i = CRunMultipleTouch.multiTouch.touches.indexOf(touch);
                    if (touch.free) {
                        touch.id = id;
                        touch.free = false;
                        touch.x = x;
                        touch.dragX = x;
                        touch.startX = x;
                        touch.y = y;
                        touch.dragY = y;
                        touch.startY = y;
                        MultiTouch multiTouch = CRunMultipleTouch.multiTouch;
                        CRunMultipleTouch.multiTouch.lastNewTouch = i;
                        multiTouch.lastTouch = i;
                        CRunMultipleTouch.multiTouch.lastNewTouchId = id;
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    MultiTouch multiTouch2 = CRunMultipleTouch.multiTouch;
                    MultiTouch multiTouch3 = CRunMultipleTouch.multiTouch;
                    int size = CRunMultipleTouch.multiTouch.touches.size();
                    multiTouch3.lastNewTouch = size;
                    multiTouch2.lastTouch = size;
                    touch = new CRunMultipleTouchItem(id, x, y);
                    CRunMultipleTouch.multiTouch.touches.add(touch);
                    found = true;
                }
                if (found) {
                    CRunMultipleTouch.multiTouch.touchCount++;
                }
                for (CRunMultipleTouch object : CRunMultipleTouch.multiTouch.objects) {
                    object.newTouchCount = object.ho.getEventCount();
                    if (object.pitch1 < 0) {
                        object.pitch1 = id;
                    } else if (object.pitch2 < 0) {
                        object.pitch2 = id;
                        object.ho.generateEvent(8, 0);
                        object.newPitchCount = object.ho.getEventCount();
                        object.pitchDistance = object.getDistance();
                    } else {
                        object.pitch1 = -1;
                        object.pitch2 = -1;
                    }
                    if ((object.flags & 1) != 0 && touch.x >= object.ho.hoX && touch.x < object.ho.hoX + object.width && touch.y >= object.ho.hoY && touch.y < object.ho.hoY + object.height) {
                        object.touchRecord = true;
                        if (object.touchArray.size() >= object.depth) {
                            object.touchArray.remove(0);
                        }
                        int l = object.touchArray.size();
                        object.touchArray.add(new CArrayList());
                        object.touchArray.get(l).add(Integer.valueOf((int) (touch.x - object.ho.hoX)));
                        object.touchArray.get(l).add(Integer.valueOf((int) (touch.y - object.ho.hoY)));
                        object.touchYPrevious = 2.1474836E9f;
                        object.touchXPrevious = 2.1474836E9f;
                    }
                    object.newTouchCount = object.ho.getEventCount();
                    object.ho.generateEvent(0, 0);
                    object.ho.generateEvent(2, 0);
                    object.callObjectConditions((int) touch.x, (int) touch.y);
                }
            }
        }

        @Override // Runtime.ITouchAware
        public void touchMoved(int id, float x, float y) {
            synchronized (this.lock) {
                for (CRunMultipleTouchItem touch : CRunMultipleTouch.multiTouch.touches) {
                    int i = CRunMultipleTouch.multiTouch.touches.indexOf(touch);
                    CRunMultipleTouch.multiTouch.lastTouch = i;
                    if (touch.id == id) {
                        touch.dragX = x;
                        touch.x = x;
                        touch.dragY = y;
                        touch.y = y;
                        for (CRunMultipleTouch object : CRunMultipleTouch.multiTouch.objects) {
                            if ((object.flags & 1) != 0 && object.touchRecord && (touch.x != object.touchXPrevious || touch.y != object.touchYPrevious)) {
                                object.touchXPrevious = touch.x;
                                object.touchYPrevious = touch.y;
                                object.touchArray.get(object.touchArray.size() - 1).add(Integer.valueOf((int) (touch.x - object.ho.hoX)));
                                object.touchArray.get(object.touchArray.size() - 1).add(Integer.valueOf((int) (touch.y - object.ho.hoY)));
                            }
                            object.movedTouchCount = object.ho.getEventCount();
                            object.ho.generateEvent(4, 0);
                        }
                        break;
                    }
                }
            }
        }

        @Override // Runtime.ITouchAware
        public void endTouch(int id) {
            synchronized (this.lock) {
                for (CRunMultipleTouchItem touch : CRunMultipleTouch.multiTouch.touches) {
                    int i = CRunMultipleTouch.multiTouch.touches.indexOf(touch);
                    if (!touch.free && (touch.id == id || id == -1)) {
                        CRunMultipleTouch.multiTouch.touchCount--;
                        MultiTouch multiTouch = CRunMultipleTouch.multiTouch;
                        CRunMultipleTouch.multiTouch.lastEndTouch = i;
                        multiTouch.lastTouch = i;
                        for (CRunMultipleTouch object : CRunMultipleTouch.multiTouch.objects) {
                            if (id == object.pitch1) {
                                object.pitch1 = -1;
                            } else if (id == object.pitch2) {
                                object.pitch2 = -1;
                            }
                            if ((object.flags & 1) != 0 && object.touchRecord && (touch.x != object.touchXPrevious || touch.y != object.touchYPrevious)) {
                                object.touchArray.get(object.touchArray.size() - 1).add(Integer.valueOf((int) (touch.x - object.ho.hoX)));
                                object.touchArray.get(object.touchArray.size() - 1).add(Integer.valueOf((int) (touch.y - object.ho.hoY)));
                            }
                            object.endTouchCount = object.ho.getEventCount();
                            object.ho.generateEvent(1, 0);
                            object.ho.generateEvent(3, 0);
                        }
                        touch.free = true;
                        if (id != -1) {
                            break;
                        }
                    }
                }
            }
        }
    }

    @Override // Extensions.CRunExtension
    public int getNumberOfConditions() {
        return 11;
    }

    @Override // Extensions.CRunExtension
    public boolean createRunObject(CBinaryFile file, CCreateObjectInfo cob, int version) {
        this.ho.hoOEFlags &= -513;
        if (multiTouch == null) {
            multiTouch = new MultiTouch();
        }
        if (!multiTouch.objects.contains(this)) {
            multiTouch.objects.add(this);
        }
        this.width = file.readShort();
        this.height = file.readShort();
        this.flags = file.readInt();
        this.depth = file.readShort();
        this.ho.setWidth(this.width);
        this.ho.setHeight(this.height);
        String text = file.readString();
        this.pitch1 = -1;
        this.pitch2 = -1;
        this.touchRecord = false;
        this.newGestureCount = -1;
        this.movedTouchCount = -1;
        this.endTouchCount = -1;
        this.newTouchCount = -1;
        multiTouch.lastEndTouch = -1;
        multiTouch.lastNewTouch = -1;
        multiTouch.lastTouch = -1;
        this.newTouchCount = -1;
        this.endTouchCount = -1;
        this.movedTouchCount = -1;
        this.newGestureCount = -1;
        this.expRet = new CValue(0);
        if ((this.flags & 1) != 0) {
            createRecognizer();
            addGestures(getStrings(text));
            this.touchArray = new CArrayList<>();
        }
        return true;
    }

    @Override // Extensions.CRunExtension
    public void destroyRunObject(boolean bFast) {
        multiTouch.reset();
        multiTouch.objects.remove(this);
    }

    @Override // Extensions.CRunExtension
    public void pauseRunObject() {
        if (multiTouch != null) {
            multiTouch.reset();
            this.pitch1 = -1;
            this.pitch2 = -1;
            this.touchRecord = false;
            this.newTouchCount = -1;
            this.endTouchCount = -1;
            this.movedTouchCount = -1;
            this.newGestureCount = -1;
            if (this.touchArray != null) {
                this.touchArray.clear();
            }
        }
    }

    @Override // Extensions.CRunExtension
    public int handleRunObject() {
        return 0;
    }

    private void createRecognizer() {
        if ((this.flags & 1) != 0 && this.recognizer == null) {
            this.recognizer = new PDollarRecognizer();
        }
    }

    private TPoint[] growPointArray(TPoint[] points, int size) {
        TPoint[] points2 = new TPoint[points.length + size];
        for (int n = 0; n < points.length; n++) {
            points2[n] = points[n];
        }
        return points2;
    }

    private void addGestures(String[] strings) {
        int equal;
        int comma;
        String[] strArr = strings;
        int line = 0;
        int start = 0;
        CFuncVal val = new CFuncVal();
        while (true) {
            if (line < strArr.length) {
                start = strArr[line].indexOf("[");
                if (start < 0) {
                    line++;
                } else {
                    start++;
                }
            }
            if (line < strArr.length) {
                int end = strArr[line].indexOf("]", start);
                if (end >= 0) {
                    String name = strArr[line].substring(1, end);
                    TPoint[] points = new TPoint[0];
                    int count = 0;
                    line++;
                    int number = 0;
                    while (line < strArr.length && (equal = strArr[line].indexOf("=")) >= 0) {
                        String str = strArr[line].substring(equal + 1);
                        int bracket = 0;
                        int size = 0;
                        String str2 = "(";
                        for (int pos = str.indexOf("("); pos >= 0; pos = str.indexOf("(", pos + 1)) {
                            size++;
                        }
                        if (size > 0) {
                            TPoint[] points2 = growPointArray(points, size);
                            while (true) {
                                int bracket2 = str.indexOf(str2, bracket);
                                if (bracket2 < 0 || (comma = str.indexOf(",", bracket2)) < 0) {
                                    break;
                                }
                                val.parse(str.substring(bracket2 + 1, comma));
                                int x = val.intValue;
                                int bracket3 = str.indexOf(")", comma);
                                if (bracket3 < 0) {
                                    break;
                                }
                                val.parse(str.substring(comma + 1, bracket3));
                                int y = val.intValue;
                                points2[count] = new TPoint(x, y, number);
                                bracket = bracket3;
                                count++;
                                str = str;
                                size = size;
                                str2 = str2;
                            }
                            points = points2;
                        }
                        number++;
                        line++;
                        strArr = strings;
                    }
                    if (points.length >= 2) {
                        this.recognizer.AddGesture(name, points);
                    }
                    strArr = strings;
                }
            } else {
                return;
            }
        }
    }

    private void recognize(int depth, String name) {
        createRecognizer();
        TPoint[] points = new TPoint[0];
        for (int position = 0; position < depth && position < this.touchArray.size(); position++) {
            CArrayList<Integer> t = this.touchArray.get((this.touchArray.size() - position) - 1);
            int l = points.length;
            points = growPointArray(points, t.size() / 2);
            int count = 0;
            for (int n = 0; n < count / 2; n++) {
                Integer ix = t.get(n * 2);
                Integer iy = t.get((n * 2) + 1);
                points[l + n] = new TPoint(ix.intValue(), iy.intValue(), position);
                count++;
            }
        }
        if (points.length < 2) {
            this.gestureNumber = -1;
            this.gesturePercent = 0.0d;
            this.gestureName = "";
            return;
        }
        this.recognizer.Recognize(points, name);
        this.gestureNumber = this.recognizer.gestureNumber;
        this.gesturePercent = this.recognizer.gesturePercent;
        this.gestureName = this.recognizer.gestureName;
        if (this.gestureNumber >= 0) {
            this.newGestureCount = this.ho.getEventCount();
            this.ho.generateEvent(10, 0);
        }
    }

    public void callObjectConditions(int x, int y) {
        CRun rhPtr = this.ho.hoAdRunHeader;
        CArrayList<CObject> list = new CArrayList<>();
        int count = rhPtr.rhNObjects;
        for (CObject pHoa : rhPtr.rhObjectList) {
            if (pHoa != null) {
                count--;
                if (isObjectUnder(pHoa, x, y)) {
                    list.add(pHoa);
                }
            }
            if (count == 0) {
                break;
            }
        }
        for (CObject pHox : list) {
            this.OiUnder = pHox.hoOi;
            this.hoUnder = (pHox.hoCreationId << 16) | (pHox.hoNumber & 65535);
            this.ho.generateEvent(6, 0);
        }
    }

    private boolean isObjectUnder(CObject pHox, int x, int y) {
        CRun rhPtr = this.ho.hoAdRunHeader;
        int x1 = pHox.hoX - pHox.hoImgXSpot;
        int y1 = pHox.hoY - pHox.hoImgYSpot;
        int x2 = pHox.hoImgWidth + x1;
        int y2 = pHox.hoImgHeight + y1;
        int x3 = x - rhPtr.rhApp.absoluteX;
        int y3 = y - rhPtr.rhApp.absoluteY;
        int mx = rhPtr.rhWindowX + x3;
        int my = y3 + rhPtr.rhWindowY;
        if (mx < x1 || mx >= x2 || my < y1 || my >= y2 || (pHox.hoFlags & 1) != 0) {
            return false;
        }
        return (pHox.hoType == 2 && (pHox.hoCommon.ocFlags2 & 4) == 0 && rhPtr.spriteGen.spriteCol_TestPointOne(pHox.roc.rcSprite, (short) -1, x3, y3, 0) == null) ? false : true;
    }

    private boolean isActiveRoutine(int id, short oiList) {
        if (id < 0 || id >= multiTouch.touches.size()) {
            return false;
        }
        CRunMultipleTouchItem touch = multiTouch.touches.get(id);
        if (touch == null || touch.free) {
            return false;
        }
        CRun rhPtr = this.ho.hoAdRunHeader;
        CEventProgram rhEvtProg = rhPtr.rhEvtProg;
        CObject rh2EventPrev = rhEvtProg.rh2EventPrev;
        CObjInfo rh2EventPrevOiList = rhEvtProg.rh2EventPrevOiList;
        CObject rh2EventPos = rhEvtProg.rh2EventPos;
        int rh2EventPosOiList = rhEvtProg.rh2EventPosOiList;
        int evtNSelectedObjects = rhEvtProg.evtNSelectedObjects;
        boolean result = false;
        CObject pHo = rhPtr.rhEvtProg.evt_FirstObject(oiList);
        if (pHo != null) {
            int count = rhPtr.rhEvtProg.evtNSelectedObjects;
            do {
                if (!isObjectUnder(pHo, (int) touch.x, (int) touch.y)) {
                    count--;
                    rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                }
                pHo = rhPtr.rhEvtProg.evt_NextObject();
            } while (pHo != null);
            result = count != 0;
        }
        rhEvtProg.rh2EventPrev = rh2EventPrev;
        rhEvtProg.rh2EventPrevOiList = rh2EventPrevOiList;
        rhEvtProg.rh2EventPos = rh2EventPos;
        rhEvtProg.rh2EventPosOiList = rh2EventPosOiList;
        rhEvtProg.evtNSelectedObjects = evtNSelectedObjects;
        return result;
    }

    private boolean selectObjectByFixedValue(short oiList, int hoFV) {
        CRun rhPtr = this.ho.hoAdRunHeader;
        CEventProgram rhEvtProg = rhPtr.rhEvtProg;
        CObject rh2EventPrev = rhEvtProg.rh2EventPrev;
        CObjInfo rh2EventPrevOiList = rhEvtProg.rh2EventPrevOiList;
        CObject rh2EventPos = rhEvtProg.rh2EventPos;
        int rh2EventPosOiList = rhEvtProg.rh2EventPosOiList;
        int evtNSelectedObjects = rhEvtProg.evtNSelectedObjects;
        boolean result = false;
        CObject pHo = rhPtr.rhEvtProg.evt_FirstObject(oiList);
        if (pHo != null) {
            int count = rhPtr.rhEvtProg.evtNSelectedObjects;
            do {
                int fv = (pHo.hoCreationId << 16) | (pHo.hoNumber & 65535);
                if (fv != hoFV) {
                    count--;
                    rhPtr.rhEvtProg.evt_DeleteCurrentObject();
                }
                pHo = rhPtr.rhEvtProg.evt_NextObject();
            } while (pHo != null);
            result = count != 0;
        }
        rhEvtProg.rh2EventPrev = rh2EventPrev;
        rhEvtProg.rh2EventPrevOiList = rh2EventPrevOiList;
        rhEvtProg.rh2EventPos = rh2EventPos;
        rhEvtProg.rh2EventPosOiList = rh2EventPosOiList;
        rhEvtProg.evtNSelectedObjects = evtNSelectedObjects;
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDistance() {
        if (this.pitch1 >= 0 && this.pitch2 >= 0 && this.pitch1 < multiTouch.touches.size() && this.pitch2 < multiTouch.touches.size()) {
            CRunMultipleTouchItem touch1 = multiTouch.touches.get(this.pitch1);
            CRunMultipleTouchItem touch2 = multiTouch.touches.get(this.pitch2);
            float deltaX = touch2.x - touch1.x;
            float deltaY = touch2.y - touch1.y;
            return (int) Math.sqrt((deltaX * deltaX) + (deltaY * deltaY));
        }
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // Extensions.CRunExtension
    public boolean condition(int num, CCndExtension cnd) {
        switch (num) {
            case 0:
                return cndNewTouch(cnd);
            case 1:
                return cndEndTouch(cnd);
            case 2:
                return (this.ho.hoFlags & 2) != 0 || this.ho.getEventCount() == this.newTouchCount;
            case 3:
                return (this.ho.hoFlags & 2) != 0 || this.ho.getEventCount() == this.endTouchCount;
            case 4:
                return cndMovedTouch(cnd);
            case 5:
                int id = cnd.getParamExpression(this.rh, 0);
                if (id >= 0 && id < multiTouch.touches.size()) {
                    return !multiTouch.touches.get(id).free;
                }
                return false;
            case 6:
                return cndNewTouchObject(cnd);
            case 7:
                return isActiveRoutine(cnd.getParamExpression(this.rh, 0), cnd.getParamObject(this.rh, 1).oiList);
            case 8:
                return (this.ho.hoFlags & 2) != 0 || this.ho.getEventCount() == this.newPitchCount;
            case 9:
                return this.pitch1 >= 0 && this.pitch2 >= 0;
            case 10:
                return cndNewGesture(cnd);
            default:
                return false;
        }
    }

    private boolean cndNewTouch(CCndExtension cnd) {
        int iTouch = cnd.getParamExpression(this.rh, 0);
        boolean bTest = false;
        if (iTouch < 0 || multiTouch.lastNewTouch == iTouch) {
            bTest = true;
        }
        return bTest && ((this.ho.hoFlags & 2) != 0 || this.ho.getEventCount() == this.newTouchCount);
    }

    private boolean cndEndTouch(CCndExtension cnd) {
        int iTouch = cnd.getParamExpression(this.rh, 0);
        boolean bTest = false;
        if (iTouch < 0 || multiTouch.lastEndTouch == iTouch) {
            bTest = true;
        }
        return bTest && ((this.ho.hoFlags & 2) != 0 || this.ho.getEventCount() == this.endTouchCount);
    }

    private boolean cndMovedTouch(CCndExtension cnd) {
        int iTouch = cnd.getParamExpression(this.rh, 0);
        boolean bTest = false;
        if (iTouch < 0 || multiTouch.lastTouch == iTouch) {
            bTest = true;
        }
        return bTest && ((this.ho.hoFlags & 2) != 0 || this.ho.getEventCount() == this.movedTouchCount);
    }

    private boolean cndNewGesture(CCndExtension cnd) {
        return (this.ho.hoFlags & 2) != 0 || this.ho.getEventCount() == this.newGestureCount;
    }

    private boolean cndNewTouchObject(CCndExtension cnd) {
        PARAM_OBJECT param = cnd.getParamObject(this.rh, 0);
        if ((this.ho.hoFlags & 2) != 0) {
            if (this.OiUnder == param.oi || param.oi < 0) {
                return selectObjectByFixedValue(param.oiList, this.hoUnder);
            }
            return false;
        }
        if (this.ho.getEventCount() == this.newTouchCount) {
            return isActiveRoutine(multiTouch.lastNewTouchId, param.oiList);
        }
        return false;
    }

    @Override // Extensions.CRunExtension
    public void action(int num, CActExtension act) {
        switch (num) {
            case 0:
                int id = act.getParamExpression(this.rh, 0);
                if (id >= 0 && id < multiTouch.touches.size()) {
                    CRunMultipleTouchItem touch = multiTouch.touches.get(id);
                    touch.startX = act.getParamExpression(this.rh, 1) - this.rh.rhWindowX;
                    break;
                }
                break;
            case 1:
                int id2 = act.getParamExpression(this.rh, 0);
                if (id2 >= 0 && id2 < multiTouch.touches.size()) {
                    CRunMultipleTouchItem touch2 = multiTouch.touches.get(id2);
                    touch2.startY = act.getParamExpression(this.rh, 1) - this.rh.rhWindowY;
                    break;
                }
                break;
            case 2:
                actRecognize(act);
                break;
            case 3:
                actSetRecognition(act);
                break;
            case 4:
                actSetZone(act);
                break;
            case 5:
                actSetZoneCoords(act);
                break;
            case 7:
                actRecognizeG(act);
                break;
            case 8:
                actClearGestures();
                break;
        }
    }

    private void actSetZone(CActExtension act) {
        PARAM_ZONE zone = act.getParamZone(this.rh, 0);
        this.ho.hoX = zone.x1;
        this.ho.hoY = zone.y1;
        this.width = zone.x2 - zone.x1;
        this.height = zone.y2 - zone.y1;
    }

    private void actSetZoneCoords(CActExtension act) {
        this.ho.hoX = act.getParamExpression(this.rh, 0);
        this.ho.hoY = act.getParamExpression(this.rh, 1);
        this.width = act.getParamExpression(this.rh, 2);
        this.height = act.getParamExpression(this.rh, 3);
    }

    private String[] getStrings(String text) {
        int begin = 0;
        int count = 0;
        int text_len = text.length();
        while (begin < text_len) {
            int end1 = text.indexOf(10, begin);
            int end2 = text.indexOf(13, begin);
            int end = Math.min(end1, end2);
            count++;
            begin = Math.max(end1, end2) + 1;
            if (end < 0) {
                break;
            }
        }
        String[] strings = new String[count];
        int count2 = 0;
        int begin2 = 0;
        while (begin2 < text_len) {
            int end3 = text.indexOf(10, begin2);
            int end4 = text.indexOf(13, begin2);
            int end5 = Math.min(end3, end4);
            if (end5 < 0) {
                int i = count2 + 1;
                strings[count2] = text.substring(begin2);
                break;
            }
            strings[count2] = text.substring(begin2, end5);
            begin2 = Math.max(end3, end4) + 1;
            count2++;
        }
        return strings;
    }

    private String cleanName(String name) {
        int pos = name.lastIndexOf(92);
        if (pos < 0) {
            pos = name.lastIndexOf(47);
        }
        if (pos >= 0 && pos + 1 < name.length()) {
            return name.substring(pos + 1);
        }
        return name;
    }

    private void actClearGestures() {
        if ((this.flags & 1) == 0) {
            createRecognizer();
            this.recognizer.ClearGestures();
        }
    }

    private void actRecognize(CActExtension act) {
        if ((this.flags & 1) != 0) {
            int depth = act.getParamExpression(this.rh, 0);
            if (depth < 0) {
                depth = 1;
            }
            if (depth > this.depth) {
                depth = this.depth;
            }
            recognize(depth, null);
        }
    }

    private void actRecognizeG(CActExtension act) {
        if ((this.flags & 1) != 0) {
            String name = act.getParamExpString(this.rh, 0);
            int d = act.getParamExpression(this.rh, 1);
            if (d < 0) {
                d = 1;
            }
            if (d > this.depth) {
                d = this.depth;
            }
            recognize(d, name);
        }
    }

    private void actSetRecognition(CActExtension act) {
        int onOff = act.getParamExpression(this.rh, 0);
        this.depth = act.getParamExpression(this.rh, 1);
        if (onOff != 0) {
            this.flags |= 1;
            this.touchArray = new CArrayList<>();
        } else {
            this.flags &= -2;
            this.touchArray = null;
        }
    }

    public CRunMultipleTouchItem getTouchParam(CExtension ho) {
        int id = ho.getExpParam().getInt();
        if (id < 0 || id >= multiTouch.touches.size() || multiTouch.touches.get(id) == null) {
            return null;
        }
        return multiTouch.touches.get(id);
    }

    @Override // Extensions.CRunExtension
    public CValue expression(int num) {
        CRunMultipleTouchItem touch;
        switch (num) {
            case 0:
                this.expRet.forceInt(multiTouch.touchCount);
                return this.expRet;
            case 1:
                this.expRet.forceInt(multiTouch.lastTouch);
                return this.expRet;
            case 2:
                CRunMultipleTouchItem touch2 = getTouchParam(this.ho);
                if (touch2 != null) {
                    this.expRet.forceInt(Math.round((touch2.x + this.rh.rhWindowX) - this.rh.rhApp.absoluteX));
                    return this.expRet;
                }
                break;
            case 3:
                CRunMultipleTouchItem touch3 = getTouchParam(this.ho);
                if (touch3 != null) {
                    this.expRet.forceInt(Math.round((touch3.y + this.rh.rhWindowY) - this.rh.rhApp.absoluteY));
                    return this.expRet;
                }
                break;
            case 4:
                this.expRet.forceInt(multiTouch.lastNewTouch);
                return this.expRet;
            case 5:
                this.expRet.forceInt(multiTouch.lastEndTouch);
                return this.expRet;
            case 6:
                CRunMultipleTouchItem touch4 = getTouchParam(this.ho);
                if (touch4 != null) {
                    this.expRet.forceInt(Math.round((touch4.startX + this.rh.rhWindowX) - this.rh.rhApp.absoluteX));
                    return this.expRet;
                }
                break;
            case 7:
                CRunMultipleTouchItem touch5 = getTouchParam(this.ho);
                if (touch5 != null) {
                    this.expRet.forceInt(Math.round((touch5.startY + this.rh.rhWindowY) - this.rh.rhApp.absoluteY));
                    return this.expRet;
                }
                break;
            case 8:
                CRunMultipleTouchItem touch6 = getTouchParam(this.ho);
                if (touch6 != null) {
                    this.expRet.forceInt(Math.round(touch6.dragX - touch6.startX));
                    return this.expRet;
                }
                break;
            case 9:
                CRunMultipleTouchItem touch7 = getTouchParam(this.ho);
                if (touch7 != null) {
                    this.expRet.forceInt(Math.round(touch7.dragY - touch7.startY));
                    return this.expRet;
                }
                break;
            case 10:
                CRunMultipleTouchItem touch8 = getTouchParam(this.ho);
                this.expRet.forceDouble(-1.0d);
                if (touch8 != null) {
                    double angle = (((6.283185307179586d - Math.atan2(touch8.dragY - touch8.startY, touch8.dragX - touch8.startX)) % 6.283185307179586d) * 180.0d) / 3.141592653589793d;
                    this.expRet.forceDouble(angle);
                    return this.expRet;
                }
                return this.expRet;
            case 11:
                int id = this.ho.getExpParam().getInt();
                if (id >= 0 && id < multiTouch.touches.size() && (touch = multiTouch.touches.get(id)) != null) {
                    float deltaX = touch.dragX - touch.startX;
                    float deltaY = touch.dragY - touch.startY;
                    this.expRet.forceInt((int) Math.round(Math.sqrt((deltaX * deltaX) + (deltaY * deltaY))));
                    return this.expRet;
                }
                break;
            case 12:
                this.expRet.forceInt(getDistance());
                return this.expRet;
            case 13:
                this.expRet.forceInt(expPitchAngle());
                return this.expRet;
            case 14:
                this.expRet.forceInt(expPitchPercentage());
                return this.expRet;
            case 15:
                this.expRet.forceString(this.gestureName);
                return this.expRet;
            case 16:
                this.expRet.forceInt((int) (this.gesturePercent * 100.0d));
                return this.expRet;
        }
        this.expRet.forceInt(-1);
        return this.expRet;
    }

    private int expPitchPercentage() {
        double distance = getDistance();
        if (distance < 0.0d || this.pitchDistance <= 0) {
            return -1;
        }
        int percent = (int) ((distance / ((double) this.pitchDistance)) * 100.0d);
        return percent;
    }

    private int expPitchAngle() {
        if (this.pitch1 < 0 || this.pitch2 < 0) {
            return -1;
        }
        CRunMultipleTouchItem touch1 = multiTouch.touches.get(this.pitch1);
        CRunMultipleTouchItem touch2 = multiTouch.touches.get(this.pitch2);
        float deltaX = touch2.x - touch1.x;
        float deltaY = touch2.y - touch1.y;
        int angle = (int) ((((6.283185307179586d - Math.atan2(deltaY, deltaX)) % 6.283185307179586d) * 180.0d) / 3.141592653589793d);
        return angle;
    }
}
