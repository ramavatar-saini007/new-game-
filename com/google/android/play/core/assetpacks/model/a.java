package com.google.android.play.core.assetpacks.model;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.play:asset-delivery@@2.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final Map a = new HashMap();
    private static final Map b = new HashMap();

    static {
        a.put(-1, "The requesting app is unavailable (e.g. unpublished, nonexistent version code).");
        a.put(-2, "The requested pack is not available.");
        a.put(-3, "The request is invalid.");
        a.put(-4, "The requested download is not found.");
        a.put(-5, "The Asset Delivery API is not available.");
        a.put(-6, "Network error. Unable to obtain the asset pack details.");
        a.put(-7, "Download not permitted under current device circumstances (e.g. in background).");
        a.put(-10, "Asset pack download failed due to insufficient storage.");
        a.put(-11, "The Play Store app is either not installed or not the official version.");
        a.put(-12, "Tried to show the cellular data confirmation but no asset packs are waiting for Wi-Fi.");
        a.put(-13, "The app is not owned by any user on this device. An app is \"owned\" if it has been acquired from Play.");
        a.put(-14, "Tried to show the confirmation dialog but no asset packs are waiting for user confirmation.");
        a.put(-14, "The installed app version was not installed by Play.");
        a.put(-100, "Unknown error downloading an asset pack.");
        b.put(-1, "APP_UNAVAILABLE");
        b.put(-2, "PACK_UNAVAILABLE");
        b.put(-3, "INVALID_REQUEST");
        b.put(-4, "DOWNLOAD_NOT_FOUND");
        b.put(-5, "API_NOT_AVAILABLE");
        b.put(-6, "NETWORK_ERROR");
        b.put(-7, "ACCESS_DENIED");
        b.put(-10, "INSUFFICIENT_STORAGE");
        b.put(-11, "PLAY_STORE_NOT_FOUND");
        b.put(-12, "NETWORK_UNRESTRICTED");
        b.put(-13, "APP_NOT_OWNED");
        b.put(-14, "CONFIRMATION_NOT_REQUIRED");
        b.put(-15, "UNRECOGNIZED_INSTALLATION");
        b.put(-100, "INTERNAL_ERROR");
    }

    public static String a(int i) {
        Map map = a;
        Integer numValueOf = Integer.valueOf(i);
        if (!map.containsKey(numValueOf)) {
            return "";
        }
        return ((String) a.get(numValueOf)) + " (https://developer.android.com/reference/com/google/android/play/core/assetpacks/model/AssetPackErrorCode.html#" + ((String) b.get(numValueOf)) + ")";
    }
}
