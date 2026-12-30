package androidx.core.provider;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;
import androidx.activity.OnBackPressedCallback$$ExternalSyntheticAutoCloseableDispatcher0;
import androidx.collection.LruCache;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.graphics.TypefaceCompat;
import androidx.tracing.Trace;
import com.android.vending.expansion.zipfile.APEZProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class FontProvider {
    private static final LruCache<ProviderCacheKey, ProviderInfo> sProviderCache = new LruCache<>(2);
    private static final Comparator<byte[]> sByteArrayComparator = new Comparator() { // from class: androidx.core.provider.FontProvider$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return FontProvider.lambda$static$0((byte[]) obj, (byte[]) obj2);
        }
    };

    private FontProvider() {
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0040 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:3:0x0005, B:4:0x000b, B:6:0x0012, B:8:0x001f, B:10:0x0029, B:12:0x002f, B:19:0x0064, B:13:0x0040, B:15:0x004f, B:18:0x005b, B:20:0x0067), top: B:26:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x005b A[Catch: all -> 0x006f, TRY_ENTER, TryCatch #0 {all -> 0x006f, blocks: (B:3:0x0005, B:4:0x000b, B:6:0x0012, B:8:0x001f, B:10:0x0029, B:12:0x002f, B:19:0x0064, B:13:0x0040, B:15:0x004f, B:18:0x005b, B:20:0x0067), top: B:26:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x004f A[SYNTHETIC] */
    static FontsContractCompat.FontFamilyResult getFontFamilyResult(Context context, List<FontRequest> requests, CancellationSignal cancellationSignal) throws PackageManager.NameNotFoundException {
        ProviderInfo providerInfo;
        String systemFont;
        Typeface typeface;
        Trace.beginSection("FontProvider.getFontFamilyResult");
        try {
            ArrayList<FontsContractCompat.FontInfo[]> queryResults = new ArrayList<>();
            for (int i = 0; i < requests.size(); i++) {
                FontRequest request = requests.get(i);
                if (Build.VERSION.SDK_INT >= 31 && (typeface = TypefaceCompat.getSystemFontFamily((systemFont = request.getSystemFont()))) != null) {
                    Font font = TypefaceCompat.guessPrimaryFont(typeface);
                    if (font != null) {
                        queryResults.add(new FontsContractCompat.FontInfo[]{new FontsContractCompat.FontInfo(systemFont, request.getVariationSettings())});
                    } else {
                        providerInfo = getProvider(context.getPackageManager(), request, context.getResources());
                        if (providerInfo == null) {
                            return FontsContractCompat.FontFamilyResult.create(1, (FontsContractCompat.FontInfo[]) null);
                        }
                        FontsContractCompat.FontInfo[] fonts = query(context, request, providerInfo.authority, cancellationSignal);
                        queryResults.add(fonts);
                    }
                } else {
                    providerInfo = getProvider(context.getPackageManager(), request, context.getResources());
                    if (providerInfo == null) {
                        return FontsContractCompat.FontFamilyResult.create(1, (FontsContractCompat.FontInfo[]) null);
                    }
                    FontsContractCompat.FontInfo[] fonts2 = query(context, request, providerInfo.authority, cancellationSignal);
                    queryResults.add(fonts2);
                }
            }
            return FontsContractCompat.FontFamilyResult.create(0, queryResults);
        } finally {
            Trace.endSection();
        }
    }

    private static class ProviderCacheKey {
        String mAuthority;
        List<List<byte[]>> mCertificates;
        String mPackageName;

        ProviderCacheKey(String authority, String packageName, List<List<byte[]>> certificates) {
            this.mAuthority = authority;
            this.mPackageName = packageName;
            this.mCertificates = certificates;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ProviderCacheKey)) {
                return false;
            }
            ProviderCacheKey that = (ProviderCacheKey) o;
            return Objects.equals(this.mAuthority, that.mAuthority) && Objects.equals(this.mPackageName, that.mPackageName) && Objects.equals(this.mCertificates, that.mCertificates);
        }

        public int hashCode() {
            return Objects.hash(this.mAuthority, this.mPackageName, this.mCertificates);
        }
    }

    static void clearProviderCache() {
        sProviderCache.evictAll();
    }

    static ProviderInfo getProvider(PackageManager packageManager, FontRequest request, Resources resources) throws PackageManager.NameNotFoundException {
        Trace.beginSection("FontProvider.getProvider");
        try {
            List<List<byte[]>> requestCertificatesList = getCertificates(request, resources);
            ProviderCacheKey cacheKey = new ProviderCacheKey(request.getProviderAuthority(), request.getProviderPackage(), requestCertificatesList);
            ProviderInfo cachedPackageInfo = sProviderCache.get(cacheKey);
            if (cachedPackageInfo != null) {
                Trace.endSection();
                return cachedPackageInfo;
            }
            String providerAuthority = request.getProviderAuthority();
            ProviderInfo info = packageManager.resolveContentProvider(providerAuthority, 0);
            if (info == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + providerAuthority);
            }
            if (!info.packageName.equals(request.getProviderPackage())) {
                throw new PackageManager.NameNotFoundException("Found content provider " + providerAuthority + ", but package was not " + request.getProviderPackage());
            }
            PackageInfo packageInfo = packageManager.getPackageInfo(info.packageName, 64);
            List<byte[]> signatures = convertToByteArrayList(packageInfo.signatures);
            Collections.sort(signatures, sByteArrayComparator);
            for (int i = 0; i < requestCertificatesList.size(); i++) {
                List<byte[]> requestSignatures = new ArrayList<>(requestCertificatesList.get(i));
                Collections.sort(requestSignatures, sByteArrayComparator);
                if (equalsByteArrayList(signatures, requestSignatures)) {
                    sProviderCache.put(cacheKey, info);
                    Trace.endSection();
                    return info;
                }
            }
            Trace.endSection();
            return null;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0152 A[Catch: all -> 0x015a, TRY_ENTER, TryCatch #3 {all -> 0x015a, blocks: (B:5:0x003b, B:65:0x0152, B:66:0x0155, B:67:0x0159, B:52:0x0127, B:53:0x012a), top: B:79:0x003b }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [androidx.core.provider.FontProvider$ContentQueryWrapper] */
    /* JADX WARN: Type inference failed for: r17v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v9 */
    static FontsContractCompat.FontInfo[] query(Context context, FontRequest request, String authority, CancellationSignal cancellationSignal) throws Throwable {
        ?? r17;
        ContentQueryWrapper queryWrapper;
        int i;
        Uri fileUri;
        Uri fileBaseUri;
        boolean italic;
        Trace.beginSection("FontProvider.query");
        try {
            ArrayList<FontsContractCompat.FontInfo> result = new ArrayList<>();
            Uri uri = new Uri.Builder().scheme("content").authority(authority).build();
            Uri fileBaseUri2 = new Uri.Builder().scheme("content").authority(authority).appendPath("file").build();
            Cursor cursor = null;
            try {
                ContentQueryWrapper queryWrapper2 = ContentQueryWrapper.CC.make(context, uri);
                try {
                    r17 = FontsContractCompat.Columns.WEIGHT;
                    String[] projection = {APEZProvider.FILEID, FontsContractCompat.Columns.FILE_ID, FontsContractCompat.Columns.TTC_INDEX, FontsContractCompat.Columns.VARIATION_SETTINGS, FontsContractCompat.Columns.WEIGHT, FontsContractCompat.Columns.ITALIC, FontsContractCompat.Columns.RESULT_CODE};
                    Trace.beginSection("ContentQueryWrapper.query");
                    try {
                        try {
                            cursor = queryWrapper2.query(uri, projection, "query = ?", new String[]{request.getQuery()}, null, cancellationSignal);
                            Trace.endSection();
                            if (cursor == null || cursor.getCount() <= 0) {
                                queryWrapper = queryWrapper2;
                            } else {
                                int resultCodeColumnIndex = cursor.getColumnIndex(FontsContractCompat.Columns.RESULT_CODE);
                                result = new ArrayList<>();
                                int idColumnIndex = cursor.getColumnIndex(APEZProvider.FILEID);
                                int fileIdColumnIndex = cursor.getColumnIndex(FontsContractCompat.Columns.FILE_ID);
                                int ttcIndexColumnIndex = cursor.getColumnIndex(FontsContractCompat.Columns.TTC_INDEX);
                                int weightColumnIndex = cursor.getColumnIndex(FontsContractCompat.Columns.WEIGHT);
                                int italicColumnIndex = cursor.getColumnIndex(FontsContractCompat.Columns.ITALIC);
                                while (cursor.moveToNext()) {
                                    if (resultCodeColumnIndex != -1) {
                                        try {
                                            i = cursor.getInt(resultCodeColumnIndex);
                                        } catch (Throwable th) {
                                            th = th;
                                            r17 = queryWrapper2;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            r17.close();
                                            throw th;
                                        }
                                    } else {
                                        i = 0;
                                    }
                                    int resultCode = i;
                                    int ttcIndex = ttcIndexColumnIndex != -1 ? cursor.getInt(ttcIndexColumnIndex) : 0;
                                    if (fileIdColumnIndex == -1) {
                                        long id = cursor.getLong(idColumnIndex);
                                        Uri fileUri2 = ContentUris.withAppendedId(uri, id);
                                        fileUri = fileUri2;
                                    } else {
                                        long id2 = cursor.getLong(fileIdColumnIndex);
                                        fileUri = ContentUris.withAppendedId(fileBaseUri2, id2);
                                    }
                                    int weight = weightColumnIndex != -1 ? cursor.getInt(weightColumnIndex) : 400;
                                    if (italicColumnIndex != -1) {
                                        try {
                                            fileBaseUri = fileBaseUri2;
                                            italic = true;
                                            if (cursor.getInt(italicColumnIndex) != 1) {
                                            }
                                            ContentQueryWrapper queryWrapper3 = queryWrapper2;
                                            Uri uri2 = uri;
                                            result.add(FontsContractCompat.FontInfo.create(fileUri, ttcIndex, weight, italic, resultCode));
                                            queryWrapper2 = queryWrapper3;
                                            uri = uri2;
                                            fileBaseUri2 = fileBaseUri;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            r17 = queryWrapper2;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            r17.close();
                                            throw th;
                                        }
                                    } else {
                                        fileBaseUri = fileBaseUri2;
                                    }
                                    italic = false;
                                    ContentQueryWrapper queryWrapper4 = queryWrapper2;
                                    Uri uri3 = uri;
                                    result.add(FontsContractCompat.FontInfo.create(fileUri, ttcIndex, weight, italic, resultCode));
                                    queryWrapper2 = queryWrapper4;
                                    uri = uri3;
                                    fileBaseUri2 = fileBaseUri;
                                }
                                queryWrapper = queryWrapper2;
                            }
                            if (cursor != null) {
                                cursor.close();
                            }
                            queryWrapper.close();
                            FontsContractCompat.FontInfo[] fontInfoArr = (FontsContractCompat.FontInfo[]) result.toArray(new FontsContractCompat.FontInfo[0]);
                            Trace.endSection();
                            return fontInfoArr;
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    r17 = queryWrapper2;
                }
            } catch (Throwable th6) {
                th = th6;
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    private static List<List<byte[]>> getCertificates(FontRequest request, Resources resources) {
        if (request.getCertificates() != null) {
            return request.getCertificates();
        }
        int resourceId = request.getCertificatesArrayResId();
        return FontResourcesParserCompat.readCerts(resources, resourceId);
    }

    static /* synthetic */ int lambda$static$0(byte[] l, byte[] r) {
        if (l.length != r.length) {
            return l.length - r.length;
        }
        for (int i = 0; i < l.length; i++) {
            if (l[i] != r[i]) {
                return l[i] - r[i];
            }
        }
        return 0;
    }

    private static boolean equalsByteArrayList(List<byte[]> signatures, List<byte[]> requestSignatures) {
        if (signatures.size() != requestSignatures.size()) {
            return false;
        }
        for (int i = 0; i < signatures.size(); i++) {
            if (!Arrays.equals(signatures.get(i), requestSignatures.get(i))) {
                return false;
            }
        }
        return true;
    }

    private static List<byte[]> convertToByteArrayList(Signature[] signatures) {
        List<byte[]> shaList = new ArrayList<>();
        for (Signature signature : signatures) {
            shaList.add(signature.toByteArray());
        }
        return shaList;
    }

    private interface ContentQueryWrapper {
        void close();

        Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        /* JADX INFO: renamed from: androidx.core.provider.FontProvider$ContentQueryWrapper$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static ContentQueryWrapper make(Context context, Uri uri) {
                if (Build.VERSION.SDK_INT < 24) {
                    return new ContentQueryWrapperApi16Impl(context, uri);
                }
                return new ContentQueryWrapperApi24Impl(context, uri);
            }
        }
    }

    private static class ContentQueryWrapperApi16Impl implements ContentQueryWrapper {
        private final ContentProviderClient mClient;

        ContentQueryWrapperApi16Impl(Context context, Uri uri) {
            this.mClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder, CancellationSignal cancellationSignal) {
            RemoteException e;
            if (this.mClient == null) {
                return null;
            }
            try {
                try {
                    return this.mClient.query(uri, projection, selection, selectionArgs, sortOrder, cancellationSignal);
                } catch (RemoteException e2) {
                    e = e2;
                    Log.w("FontsProvider", "Unable to query the content provider", e);
                    return null;
                }
            } catch (RemoteException e3) {
                e = e3;
            }
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        public void close() {
            if (this.mClient != null) {
                this.mClient.release();
            }
        }
    }

    private static class ContentQueryWrapperApi24Impl implements ContentQueryWrapper {
        private final ContentProviderClient mClient;

        ContentQueryWrapperApi24Impl(Context context, Uri uri) {
            this.mClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder, CancellationSignal cancellationSignal) {
            RemoteException e;
            if (this.mClient == null) {
                return null;
            }
            try {
                try {
                    return this.mClient.query(uri, projection, selection, selectionArgs, sortOrder, cancellationSignal);
                } catch (RemoteException e2) {
                    e = e2;
                    Log.w("FontsProvider", "Unable to query the content provider", e);
                    return null;
                }
            } catch (RemoteException e3) {
                e = e3;
            }
        }

        @Override // androidx.core.provider.FontProvider.ContentQueryWrapper
        public void close() throws Exception {
            if (this.mClient != null) {
                OnBackPressedCallback$$ExternalSyntheticAutoCloseableDispatcher0.m(this.mClient);
            }
        }
    }
}
