package Application;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class CJoystickEmulated {
    public static boolean autorelease;
    public static byte[] rhPlayer = new byte[4];

    public CJoystickEmulated() {
        release();
    }

    public static void release() {
        Arrays.fill(rhPlayer, (byte) 0);
    }
}
