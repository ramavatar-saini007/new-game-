package com.badlogic.gdx.utils;

/* JADX INFO: loaded from: classes5.dex */
public class GdxNativesLoader {
    public static boolean disableNativesLoading = false;
    private static boolean nativesLoaded;

    public static synchronized void load() {
        if (nativesLoaded) {
            return;
        }
        nativesLoaded = true;
        if (disableNativesLoading) {
            System.out.println("Native loading is disabled.");
        } else {
            System.loadLibrary("gdx");
        }
    }
}
