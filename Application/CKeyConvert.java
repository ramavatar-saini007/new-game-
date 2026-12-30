package Application;

import android.view.KeyEvent;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.location.LocationRequestCompat;

/* JADX INFO: loaded from: classes4.dex */
public class CKeyConvert {
    public static final int VK_LBUTTON = KeyEvent.getMaxKeyCode() + 1;
    public static final int VK_MBUTTON = KeyEvent.getMaxKeyCode() + 2;
    public static final int VK_RBUTTON = KeyEvent.getMaxKeyCode() + 3;
    public static final int MAX_VK = KeyEvent.getMaxKeyCode() + 5;
    public static final int[] keys = {1, VK_LBUTTON, 2, VK_RBUTTON, 4, VK_MBUTTON, 13, 66, 16, 59, 17, 113, 18, 57, 32, 62, 37, 21, 38, 19, 39, 22, 40, 20, 8, 4, 36, 3, 46, 67, 48, 7, 49, 8, 50, 9, 51, 10, 52, 11, 53, 12, 54, 13, 55, 14, 56, 15, 57, 16, 65, 29, 66, 30, 67, 31, 68, 32, 69, 33, 70, 34, 71, 35, 72, 36, 73, 37, 74, 38, 75, 39, 76, 40, 77, 41, 78, 42, 79, 43, 80, 44, 81, 45, 82, 46, 83, 47, 84, 48, 85, 49, 86, 50, 87, 51, 88, 52, 89, 53, 90, 54, 96, 7, 97, 8, 98, 9, 99, 10, 100, 11, TypedValues.TYPE_TARGET, 12, LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, 13, 103, 14, LocationRequestCompat.QUALITY_LOW_POWER, 15, 105, 16, -1};

    public static int getJavaKey(int pcKey) {
        for (int n = 0; keys[n] != -1; n += 2) {
            if (keys[n] == pcKey) {
                return keys[n + 1];
            }
        }
        return 0;
    }
}
