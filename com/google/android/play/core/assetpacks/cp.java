package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SequenceInputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: com.google.android.play:asset-delivery@@2.3.0 */
/* JADX INFO: loaded from: classes.dex */
final class cp {
    private static final com.google.android.play.core.assetpacks.internal.o a = new com.google.android.play.core.assetpacks.internal.o("ExtractChunkTaskHandler");
    private final byte[] b = new byte[8192];
    private final bm c;
    private final dd d;
    private final er e;
    private final com.google.android.play.core.assetpacks.internal.aq f;
    private final com.google.android.play.core.assetpacks.internal.aq g;

    cp(bm bmVar, com.google.android.play.core.assetpacks.internal.aq aqVar, com.google.android.play.core.assetpacks.internal.aq aqVar2, dd ddVar, er erVar) {
        this.c = bmVar;
        this.f = aqVar;
        this.g = aqVar2;
        this.d = ddVar;
        this.e = erVar;
    }

    private final File b(co coVar) {
        File fileP = this.c.p(coVar.l, coVar.a, coVar.b, coVar.d);
        if (!fileP.exists()) {
            fileP.mkdirs();
        }
        return fileP;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0325  */
    /* JADX WARN: Code duplicated, block: B:139:0x02a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0124 A[Catch: all -> 0x034e, TRY_LEAVE, TryCatch #7 {all -> 0x034e, blocks: (B:10:0x0033, B:36:0x00f7, B:45:0x011b, B:47:0x0124), top: B:142:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x013b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0191 A[Catch: all -> 0x029c, TryCatch #4 {all -> 0x029c, blocks: (B:18:0x0051, B:53:0x014a, B:54:0x0161, B:62:0x0191, B:63:0x019a, B:65:0x01a4, B:67:0x01aa, B:69:0x01b0, B:71:0x01b6, B:73:0x01da, B:74:0x01e6, B:75:0x01ea, B:76:0x01f1, B:78:0x01f7, B:80:0x01fd, B:82:0x0203, B:83:0x0213, B:85:0x0219, B:87:0x021f, B:88:0x0232, B:90:0x0238, B:91:0x0247, B:93:0x024d, B:99:0x028e, B:96:0x0275, B:97:0x027c, B:98:0x027d, B:49:0x0135, B:51:0x013d, B:52:0x0149, B:55:0x0162, B:56:0x0184), top: B:138:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01a4 A[Catch: all -> 0x029c, TryCatch #4 {all -> 0x029c, blocks: (B:18:0x0051, B:53:0x014a, B:54:0x0161, B:62:0x0191, B:63:0x019a, B:65:0x01a4, B:67:0x01aa, B:69:0x01b0, B:71:0x01b6, B:73:0x01da, B:74:0x01e6, B:75:0x01ea, B:76:0x01f1, B:78:0x01f7, B:80:0x01fd, B:82:0x0203, B:83:0x0213, B:85:0x0219, B:87:0x021f, B:88:0x0232, B:90:0x0238, B:91:0x0247, B:93:0x024d, B:99:0x028e, B:96:0x0275, B:97:0x027c, B:98:0x027d, B:49:0x0135, B:51:0x013d, B:52:0x0149, B:55:0x0162, B:56:0x0184), top: B:138:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01b0 A[Catch: all -> 0x029c, TryCatch #4 {all -> 0x029c, blocks: (B:18:0x0051, B:53:0x014a, B:54:0x0161, B:62:0x0191, B:63:0x019a, B:65:0x01a4, B:67:0x01aa, B:69:0x01b0, B:71:0x01b6, B:73:0x01da, B:74:0x01e6, B:75:0x01ea, B:76:0x01f1, B:78:0x01f7, B:80:0x01fd, B:82:0x0203, B:83:0x0213, B:85:0x0219, B:87:0x021f, B:88:0x0232, B:90:0x0238, B:91:0x0247, B:93:0x024d, B:99:0x028e, B:96:0x0275, B:97:0x027c, B:98:0x027d, B:49:0x0135, B:51:0x013d, B:52:0x0149, B:55:0x0162, B:56:0x0184), top: B:138:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01ea A[Catch: all -> 0x029c, TryCatch #4 {all -> 0x029c, blocks: (B:18:0x0051, B:53:0x014a, B:54:0x0161, B:62:0x0191, B:63:0x019a, B:65:0x01a4, B:67:0x01aa, B:69:0x01b0, B:71:0x01b6, B:73:0x01da, B:74:0x01e6, B:75:0x01ea, B:76:0x01f1, B:78:0x01f7, B:80:0x01fd, B:82:0x0203, B:83:0x0213, B:85:0x0219, B:87:0x021f, B:88:0x0232, B:90:0x0238, B:91:0x0247, B:93:0x024d, B:99:0x028e, B:96:0x0275, B:97:0x027c, B:98:0x027d, B:49:0x0135, B:51:0x013d, B:52:0x0149, B:55:0x0162, B:56:0x0184), top: B:138:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01f7 A[Catch: all -> 0x029c, TryCatch #4 {all -> 0x029c, blocks: (B:18:0x0051, B:53:0x014a, B:54:0x0161, B:62:0x0191, B:63:0x019a, B:65:0x01a4, B:67:0x01aa, B:69:0x01b0, B:71:0x01b6, B:73:0x01da, B:74:0x01e6, B:75:0x01ea, B:76:0x01f1, B:78:0x01f7, B:80:0x01fd, B:82:0x0203, B:83:0x0213, B:85:0x0219, B:87:0x021f, B:88:0x0232, B:90:0x0238, B:91:0x0247, B:93:0x024d, B:99:0x028e, B:96:0x0275, B:97:0x027c, B:98:0x027d, B:49:0x0135, B:51:0x013d, B:52:0x0149, B:55:0x0162, B:56:0x0184), top: B:138:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0203 A[Catch: all -> 0x029c, TryCatch #4 {all -> 0x029c, blocks: (B:18:0x0051, B:53:0x014a, B:54:0x0161, B:62:0x0191, B:63:0x019a, B:65:0x01a4, B:67:0x01aa, B:69:0x01b0, B:71:0x01b6, B:73:0x01da, B:74:0x01e6, B:75:0x01ea, B:76:0x01f1, B:78:0x01f7, B:80:0x01fd, B:82:0x0203, B:83:0x0213, B:85:0x0219, B:87:0x021f, B:88:0x0232, B:90:0x0238, B:91:0x0247, B:93:0x024d, B:99:0x028e, B:96:0x0275, B:97:0x027c, B:98:0x027d, B:49:0x0135, B:51:0x013d, B:52:0x0149, B:55:0x0162, B:56:0x0184), top: B:138:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0219 A[Catch: all -> 0x029c, TryCatch #4 {all -> 0x029c, blocks: (B:18:0x0051, B:53:0x014a, B:54:0x0161, B:62:0x0191, B:63:0x019a, B:65:0x01a4, B:67:0x01aa, B:69:0x01b0, B:71:0x01b6, B:73:0x01da, B:74:0x01e6, B:75:0x01ea, B:76:0x01f1, B:78:0x01f7, B:80:0x01fd, B:82:0x0203, B:83:0x0213, B:85:0x0219, B:87:0x021f, B:88:0x0232, B:90:0x0238, B:91:0x0247, B:93:0x024d, B:99:0x028e, B:96:0x0275, B:97:0x027c, B:98:0x027d, B:49:0x0135, B:51:0x013d, B:52:0x0149, B:55:0x0162, B:56:0x0184), top: B:138:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x021f A[Catch: all -> 0x029c, TryCatch #4 {all -> 0x029c, blocks: (B:18:0x0051, B:53:0x014a, B:54:0x0161, B:62:0x0191, B:63:0x019a, B:65:0x01a4, B:67:0x01aa, B:69:0x01b0, B:71:0x01b6, B:73:0x01da, B:74:0x01e6, B:75:0x01ea, B:76:0x01f1, B:78:0x01f7, B:80:0x01fd, B:82:0x0203, B:83:0x0213, B:85:0x0219, B:87:0x021f, B:88:0x0232, B:90:0x0238, B:91:0x0247, B:93:0x024d, B:99:0x028e, B:96:0x0275, B:97:0x027c, B:98:0x027d, B:49:0x0135, B:51:0x013d, B:52:0x0149, B:55:0x0162, B:56:0x0184), top: B:138:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0232 A[Catch: all -> 0x029c, TryCatch #4 {all -> 0x029c, blocks: (B:18:0x0051, B:53:0x014a, B:54:0x0161, B:62:0x0191, B:63:0x019a, B:65:0x01a4, B:67:0x01aa, B:69:0x01b0, B:71:0x01b6, B:73:0x01da, B:74:0x01e6, B:75:0x01ea, B:76:0x01f1, B:78:0x01f7, B:80:0x01fd, B:82:0x0203, B:83:0x0213, B:85:0x0219, B:87:0x021f, B:88:0x0232, B:90:0x0238, B:91:0x0247, B:93:0x024d, B:99:0x028e, B:96:0x0275, B:97:0x027c, B:98:0x027d, B:49:0x0135, B:51:0x013d, B:52:0x0149, B:55:0x0162, B:56:0x0184), top: B:138:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0238 A[Catch: all -> 0x029c, TryCatch #4 {all -> 0x029c, blocks: (B:18:0x0051, B:53:0x014a, B:54:0x0161, B:62:0x0191, B:63:0x019a, B:65:0x01a4, B:67:0x01aa, B:69:0x01b0, B:71:0x01b6, B:73:0x01da, B:74:0x01e6, B:75:0x01ea, B:76:0x01f1, B:78:0x01f7, B:80:0x01fd, B:82:0x0203, B:83:0x0213, B:85:0x0219, B:87:0x021f, B:88:0x0232, B:90:0x0238, B:91:0x0247, B:93:0x024d, B:99:0x028e, B:96:0x0275, B:97:0x027c, B:98:0x027d, B:49:0x0135, B:51:0x013d, B:52:0x0149, B:55:0x0162, B:56:0x0184), top: B:138:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0247 A[Catch: all -> 0x029c, TryCatch #4 {all -> 0x029c, blocks: (B:18:0x0051, B:53:0x014a, B:54:0x0161, B:62:0x0191, B:63:0x019a, B:65:0x01a4, B:67:0x01aa, B:69:0x01b0, B:71:0x01b6, B:73:0x01da, B:74:0x01e6, B:75:0x01ea, B:76:0x01f1, B:78:0x01f7, B:80:0x01fd, B:82:0x0203, B:83:0x0213, B:85:0x0219, B:87:0x021f, B:88:0x0232, B:90:0x0238, B:91:0x0247, B:93:0x024d, B:99:0x028e, B:96:0x0275, B:97:0x027c, B:98:0x027d, B:49:0x0135, B:51:0x013d, B:52:0x0149, B:55:0x0162, B:56:0x0184), top: B:138:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x024d A[Catch: all -> 0x029c, TryCatch #4 {all -> 0x029c, blocks: (B:18:0x0051, B:53:0x014a, B:54:0x0161, B:62:0x0191, B:63:0x019a, B:65:0x01a4, B:67:0x01aa, B:69:0x01b0, B:71:0x01b6, B:73:0x01da, B:74:0x01e6, B:75:0x01ea, B:76:0x01f1, B:78:0x01f7, B:80:0x01fd, B:82:0x0203, B:83:0x0213, B:85:0x0219, B:87:0x021f, B:88:0x0232, B:90:0x0238, B:91:0x0247, B:93:0x024d, B:99:0x028e, B:96:0x0275, B:97:0x027c, B:98:0x027d, B:49:0x0135, B:51:0x013d, B:52:0x0149, B:55:0x0162, B:56:0x0184), top: B:138:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0274  */
    /* JADX WARN: Code duplicated, block: B:96:0x0275 A[Catch: all -> 0x029c, TryCatch #4 {all -> 0x029c, blocks: (B:18:0x0051, B:53:0x014a, B:54:0x0161, B:62:0x0191, B:63:0x019a, B:65:0x01a4, B:67:0x01aa, B:69:0x01b0, B:71:0x01b6, B:73:0x01da, B:74:0x01e6, B:75:0x01ea, B:76:0x01f1, B:78:0x01f7, B:80:0x01fd, B:82:0x0203, B:83:0x0213, B:85:0x0219, B:87:0x021f, B:88:0x0232, B:90:0x0238, B:91:0x0247, B:93:0x024d, B:99:0x028e, B:96:0x0275, B:97:0x027c, B:98:0x027d, B:49:0x0135, B:51:0x013d, B:52:0x0149, B:55:0x0162, B:56:0x0184), top: B:138:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x027d A[Catch: all -> 0x029c, TryCatch #4 {all -> 0x029c, blocks: (B:18:0x0051, B:53:0x014a, B:54:0x0161, B:62:0x0191, B:63:0x019a, B:65:0x01a4, B:67:0x01aa, B:69:0x01b0, B:71:0x01b6, B:73:0x01da, B:74:0x01e6, B:75:0x01ea, B:76:0x01f1, B:78:0x01f7, B:80:0x01fd, B:82:0x0203, B:83:0x0213, B:85:0x0219, B:87:0x021f, B:88:0x0232, B:90:0x0238, B:91:0x0247, B:93:0x024d, B:99:0x028e, B:96:0x0275, B:97:0x027c, B:98:0x027d, B:49:0x0135, B:51:0x013d, B:52:0x0149, B:55:0x0162, B:56:0x0184), top: B:138:0x0035 }] */
    public final void a(co coVar) throws Throwable {
        InputStream gZIPInputStream;
        Throwable th;
        int i;
        int iMin;
        int iMax;
        long length;
        InputStream sequenceInputStream;
        int i2;
        ch chVar;
        fj fjVarB;
        File fileC;
        long length2;
        bm bmVar = this.c;
        String str = coVar.l;
        int i3 = coVar.a;
        long j = coVar.b;
        String str2 = coVar.d;
        fd fdVar = new fd(bmVar, str, i3, j, str2);
        File fileO = bmVar.o(str, i3, j, str2);
        if (!fileO.exists()) {
            fileO.mkdirs();
        }
        try {
            InputStream inputStream = coVar.j;
            switch (coVar.e) {
                case 1:
                    gZIPInputStream = new GZIPInputStream(inputStream, 8192);
                    break;
                default:
                    gZIPInputStream = inputStream;
                    break;
            }
            try {
                try {
                    try {
                        if (coVar.f > 0) {
                            try {
                                fc fcVarB = fdVar.b();
                                int iB = fcVarB.b();
                                int i4 = coVar.f;
                                if (iB != i4 - 1) {
                                    throw new cz(String.format("Trying to resume with chunk number %s when previously processed chunk was number %s.", Integer.valueOf(i4), Integer.valueOf(fcVarB.b())), coVar.k);
                                }
                                try {
                                    switch (fcVarB.a()) {
                                        case 1:
                                            a.a("Resuming zip entry from last chunk during file %s.", fcVarB.e());
                                            File file = new File(fcVarB.e());
                                            if (!file.exists()) {
                                                throw new cz("Partial file specified in checkpoint does not exist. Corrupt directory.", coVar.k);
                                            }
                                            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                                            randomAccessFile.seek(fcVarB.c());
                                            long jD = fcVarB.d();
                                            do {
                                                i = 3;
                                                iMin = (int) Math.min(jD, 8192L);
                                                iMax = Math.max(gZIPInputStream.read(this.b, 0, iMin), 0);
                                                if (iMax > 0) {
                                                    randomAccessFile.write(this.b, 0, iMax);
                                                }
                                                jD -= (long) iMax;
                                                if (jD > 0) {
                                                }
                                                length = randomAccessFile.length();
                                                randomAccessFile.close();
                                                if (iMax != iMin) {
                                                    a.a("Chunk has ended while resuming the previous chunks file content.", new Object[0]);
                                                    gZIPInputStream = gZIPInputStream;
                                                    fdVar.g(file.getCanonicalPath(), length, jD, coVar.f);
                                                    sequenceInputStream = null;
                                                }
                                                if (sequenceInputStream != null) {
                                                    chVar = new ch(sequenceInputStream);
                                                    File fileB = b(coVar);
                                                    do {
                                                        fjVarB = chVar.b();
                                                        if (!fjVarB.e() && !chVar.c()) {
                                                            if (fjVarB.h() || fjVarB.g()) {
                                                                fdVar.k(fjVarB.f(), chVar);
                                                            } else {
                                                                fdVar.j(fjVarB.f());
                                                                File file2 = new File(fileB, fjVarB.c());
                                                                file2.getParentFile().mkdirs();
                                                                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                                                int i5 = chVar.read(this.b, 0, 8192);
                                                                while (i5 > 0) {
                                                                    fileOutputStream.write(this.b, 0, i5);
                                                                    i5 = chVar.read(this.b, 0, 8192);
                                                                }
                                                                fileOutputStream.close();
                                                            }
                                                        }
                                                        if (!chVar.d()) {
                                                        }
                                                        if (chVar.c()) {
                                                            a.a("Writing central directory metadata.", new Object[0]);
                                                            fdVar.k(fjVarB.f(), sequenceInputStream);
                                                        }
                                                        if (!coVar.a()) {
                                                            if (fjVarB.e()) {
                                                                a.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                                                                fdVar.h(fjVarB.f(), coVar.f);
                                                            } else if (chVar.c()) {
                                                                a.a("Writing slice checkpoint for central directory.", new Object[0]);
                                                                fdVar.f(coVar.f);
                                                            } else {
                                                                if (fjVarB.a() == 0) {
                                                                    a.a("Writing slice checkpoint for partial file.", new Object[0]);
                                                                    fileC = new File(b(coVar), fjVarB.c());
                                                                    length2 = fjVarB.b() - chVar.a();
                                                                    if (fileC.length() == length2) {
                                                                        throw new cz("Partial file is of unexpected size.");
                                                                    }
                                                                } else {
                                                                    a.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                                                    fileC = fdVar.c();
                                                                    length2 = fileC.length();
                                                                }
                                                                fdVar.g(fileC.getCanonicalPath(), length2, chVar.a(), coVar.f);
                                                            }
                                                        }
                                                    } while (!chVar.c());
                                                    if (chVar.c()) {
                                                        a.a("Writing central directory metadata.", new Object[0]);
                                                        fdVar.k(fjVarB.f(), sequenceInputStream);
                                                    }
                                                    if (!coVar.a()) {
                                                        if (fjVarB.e()) {
                                                            a.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                                                            fdVar.h(fjVarB.f(), coVar.f);
                                                        } else if (chVar.c()) {
                                                            a.a("Writing slice checkpoint for central directory.", new Object[0]);
                                                            fdVar.f(coVar.f);
                                                        } else {
                                                            if (fjVarB.a() == 0) {
                                                                a.a("Writing slice checkpoint for partial file.", new Object[0]);
                                                                fileC = new File(b(coVar), fjVarB.c());
                                                                length2 = fjVarB.b() - chVar.a();
                                                                if (fileC.length() == length2) {
                                                                    throw new cz("Partial file is of unexpected size.");
                                                                }
                                                            } else {
                                                                a.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                                                fileC = fdVar.c();
                                                                length2 = fileC.length();
                                                            }
                                                            fdVar.g(fileC.getCanonicalPath(), length2, chVar.a(), coVar.f);
                                                        }
                                                    }
                                                }
                                                gZIPInputStream.close();
                                                if (coVar.a()) {
                                                    try {
                                                        fdVar.i(coVar.f);
                                                    } catch (IOException e) {
                                                        a.b("Writing extraction finished checkpoint failed with %s.", e.getMessage());
                                                        throw new cz("Writing extraction finished checkpoint failed.", e, coVar.k);
                                                    }
                                                }
                                                com.google.android.play.core.assetpacks.internal.o oVar = a;
                                                Integer numValueOf = Integer.valueOf(coVar.f);
                                                String str3 = coVar.d;
                                                String str4 = coVar.l;
                                                Integer numValueOf2 = Integer.valueOf(coVar.k);
                                                Object[] objArr = new Object[4];
                                                objArr[0] = numValueOf;
                                                objArr[1] = str3;
                                                objArr[2] = str4;
                                                objArr[i] = numValueOf2;
                                                oVar.d("Extraction finished for chunk %s of slice %s of pack %s of session %s.", objArr);
                                                ((z) this.f.a()).g(coVar.k, coVar.l, coVar.d, coVar.f);
                                                coVar.j.close();
                                                i2 = i;
                                                if (coVar.i == i2) {
                                                    bh bhVar = (bh) this.g.a();
                                                    String str5 = coVar.l;
                                                    long j2 = coVar.h;
                                                    bhVar.e(AssetPackState.a(str5, 3, 0, j2, j2, this.d.b(str5, coVar), 1, coVar.c, this.e.a(coVar.l)));
                                                }
                                                break;
                                            } while (iMax > 0);
                                            length = randomAccessFile.length();
                                            randomAccessFile.close();
                                            if (iMax != iMin) {
                                                a.a("Chunk has ended while resuming the previous chunks file content.", new Object[0]);
                                                gZIPInputStream = gZIPInputStream;
                                                fdVar.g(file.getCanonicalPath(), length, jD, coVar.f);
                                                sequenceInputStream = null;
                                            }
                                            if (sequenceInputStream != null) {
                                                chVar = new ch(sequenceInputStream);
                                                File fileB2 = b(coVar);
                                                do {
                                                    fjVarB = chVar.b();
                                                    if (!fjVarB.e()) {
                                                        if (fjVarB.h()) {
                                                            fdVar.k(fjVarB.f(), chVar);
                                                        } else {
                                                            fdVar.k(fjVarB.f(), chVar);
                                                        }
                                                    }
                                                    if (!chVar.d()) {
                                                    }
                                                    if (chVar.c()) {
                                                        a.a("Writing central directory metadata.", new Object[0]);
                                                        fdVar.k(fjVarB.f(), sequenceInputStream);
                                                    }
                                                    if (!coVar.a()) {
                                                        if (fjVarB.e()) {
                                                            a.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                                                            fdVar.h(fjVarB.f(), coVar.f);
                                                        } else if (chVar.c()) {
                                                            a.a("Writing slice checkpoint for central directory.", new Object[0]);
                                                            fdVar.f(coVar.f);
                                                        } else {
                                                            if (fjVarB.a() == 0) {
                                                                a.a("Writing slice checkpoint for partial file.", new Object[0]);
                                                                fileC = new File(b(coVar), fjVarB.c());
                                                                length2 = fjVarB.b() - chVar.a();
                                                                if (fileC.length() == length2) {
                                                                    throw new cz("Partial file is of unexpected size.");
                                                                }
                                                            } else {
                                                                a.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                                                fileC = fdVar.c();
                                                                length2 = fileC.length();
                                                            }
                                                            fdVar.g(fileC.getCanonicalPath(), length2, chVar.a(), coVar.f);
                                                        }
                                                    }
                                                } while (!chVar.c());
                                                if (chVar.c()) {
                                                    a.a("Writing central directory metadata.", new Object[0]);
                                                    fdVar.k(fjVarB.f(), sequenceInputStream);
                                                }
                                                if (!coVar.a()) {
                                                    if (fjVarB.e()) {
                                                        a.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                                                        fdVar.h(fjVarB.f(), coVar.f);
                                                    } else if (chVar.c()) {
                                                        a.a("Writing slice checkpoint for central directory.", new Object[0]);
                                                        fdVar.f(coVar.f);
                                                    } else {
                                                        if (fjVarB.a() == 0) {
                                                            a.a("Writing slice checkpoint for partial file.", new Object[0]);
                                                            fileC = new File(b(coVar), fjVarB.c());
                                                            length2 = fjVarB.b() - chVar.a();
                                                            if (fileC.length() == length2) {
                                                                throw new cz("Partial file is of unexpected size.");
                                                            }
                                                        } else {
                                                            a.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                                            fileC = fdVar.c();
                                                            length2 = fileC.length();
                                                        }
                                                        fdVar.g(fileC.getCanonicalPath(), length2, chVar.a(), coVar.f);
                                                    }
                                                }
                                            }
                                            gZIPInputStream.close();
                                            if (coVar.a()) {
                                                fdVar.i(coVar.f);
                                            }
                                            com.google.android.play.core.assetpacks.internal.o oVar2 = a;
                                            Integer numValueOf3 = Integer.valueOf(coVar.f);
                                            String str6 = coVar.d;
                                            String str7 = coVar.l;
                                            Integer numValueOf4 = Integer.valueOf(coVar.k);
                                            Object[] objArr2 = new Object[4];
                                            objArr2[0] = numValueOf3;
                                            objArr2[1] = str6;
                                            objArr2[2] = str7;
                                            objArr2[i] = numValueOf4;
                                            oVar2.d("Extraction finished for chunk %s of slice %s of pack %s of session %s.", objArr2);
                                            ((z) this.f.a()).g(coVar.k, coVar.l, coVar.d, coVar.f);
                                            coVar.j.close();
                                            i2 = i;
                                            if (coVar.i == i2) {
                                                bh bhVar2 = (bh) this.g.a();
                                                String str8 = coVar.l;
                                                long j3 = coVar.h;
                                                bhVar2.e(AssetPackState.a(str8, 3, 0, j3, j3, this.d.b(str8, coVar), 1, coVar.c, this.e.a(coVar.l)));
                                            }
                                            break;
                                        case 2:
                                            a.a("Resuming zip entry from last chunk during local file header.", new Object[0]);
                                            File fileM = this.c.m(coVar.l, coVar.a, coVar.b, coVar.d);
                                            if (!fileM.exists()) {
                                                throw new cz("Checkpoint extension file not found.", coVar.k);
                                            }
                                            gZIPInputStream = gZIPInputStream;
                                            sequenceInputStream = new SequenceInputStream(new FileInputStream(fileM), gZIPInputStream);
                                            i = 3;
                                            if (sequenceInputStream != null) {
                                                chVar = new ch(sequenceInputStream);
                                                File fileB3 = b(coVar);
                                                do {
                                                    fjVarB = chVar.b();
                                                    if (!fjVarB.e()) {
                                                        if (fjVarB.h()) {
                                                            fdVar.k(fjVarB.f(), chVar);
                                                        } else {
                                                            fdVar.k(fjVarB.f(), chVar);
                                                        }
                                                    }
                                                    if (!chVar.d()) {
                                                    }
                                                    if (chVar.c()) {
                                                        a.a("Writing central directory metadata.", new Object[0]);
                                                        fdVar.k(fjVarB.f(), sequenceInputStream);
                                                    }
                                                    if (!coVar.a()) {
                                                        if (fjVarB.e()) {
                                                            a.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                                                            fdVar.h(fjVarB.f(), coVar.f);
                                                        } else if (chVar.c()) {
                                                            a.a("Writing slice checkpoint for central directory.", new Object[0]);
                                                            fdVar.f(coVar.f);
                                                        } else {
                                                            if (fjVarB.a() == 0) {
                                                                a.a("Writing slice checkpoint for partial file.", new Object[0]);
                                                                fileC = new File(b(coVar), fjVarB.c());
                                                                length2 = fjVarB.b() - chVar.a();
                                                                if (fileC.length() == length2) {
                                                                    throw new cz("Partial file is of unexpected size.");
                                                                }
                                                            } else {
                                                                a.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                                                fileC = fdVar.c();
                                                                length2 = fileC.length();
                                                            }
                                                            fdVar.g(fileC.getCanonicalPath(), length2, chVar.a(), coVar.f);
                                                        }
                                                    }
                                                } while (!chVar.c());
                                                if (chVar.c()) {
                                                    a.a("Writing central directory metadata.", new Object[0]);
                                                    fdVar.k(fjVarB.f(), sequenceInputStream);
                                                }
                                                if (!coVar.a()) {
                                                    if (fjVarB.e()) {
                                                        a.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                                                        fdVar.h(fjVarB.f(), coVar.f);
                                                    } else if (chVar.c()) {
                                                        a.a("Writing slice checkpoint for central directory.", new Object[0]);
                                                        fdVar.f(coVar.f);
                                                    } else {
                                                        if (fjVarB.a() == 0) {
                                                            a.a("Writing slice checkpoint for partial file.", new Object[0]);
                                                            fileC = new File(b(coVar), fjVarB.c());
                                                            length2 = fjVarB.b() - chVar.a();
                                                            if (fileC.length() == length2) {
                                                                throw new cz("Partial file is of unexpected size.");
                                                            }
                                                        } else {
                                                            a.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                                            fileC = fdVar.c();
                                                            length2 = fileC.length();
                                                        }
                                                        fdVar.g(fileC.getCanonicalPath(), length2, chVar.a(), coVar.f);
                                                    }
                                                }
                                            }
                                            gZIPInputStream.close();
                                            if (coVar.a()) {
                                                fdVar.i(coVar.f);
                                            }
                                            com.google.android.play.core.assetpacks.internal.o oVar3 = a;
                                            Integer numValueOf5 = Integer.valueOf(coVar.f);
                                            String str9 = coVar.d;
                                            String str10 = coVar.l;
                                            Integer numValueOf6 = Integer.valueOf(coVar.k);
                                            Object[] objArr3 = new Object[4];
                                            objArr3[0] = numValueOf5;
                                            objArr3[1] = str9;
                                            objArr3[2] = str10;
                                            objArr3[i] = numValueOf6;
                                            oVar3.d("Extraction finished for chunk %s of slice %s of pack %s of session %s.", objArr3);
                                            ((z) this.f.a()).g(coVar.k, coVar.l, coVar.d, coVar.f);
                                            coVar.j.close();
                                            i2 = i;
                                            if (coVar.i == i2) {
                                                bh bhVar3 = (bh) this.g.a();
                                                String str11 = coVar.l;
                                                long j4 = coVar.h;
                                                bhVar3.e(AssetPackState.a(str11, 3, 0, j4, j4, this.d.b(str11, coVar), 1, coVar.c, this.e.a(coVar.l)));
                                            }
                                            break;
                                        case 3:
                                            a.a("Resuming central directory from last chunk.", new Object[0]);
                                            fdVar.d(gZIPInputStream, fcVarB.c());
                                            if (!coVar.a()) {
                                                throw new cz("Chunk has ended twice during central directory. This should not be possible with chunk sizes of 50MB.", coVar.k);
                                            }
                                            gZIPInputStream = gZIPInputStream;
                                            sequenceInputStream = null;
                                            i = 3;
                                            if (sequenceInputStream != null) {
                                                chVar = new ch(sequenceInputStream);
                                                File fileB4 = b(coVar);
                                                do {
                                                    fjVarB = chVar.b();
                                                    if (!fjVarB.e()) {
                                                        if (fjVarB.h()) {
                                                            fdVar.k(fjVarB.f(), chVar);
                                                        } else {
                                                            fdVar.k(fjVarB.f(), chVar);
                                                        }
                                                    }
                                                    if (!chVar.d()) {
                                                    }
                                                    if (chVar.c()) {
                                                        a.a("Writing central directory metadata.", new Object[0]);
                                                        fdVar.k(fjVarB.f(), sequenceInputStream);
                                                    }
                                                    if (!coVar.a()) {
                                                        if (fjVarB.e()) {
                                                            a.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                                                            fdVar.h(fjVarB.f(), coVar.f);
                                                        } else if (chVar.c()) {
                                                            a.a("Writing slice checkpoint for central directory.", new Object[0]);
                                                            fdVar.f(coVar.f);
                                                        } else {
                                                            if (fjVarB.a() == 0) {
                                                                a.a("Writing slice checkpoint for partial file.", new Object[0]);
                                                                fileC = new File(b(coVar), fjVarB.c());
                                                                length2 = fjVarB.b() - chVar.a();
                                                                if (fileC.length() == length2) {
                                                                    throw new cz("Partial file is of unexpected size.");
                                                                }
                                                            } else {
                                                                a.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                                                fileC = fdVar.c();
                                                                length2 = fileC.length();
                                                            }
                                                            fdVar.g(fileC.getCanonicalPath(), length2, chVar.a(), coVar.f);
                                                        }
                                                    }
                                                } while (!chVar.c());
                                                if (chVar.c()) {
                                                    a.a("Writing central directory metadata.", new Object[0]);
                                                    fdVar.k(fjVarB.f(), sequenceInputStream);
                                                }
                                                if (!coVar.a()) {
                                                    if (fjVarB.e()) {
                                                        a.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                                                        fdVar.h(fjVarB.f(), coVar.f);
                                                    } else if (chVar.c()) {
                                                        a.a("Writing slice checkpoint for central directory.", new Object[0]);
                                                        fdVar.f(coVar.f);
                                                    } else {
                                                        if (fjVarB.a() == 0) {
                                                            a.a("Writing slice checkpoint for partial file.", new Object[0]);
                                                            fileC = new File(b(coVar), fjVarB.c());
                                                            length2 = fjVarB.b() - chVar.a();
                                                            if (fileC.length() == length2) {
                                                                throw new cz("Partial file is of unexpected size.");
                                                            }
                                                        } else {
                                                            a.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                                            fileC = fdVar.c();
                                                            length2 = fileC.length();
                                                        }
                                                        fdVar.g(fileC.getCanonicalPath(), length2, chVar.a(), coVar.f);
                                                    }
                                                }
                                            }
                                            gZIPInputStream.close();
                                            if (coVar.a()) {
                                                fdVar.i(coVar.f);
                                            }
                                            com.google.android.play.core.assetpacks.internal.o oVar4 = a;
                                            Integer numValueOf7 = Integer.valueOf(coVar.f);
                                            String str12 = coVar.d;
                                            String str13 = coVar.l;
                                            Integer numValueOf8 = Integer.valueOf(coVar.k);
                                            Object[] objArr4 = new Object[4];
                                            objArr4[0] = numValueOf7;
                                            objArr4[1] = str12;
                                            objArr4[2] = str13;
                                            objArr4[i] = numValueOf8;
                                            oVar4.d("Extraction finished for chunk %s of slice %s of pack %s of session %s.", objArr4);
                                            ((z) this.f.a()).g(coVar.k, coVar.l, coVar.d, coVar.f);
                                            coVar.j.close();
                                            i2 = i;
                                            if (coVar.i == i2) {
                                                bh bhVar4 = (bh) this.g.a();
                                                String str14 = coVar.l;
                                                long j5 = coVar.h;
                                                bhVar4.e(AssetPackState.a(str14, 3, 0, j5, j5, this.d.b(str14, coVar), 1, coVar.c, this.e.a(coVar.l)));
                                            }
                                            break;
                                        default:
                                            throw new cz(String.format("Slice checkpoint file corrupt. Unexpected FileExtractionStatus %s.", Integer.valueOf(fcVarB.a())), coVar.k);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    gZIPInputStream = gZIPInputStream;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th;
                            } catch (Throwable th4) {
                                th.addSuppressed(th4);
                                throw th;
                            }
                        }
                        i = 3;
                        coVar.j.close();
                        i2 = i;
                    } catch (IOException e2) {
                        com.google.android.play.core.assetpacks.internal.o oVar5 = a;
                        Integer numValueOf9 = Integer.valueOf(coVar.f);
                        String str15 = coVar.d;
                        String str16 = coVar.l;
                        i2 = i;
                        Object[] objArr5 = new Object[i2];
                        objArr5[0] = numValueOf9;
                        objArr5[1] = str15;
                        objArr5[2] = str16;
                        oVar5.e("Could not close file for chunk %s of slice %s of pack %s.", objArr5);
                    }
                    sequenceInputStream = gZIPInputStream;
                    if (sequenceInputStream != null) {
                        chVar = new ch(sequenceInputStream);
                        File fileB5 = b(coVar);
                        do {
                            fjVarB = chVar.b();
                            if (!fjVarB.e()) {
                                if (fjVarB.h()) {
                                    fdVar.k(fjVarB.f(), chVar);
                                } else {
                                    fdVar.k(fjVarB.f(), chVar);
                                }
                            }
                            if (!chVar.d()) {
                            }
                            if (chVar.c()) {
                                a.a("Writing central directory metadata.", new Object[0]);
                                fdVar.k(fjVarB.f(), sequenceInputStream);
                            }
                            if (!coVar.a()) {
                                if (fjVarB.e()) {
                                    a.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                                    fdVar.h(fjVarB.f(), coVar.f);
                                } else if (chVar.c()) {
                                    a.a("Writing slice checkpoint for central directory.", new Object[0]);
                                    fdVar.f(coVar.f);
                                } else {
                                    if (fjVarB.a() == 0) {
                                        a.a("Writing slice checkpoint for partial file.", new Object[0]);
                                        fileC = new File(b(coVar), fjVarB.c());
                                        length2 = fjVarB.b() - chVar.a();
                                        if (fileC.length() == length2) {
                                            throw new cz("Partial file is of unexpected size.");
                                        }
                                    } else {
                                        a.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                        fileC = fdVar.c();
                                        length2 = fileC.length();
                                    }
                                    fdVar.g(fileC.getCanonicalPath(), length2, chVar.a(), coVar.f);
                                }
                            }
                        } while (!chVar.c());
                        if (chVar.c()) {
                            a.a("Writing central directory metadata.", new Object[0]);
                            fdVar.k(fjVarB.f(), sequenceInputStream);
                        }
                        if (!coVar.a()) {
                            if (fjVarB.e()) {
                                a.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                                fdVar.h(fjVarB.f(), coVar.f);
                            } else if (chVar.c()) {
                                a.a("Writing slice checkpoint for central directory.", new Object[0]);
                                fdVar.f(coVar.f);
                            } else {
                                if (fjVarB.a() == 0) {
                                    a.a("Writing slice checkpoint for partial file.", new Object[0]);
                                    fileC = new File(b(coVar), fjVarB.c());
                                    length2 = fjVarB.b() - chVar.a();
                                    if (fileC.length() == length2) {
                                        throw new cz("Partial file is of unexpected size.");
                                    }
                                } else {
                                    a.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                    fileC = fdVar.c();
                                    length2 = fileC.length();
                                }
                                fdVar.g(fileC.getCanonicalPath(), length2, chVar.a(), coVar.f);
                            }
                        }
                    }
                    gZIPInputStream.close();
                    if (coVar.a()) {
                        fdVar.i(coVar.f);
                    }
                    com.google.android.play.core.assetpacks.internal.o oVar6 = a;
                    Integer numValueOf10 = Integer.valueOf(coVar.f);
                    String str17 = coVar.d;
                    String str18 = coVar.l;
                    Integer numValueOf11 = Integer.valueOf(coVar.k);
                    Object[] objArr6 = new Object[4];
                    objArr6[0] = numValueOf10;
                    objArr6[1] = str17;
                    objArr6[2] = str18;
                    objArr6[i] = numValueOf11;
                    oVar6.d("Extraction finished for chunk %s of slice %s of pack %s of session %s.", objArr6);
                    ((z) this.f.a()).g(coVar.k, coVar.l, coVar.d, coVar.f);
                    if (coVar.i == i2) {
                        bh bhVar5 = (bh) this.g.a();
                        String str19 = coVar.l;
                        long j6 = coVar.h;
                        bhVar5.e(AssetPackState.a(str19, 3, 0, j6, j6, this.d.b(str19, coVar), 1, coVar.c, this.e.a(coVar.l)));
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (IOException e3) {
            a.b("IOException during extraction %s.", e3.getMessage());
            throw new cz(String.format("Error extracting chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(coVar.f), coVar.d, coVar.l, Integer.valueOf(coVar.k)), e3, coVar.k);
        }
    }
}
