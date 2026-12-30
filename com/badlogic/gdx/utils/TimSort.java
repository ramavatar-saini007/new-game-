package com.badlogic.gdx.utils;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
class TimSort<T> {
    private static final boolean DEBUG = false;
    private static final int INITIAL_TMP_STORAGE_LENGTH = 256;
    private static final int MIN_GALLOP = 7;
    private static final int MIN_MERGE = 32;
    private T[] a;
    private Comparator<? super T> c;
    private int minGallop;
    private final int[] runBase;
    private final int[] runLen;
    private int stackSize;
    private T[] tmp;
    private int tmpCount;

    TimSort() {
        this.minGallop = 7;
        this.stackSize = 0;
        this.tmp = (T[]) new Object[256];
        this.runBase = new int[40];
        this.runLen = new int[40];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void doSort(T[] a, Comparator<T> comparator, int lo, int hi) {
        this.stackSize = 0;
        rangeCheck(a.length, lo, hi);
        int nRemaining = hi - lo;
        if (nRemaining < 2) {
            return;
        }
        if (nRemaining < 32) {
            int initRunLen = countRunAndMakeAscending(a, lo, hi, comparator);
            binarySort(a, lo, hi, lo + initRunLen, comparator);
            return;
        }
        this.a = a;
        this.c = comparator;
        this.tmpCount = 0;
        int minRun = minRunLength(nRemaining);
        do {
            int runLen = countRunAndMakeAscending(a, lo, hi, comparator);
            if (runLen < minRun) {
                int force = nRemaining <= minRun ? nRemaining : minRun;
                binarySort(a, lo, lo + force, lo + runLen, comparator);
                runLen = force;
            }
            pushRun(lo, runLen);
            mergeCollapse();
            lo += runLen;
            nRemaining -= runLen;
        } while (nRemaining != 0);
        mergeForceCollapse();
        this.a = null;
        this.c = null;
        T[] tmp = this.tmp;
        int n = this.tmpCount;
        for (int i = 0; i < n; i++) {
            tmp[i] = null;
        }
    }

    private TimSort(T[] tArr, Comparator<? super T> comparator) {
        this.minGallop = 7;
        this.stackSize = 0;
        this.a = tArr;
        this.c = comparator;
        int length = tArr.length;
        this.tmp = (T[]) new Object[length < 512 ? length >>> 1 : 256];
        int i = length < 120 ? 5 : length < 1542 ? 10 : length < 119151 ? 19 : 40;
        this.runBase = new int[i];
        this.runLen = new int[i];
    }

    static <T> void sort(T[] a, Comparator<? super T> c) {
        sort(a, 0, a.length, c);
    }

    static <T> void sort(T[] a, int lo, int hi, Comparator<? super T> c) {
        if (c == null) {
            Arrays.sort(a, lo, hi);
            return;
        }
        rangeCheck(a.length, lo, hi);
        int nRemaining = hi - lo;
        if (nRemaining < 2) {
            return;
        }
        if (nRemaining < 32) {
            int initRunLen = countRunAndMakeAscending(a, lo, hi, c);
            binarySort(a, lo, hi, lo + initRunLen, c);
            return;
        }
        TimSort<T> ts = new TimSort<>(a, c);
        int minRun = minRunLength(nRemaining);
        do {
            int runLen = countRunAndMakeAscending(a, lo, hi, c);
            if (runLen < minRun) {
                int force = nRemaining <= minRun ? nRemaining : minRun;
                binarySort(a, lo, lo + force, lo + runLen, c);
                runLen = force;
            }
            ts.pushRun(lo, runLen);
            ts.mergeCollapse();
            lo += runLen;
            nRemaining -= runLen;
        } while (nRemaining != 0);
        ts.mergeForceCollapse();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x001f. Please report as an issue. */
    private static <T> void binarySort(T[] a, int lo, int hi, int start, Comparator<? super T> c) {
        if (start == lo) {
            start++;
        }
        while (start < hi) {
            T pivot = a[start];
            int left = lo;
            int right = start;
            while (left < right) {
                int mid = (left + right) >>> 1;
                if (c.compare(pivot, a[mid]) < 0) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            int n = start - left;
            switch (n) {
                case 2:
                    a[left + 2] = a[left + 1];
                case 1:
                    a[left + 1] = a[left];
                    break;
                default:
                    System.arraycopy(a, left, a, left + 1, n);
                    break;
            }
            a[left] = pivot;
            start++;
        }
    }

    private static <T> int countRunAndMakeAscending(T[] a, int lo, int hi, Comparator<? super T> c) {
        int runHi = lo + 1;
        if (runHi == hi) {
            return 1;
        }
        int runHi2 = runHi + 1;
        if (c.compare(a[runHi], a[lo]) < 0) {
            while (runHi2 < hi && c.compare(a[runHi2], a[runHi2 - 1]) < 0) {
                runHi2++;
            }
            reverseRange(a, lo, runHi2);
        } else {
            while (runHi2 < hi && c.compare(a[runHi2], a[runHi2 - 1]) >= 0) {
                runHi2++;
            }
        }
        return runHi2 - lo;
    }

    private static void reverseRange(Object[] a, int hi, int hi2) {
        int hi3 = hi2 - 1;
        while (hi < hi3) {
            Object t = a[hi];
            int lo = hi + 1;
            a[hi] = a[hi3];
            a[hi3] = t;
            hi3--;
            hi = lo;
        }
    }

    private static int minRunLength(int n) {
        int r = 0;
        while (n >= 32) {
            r |= n & 1;
            n >>= 1;
        }
        return n + r;
    }

    private void pushRun(int runBase, int runLen) {
        this.runBase[this.stackSize] = runBase;
        this.runLen[this.stackSize] = runLen;
        this.stackSize++;
    }

    private void mergeCollapse() {
        while (this.stackSize > 1) {
            int n = this.stackSize - 2;
            if (n > 0 && this.runLen[n - 1] <= this.runLen[n] + this.runLen[n + 1]) {
                if (this.runLen[n - 1] < this.runLen[n + 1]) {
                    n--;
                }
                mergeAt(n);
            } else if (this.runLen[n] <= this.runLen[n + 1]) {
                mergeAt(n);
            } else {
                return;
            }
        }
    }

    private void mergeForceCollapse() {
        while (this.stackSize > 1) {
            int n = this.stackSize - 2;
            if (n > 0 && this.runLen[n - 1] < this.runLen[n + 1]) {
                n--;
            }
            mergeAt(n);
        }
    }

    private void mergeAt(int i) {
        int len2;
        int base1 = this.runBase[i];
        int len1 = this.runLen[i];
        int base2 = this.runBase[i + 1];
        int len3 = this.runLen[i + 1];
        this.runLen[i] = len1 + len3;
        if (i == this.stackSize - 3) {
            this.runBase[i + 1] = this.runBase[i + 2];
            this.runLen[i + 1] = this.runLen[i + 2];
        }
        this.stackSize--;
        int k = gallopRight(this.a[base2], this.a, base1, len1, 0, this.c);
        int base3 = base1 + k;
        int len4 = len1 - k;
        if (len4 == 0 || (len2 = gallopLeft(this.a[(base3 + len4) - 1], this.a, base2, len3, len3 - 1, this.c)) == 0) {
            return;
        }
        if (len4 <= len2) {
            mergeLo(base3, len4, base2, len2);
        } else {
            mergeHi(base3, len4, base2, len2);
        }
    }

    private static <T> int gallopLeft(T key, T[] a, int base, int len, int hint, Comparator<? super T> c) {
        int lastOfs;
        int ofs;
        int lastOfs2 = 0;
        int ofs2 = 1;
        if (c.compare(key, a[base + hint]) > 0) {
            int maxOfs = len - hint;
            while (ofs2 < maxOfs && c.compare(key, a[base + hint + ofs2]) > 0) {
                lastOfs2 = ofs2;
                ofs2 = (ofs2 << 1) + 1;
                if (ofs2 <= 0) {
                    ofs2 = maxOfs;
                }
            }
            if (ofs2 > maxOfs) {
                ofs2 = maxOfs;
            }
            lastOfs = lastOfs2 + hint;
            ofs = ofs2 + hint;
        } else {
            int maxOfs2 = hint + 1;
            while (ofs2 < maxOfs2 && c.compare(key, a[(base + hint) - ofs2]) <= 0) {
                lastOfs2 = ofs2;
                ofs2 = (ofs2 << 1) + 1;
                if (ofs2 <= 0) {
                    ofs2 = maxOfs2;
                }
            }
            if (ofs2 > maxOfs2) {
                ofs2 = maxOfs2;
            }
            int tmp = lastOfs2;
            lastOfs = hint - ofs2;
            ofs = hint - tmp;
        }
        int lastOfs3 = lastOfs + 1;
        while (lastOfs3 < ofs) {
            int m = ((ofs - lastOfs3) >>> 1) + lastOfs3;
            if (c.compare(key, a[base + m]) > 0) {
                lastOfs3 = m + 1;
            } else {
                ofs = m;
            }
        }
        return ofs;
    }

    private static <T> int gallopRight(T key, T[] a, int base, int len, int hint, Comparator<? super T> c) {
        int lastOfs;
        int ofs;
        int ofs2 = 1;
        int lastOfs2 = 0;
        if (c.compare(key, a[base + hint]) < 0) {
            int maxOfs = hint + 1;
            while (ofs2 < maxOfs && c.compare(key, a[(base + hint) - ofs2]) < 0) {
                lastOfs2 = ofs2;
                ofs2 = (ofs2 << 1) + 1;
                if (ofs2 <= 0) {
                    ofs2 = maxOfs;
                }
            }
            if (ofs2 > maxOfs) {
                ofs2 = maxOfs;
            }
            int tmp = lastOfs2;
            lastOfs = hint - ofs2;
            ofs = hint - tmp;
        } else {
            int maxOfs2 = len - hint;
            while (ofs2 < maxOfs2 && c.compare(key, a[base + hint + ofs2]) >= 0) {
                lastOfs2 = ofs2;
                ofs2 = (ofs2 << 1) + 1;
                if (ofs2 <= 0) {
                    ofs2 = maxOfs2;
                }
            }
            if (ofs2 > maxOfs2) {
                ofs2 = maxOfs2;
            }
            lastOfs = lastOfs2 + hint;
            ofs = ofs2 + hint;
        }
        int lastOfs3 = lastOfs + 1;
        while (lastOfs3 < ofs) {
            int m = ((ofs - lastOfs3) >>> 1) + lastOfs3;
            if (c.compare(key, a[base + m]) < 0) {
                ofs = m;
            } else {
                lastOfs3 = m + 1;
            }
        }
        return ofs;
    }

    private void mergeLo(int base1, int len1, int base2, int len2) {
        int dest;
        T[] tmp;
        int dest2;
        int dest3;
        int dest4;
        int len3;
        int len4;
        int cursor2;
        int len5;
        int len6 = len1;
        T[] a = this.a;
        T[] tmp2 = ensureCapacity(len6);
        System.arraycopy(a, base1, tmp2, 0, len6);
        int dest5 = 0;
        int count1 = base1 + 1;
        int cursor3 = base2 + 1;
        a[base1] = a[base2];
        int len7 = len2 - 1;
        if (len7 == 0) {
            System.arraycopy(tmp2, 0, a, count1, len6);
            return;
        }
        if (len6 == 1) {
            System.arraycopy(a, cursor3, a, count1, len7);
            a[count1 + len7] = tmp2[0];
            return;
        }
        Comparator<? super T> c = this.c;
        int minGallop = this.minGallop;
        loop0: while (true) {
            int count2 = 0;
            int count3 = 0;
            do {
                if (c.compare(a[cursor3], tmp2[dest5]) < 0) {
                    dest = count1 + 1;
                    int cursor4 = cursor3 + 1;
                    a[count1] = a[cursor3];
                    count3++;
                    len7--;
                    if (len7 == 0) {
                        tmp = tmp2;
                        cursor3 = cursor4;
                        break loop0;
                    } else {
                        count2 = 0;
                        cursor3 = cursor4;
                        count1 = dest;
                        dest2 = count2 | count3;
                    }
                } else {
                    dest = count1 + 1;
                    int cursor1 = dest5 + 1;
                    a[count1] = tmp2[dest5];
                    count2++;
                    len6--;
                    if (len6 == 1) {
                        tmp = tmp2;
                        dest5 = cursor1;
                        break loop0;
                    } else {
                        count3 = 0;
                        dest5 = cursor1;
                        count1 = dest;
                        dest2 = count2 | count3;
                    }
                }
            } while (dest2 < minGallop);
            int len8 = len7;
            int cursor5 = dest5;
            int cursor6 = cursor3;
            int minGallop2 = minGallop;
            int minGallop3 = count1;
            while (true) {
                Comparator<? super T> c2 = c;
                int count4 = gallopRight(a[cursor6], tmp2, cursor5, len6, 0, c2);
                tmp = tmp2;
                c = c2;
                if (count4 == 0) {
                    dest3 = minGallop3;
                    dest4 = cursor5;
                    len3 = len6;
                } else {
                    System.arraycopy(tmp, cursor5, a, minGallop3, count4);
                    dest3 = minGallop3 + count4;
                    int cursor7 = cursor5 + count4;
                    len6 -= count4;
                    if (len6 > 1) {
                        dest4 = cursor7;
                        len3 = len6;
                    } else {
                        len7 = len8;
                        cursor3 = cursor6;
                        minGallop = minGallop2;
                        dest = dest3;
                        dest5 = cursor7;
                        break loop0;
                    }
                }
                int len9 = dest3 + 1;
                int dest6 = dest3;
                int cursor8 = cursor6 + 1;
                a[dest6] = a[cursor6];
                len4 = len8 - 1;
                if (len4 == 0) {
                    dest = len9;
                    len7 = len4;
                    len6 = len3;
                    cursor3 = cursor8;
                    dest5 = dest4;
                    minGallop = minGallop2;
                    break loop0;
                }
                dest = len9;
                int count5 = gallopLeft(tmp[dest4], a, cursor8, len4, 0, c);
                if (count5 == 0) {
                    cursor6 = cursor8;
                } else {
                    System.arraycopy(a, cursor8, a, dest, count5);
                    dest += count5;
                    int cursor9 = cursor8 + count5;
                    len7 = len4 - count5;
                    if (len7 == 0) {
                        len6 = len3;
                        cursor3 = cursor9;
                        dest5 = dest4;
                        minGallop = minGallop2;
                        break loop0;
                    }
                    len4 = len7;
                    cursor6 = cursor9;
                }
                cursor2 = dest + 1;
                cursor5 = dest4 + 1;
                a[dest] = tmp[dest4];
                len5 = len3 - 1;
                if (len5 == 1) {
                    dest = cursor2;
                    dest5 = cursor5;
                    len6 = len5;
                    cursor3 = cursor6;
                    minGallop = minGallop2;
                    len7 = len4;
                    break loop0;
                }
                minGallop2--;
                if (!(count5 >= 7) && !(count4 >= 7)) {
                    break;
                }
                minGallop3 = cursor2;
                len8 = len4;
                tmp2 = tmp;
                len6 = len5;
            }
            if (minGallop2 < 0) {
                minGallop2 = 0;
            }
            minGallop = minGallop2 + 2;
            count1 = cursor2;
            dest5 = cursor5;
            len7 = len4;
            tmp2 = tmp;
            len6 = len5;
            cursor3 = cursor6;
        }
        this.minGallop = minGallop < 1 ? 1 : minGallop;
        if (len6 == 1) {
            System.arraycopy(a, cursor3, a, dest, len7);
            a[dest + len7] = tmp[dest5];
        } else {
            if (len6 == 0) {
                throw new IllegalArgumentException("Comparison method violates its general contract!");
            }
            System.arraycopy(tmp, dest5, a, dest, len6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x016f A[LOOP:1: B:11:0x0044->B:68:0x016f, LOOP_END] */
    private void mergeHi(int base1, int len1, int base2, int len2) {
        int dest;
        T[] tmp;
        int dest2;
        Comparator<? super T> c;
        int cursor1;
        int len3;
        int dest3 = len2;
        T[] a = this.a;
        T[] tmp2 = ensureCapacity(dest3);
        System.arraycopy(a, base2, tmp2, 0, dest3);
        int cursor2 = (base1 + len1) - 1;
        int len4 = dest3 - 1;
        int dest4 = (base2 + dest3) - 1;
        int dest5 = dest4 - 1;
        int cursor3 = cursor2 - 1;
        a[dest4] = a[cursor2];
        int len5 = len1 - 1;
        if (len5 == 0) {
            System.arraycopy(tmp2, 0, a, dest5 - (dest3 - 1), dest3);
            return;
        }
        if (dest3 == 1) {
            int dest6 = dest5 - len5;
            System.arraycopy(a, (cursor3 - len5) + 1, a, dest6 + 1, len5);
            a[dest6] = tmp2[len4];
            return;
        }
        int count2 = dest5;
        Comparator<? super T> c2 = this.c;
        int dest7 = this.minGallop;
        loop0: while (true) {
            int count1 = 0;
            int count3 = 0;
            while (true) {
                if (c2.compare(tmp2[len4], a[cursor3]) < 0) {
                    dest = count2 - 1;
                    int cursor4 = cursor3 - 1;
                    a[count2] = a[cursor3];
                    count1++;
                    len5--;
                    if (len5 == 0) {
                        tmp = tmp2;
                        cursor3 = cursor4;
                        break loop0;
                    }
                    count3 = 0;
                    cursor3 = cursor4;
                    count2 = dest;
                    if ((count1 | count3) >= dest7) {
                        break;
                    }
                    tmp2 = tmp2;
                    c2 = c2;
                } else {
                    dest = count2 - 1;
                    int cursor5 = len4 - 1;
                    a[count2] = tmp2[len4];
                    count3++;
                    dest3--;
                    if (dest3 == 1) {
                        tmp = tmp2;
                        len4 = cursor5;
                        break loop0;
                    }
                    count1 = 0;
                    len4 = cursor5;
                    count2 = dest;
                    if ((count1 | count3) >= dest7) {
                        break;
                    }
                    tmp2 = tmp2;
                    c2 = c2;
                }
            }
            int dest8 = len4;
            int cursor6 = len5;
            int cursor7 = cursor3;
            int minGallop = dest7;
            int len6 = dest3;
            int dest9 = count2;
            while (true) {
                int count4 = cursor6 - gallopRight(tmp2[dest8], a, base1, cursor6, cursor6 - 1, c2);
                if (count4 == 0) {
                    dest2 = cursor6;
                } else {
                    int dest10 = dest9 - count4;
                    int cursor8 = cursor7 - count4;
                    int len7 = cursor6 - count4;
                    System.arraycopy(a, cursor8 + 1, a, dest10 + 1, count4);
                    if (len7 == 0) {
                        int i = dest8;
                        dest = dest10;
                        dest3 = len6;
                        cursor3 = cursor8;
                        len5 = len7;
                        len4 = i;
                        tmp = tmp2;
                        dest7 = minGallop;
                        break loop0;
                    }
                    dest9 = dest10;
                    cursor7 = cursor8;
                    dest2 = len7;
                }
                int dest11 = dest9 - 1;
                int cursor9 = dest8 - 1;
                a[dest9] = tmp2[dest8];
                int len8 = len6 - 1;
                if (len8 == 1) {
                    len5 = dest2;
                    dest3 = len8;
                    tmp = tmp2;
                    cursor3 = cursor7;
                    dest7 = minGallop;
                    dest = dest11;
                    len4 = cursor9;
                    break loop0;
                }
                T[] tmp3 = tmp2;
                c = c2;
                int iGallopLeft = gallopLeft(a[cursor7], tmp3, 0, len8, len8 - 1, c);
                len6 = len8;
                tmp = tmp3;
                int count5 = len6 - iGallopLeft;
                if (count5 == 0) {
                    dest8 = cursor9;
                } else {
                    dest = dest11 - count5;
                    len4 = cursor9 - count5;
                    int len9 = len6 - count5;
                    int len10 = len4 + 1;
                    System.arraycopy(tmp, len10, a, dest + 1, count5);
                    if (len9 > 1) {
                        len6 = len9;
                        dest11 = dest;
                        dest8 = len4;
                    } else {
                        len5 = dest2;
                        dest3 = len9;
                        cursor3 = cursor7;
                        dest7 = minGallop;
                        break loop0;
                    }
                }
                dest9 = dest11 - 1;
                cursor1 = cursor7 - 1;
                a[dest11] = a[cursor7];
                len3 = dest2 - 1;
                if (len3 == 0) {
                    len5 = len3;
                    dest3 = len6;
                    cursor3 = cursor1;
                    len4 = dest8;
                    dest = dest9;
                    dest7 = minGallop;
                    break loop0;
                }
                minGallop--;
                if (!(count4 >= 7) && !(count5 >= 7)) {
                    break;
                }
                tmp2 = tmp;
                c2 = c;
                cursor7 = cursor1;
                cursor6 = len3;
            }
            if (minGallop < 0) {
                minGallop = 0;
            }
            int count6 = minGallop + 2;
            tmp2 = tmp;
            c2 = c;
            count2 = dest9;
            dest7 = count6;
            len5 = len3;
            dest3 = len6;
            cursor3 = cursor1;
            len4 = dest8;
        }
        this.minGallop = dest7 < 1 ? 1 : dest7;
        if (dest3 == 1) {
            int dest12 = dest - len5;
            System.arraycopy(a, (cursor3 - len5) + 1, a, dest12 + 1, len5);
            a[dest12] = tmp[len4];
        } else {
            if (dest3 == 0) {
                throw new IllegalArgumentException("Comparison method violates its general contract!");
            }
            System.arraycopy(tmp, 0, a, dest - (dest3 - 1), dest3);
        }
    }

    private T[] ensureCapacity(int i) {
        int iMin;
        this.tmpCount = Math.max(this.tmpCount, i);
        if (this.tmp.length < i) {
            int i2 = i | (i >> 1);
            int i3 = i2 | (i2 >> 2);
            int i4 = i3 | (i3 >> 4);
            int i5 = i4 | (i4 >> 8);
            int i6 = (i5 | (i5 >> 16)) + 1;
            if (i6 < 0) {
                iMin = i;
            } else {
                iMin = Math.min(i6, this.a.length >>> 1);
            }
            this.tmp = (T[]) new Object[iMin];
        }
        return this.tmp;
    }

    private static void rangeCheck(int arrayLen, int fromIndex, int toIndex) {
        if (fromIndex > toIndex) {
            throw new IllegalArgumentException("fromIndex(" + fromIndex + ") > toIndex(" + toIndex + ")");
        }
        if (fromIndex < 0) {
            throw new ArrayIndexOutOfBoundsException(fromIndex);
        }
        if (toIndex > arrayLen) {
            throw new ArrayIndexOutOfBoundsException(toIndex);
        }
    }
}
