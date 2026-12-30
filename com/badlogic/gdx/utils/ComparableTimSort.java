package com.badlogic.gdx.utils;

/* JADX INFO: loaded from: classes5.dex */
class ComparableTimSort {
    private static final boolean DEBUG = false;
    private static final int INITIAL_TMP_STORAGE_LENGTH = 256;
    private static final int MIN_GALLOP = 7;
    private static final int MIN_MERGE = 32;
    private Object[] a;
    private int minGallop;
    private final int[] runBase;
    private final int[] runLen;
    private int stackSize;
    private Object[] tmp;

    ComparableTimSort() {
        this.minGallop = 7;
        this.stackSize = 0;
        this.tmp = new Object[256];
        this.runBase = new int[40];
        this.runLen = new int[40];
    }

    public void doSort(Object[] a, int lo, int hi) {
        this.stackSize = 0;
        rangeCheck(a.length, lo, hi);
        int nRemaining = hi - lo;
        if (nRemaining < 2) {
            return;
        }
        if (nRemaining < 32) {
            int initRunLen = countRunAndMakeAscending(a, lo, hi);
            binarySort(a, lo, hi, lo + initRunLen);
            return;
        }
        this.a = a;
        int minRun = minRunLength(nRemaining);
        do {
            int runLen = countRunAndMakeAscending(a, lo, hi);
            if (runLen < minRun) {
                int force = nRemaining <= minRun ? nRemaining : minRun;
                binarySort(a, lo, lo + force, lo + runLen);
                runLen = force;
            }
            pushRun(lo, runLen);
            mergeCollapse();
            lo += runLen;
            nRemaining -= runLen;
        } while (nRemaining != 0);
        mergeForceCollapse();
    }

    private ComparableTimSort(Object[] a) {
        this.minGallop = 7;
        this.stackSize = 0;
        this.a = a;
        int len = a.length;
        Object[] newArray = new Object[len < 512 ? len >>> 1 : 256];
        this.tmp = newArray;
        int stackLen = len < 120 ? 5 : len < 1542 ? 10 : len < 119151 ? 19 : 40;
        this.runBase = new int[stackLen];
        this.runLen = new int[stackLen];
    }

    static void sort(Object[] a) {
        sort(a, 0, a.length);
    }

    static void sort(Object[] a, int lo, int hi) {
        rangeCheck(a.length, lo, hi);
        int nRemaining = hi - lo;
        if (nRemaining < 2) {
            return;
        }
        if (nRemaining < 32) {
            int initRunLen = countRunAndMakeAscending(a, lo, hi);
            binarySort(a, lo, hi, lo + initRunLen);
            return;
        }
        ComparableTimSort ts = new ComparableTimSort(a);
        int minRun = minRunLength(nRemaining);
        do {
            int runLen = countRunAndMakeAscending(a, lo, hi);
            if (runLen < minRun) {
                int force = nRemaining <= minRun ? nRemaining : minRun;
                binarySort(a, lo, lo + force, lo + runLen);
                runLen = force;
            }
            ts.pushRun(lo, runLen);
            ts.mergeCollapse();
            lo += runLen;
            nRemaining -= runLen;
        } while (nRemaining != 0);
        ts.mergeForceCollapse();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0021. Please report as an issue. */
    private static void binarySort(Object[] a, int lo, int hi, int start) {
        if (start == lo) {
            start++;
        }
        while (start < hi) {
            Comparable<Object> pivot = (Comparable) a[start];
            int left = lo;
            int right = start;
            while (left < right) {
                int mid = (left + right) >>> 1;
                if (pivot.compareTo(a[mid]) < 0) {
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

    private static int countRunAndMakeAscending(Object[] a, int lo, int hi) {
        int runHi = lo + 1;
        if (runHi == hi) {
            return 1;
        }
        int runHi2 = runHi + 1;
        if (((Comparable) a[runHi]).compareTo(a[lo]) < 0) {
            while (runHi2 < hi && ((Comparable) a[runHi2]).compareTo(a[runHi2 - 1]) < 0) {
                runHi2++;
            }
            reverseRange(a, lo, runHi2);
        } else {
            while (runHi2 < hi && ((Comparable) a[runHi2]).compareTo(a[runHi2 - 1]) >= 0) {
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
        int k = gallopRight((Comparable) this.a[base2], this.a, base1, len1, 0);
        int base3 = base1 + k;
        int len4 = len1 - k;
        if (len4 == 0 || (len2 = gallopLeft((Comparable) this.a[(base3 + len4) - 1], this.a, base2, len3, len3 - 1)) == 0) {
            return;
        }
        if (len4 <= len2) {
            mergeLo(base3, len4, base2, len2);
        } else {
            mergeHi(base3, len4, base2, len2);
        }
    }

    private static int gallopLeft(Comparable<Object> key, Object[] a, int base, int len, int hint) {
        int lastOfs;
        int ofs;
        int lastOfs2 = 0;
        int ofs2 = 1;
        if (key.compareTo(a[base + hint]) > 0) {
            int maxOfs = len - hint;
            while (ofs2 < maxOfs && key.compareTo(a[base + hint + ofs2]) > 0) {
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
            while (ofs2 < maxOfs2 && key.compareTo(a[(base + hint) - ofs2]) <= 0) {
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
            if (key.compareTo(a[base + m]) > 0) {
                lastOfs3 = m + 1;
            } else {
                ofs = m;
            }
        }
        return ofs;
    }

    private static int gallopRight(Comparable<Object> key, Object[] a, int base, int len, int hint) {
        int lastOfs;
        int ofs;
        int ofs2 = 1;
        int lastOfs2 = 0;
        if (key.compareTo(a[base + hint]) < 0) {
            int maxOfs = hint + 1;
            while (ofs2 < maxOfs && key.compareTo(a[(base + hint) - ofs2]) < 0) {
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
            while (ofs2 < maxOfs2 && key.compareTo(a[base + hint + ofs2]) >= 0) {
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
            if (key.compareTo(a[base + m]) < 0) {
                ofs = m;
            } else {
                lastOfs3 = m + 1;
            }
        }
        return ofs;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    /* JADX WARN: Code duplicated, block: B:35:0x009d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00de  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f0 A[LOOP:2: B:24:0x0070->B:65:0x00f0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00b6 A[EDGE_INSN: B:70:0x00b6->B:42:0x00b6 BREAK  A[LOOP:0: B:11:0x0034->B:64:0x00ea, LOOP_LABEL: LOOP:0: B:11:0x0034->B:64:0x00ea], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00b4 A[SYNTHETIC] */
    private void mergeLo(int base1, int len1, int base2, int len2) {
        int dest;
        int cursor2;
        int count2;
        int cursor1;
        boolean z;
        boolean z2;
        int len3 = len1;
        Object[] a = this.a;
        Object[] tmp = ensureCapacity(len3);
        System.arraycopy(a, base1, tmp, 0, len3);
        int cursor3 = 0;
        int count1 = base1 + 1;
        int cursor4 = base2 + 1;
        a[base1] = a[base2];
        int len4 = len2 - 1;
        if (len4 == 0) {
            System.arraycopy(tmp, 0, a, count1, len3);
            return;
        }
        if (len3 == 1) {
            System.arraycopy(a, cursor4, a, count1, len4);
            a[count1 + len4] = tmp[0];
            return;
        }
        int minGallop = this.minGallop;
        loop0: while (true) {
            int count3 = 0;
            int count4 = 0;
            do {
                if (((Comparable) a[cursor4]).compareTo(tmp[cursor3]) < 0) {
                    dest = count1 + 1;
                    int cursor5 = cursor4 + 1;
                    a[count1] = a[cursor4];
                    count4++;
                    len4--;
                    if (len4 == 0) {
                        cursor4 = cursor5;
                        break loop0;
                    } else {
                        count3 = 0;
                        cursor4 = cursor5;
                        count1 = dest;
                    }
                } else {
                    dest = count1 + 1;
                    int cursor6 = cursor3 + 1;
                    a[count1] = tmp[cursor3];
                    count3++;
                    len3--;
                    if (len3 == 1) {
                        cursor3 = cursor6;
                        break loop0;
                    } else {
                        count4 = 0;
                        cursor3 = cursor6;
                        count1 = dest;
                    }
                }
            } while ((count3 | count4) < minGallop);
            while (true) {
                int count5 = gallopRight((Comparable) a[cursor4], tmp, cursor3, len3, 0);
                if (count5 != 0) {
                    System.arraycopy(tmp, cursor3, a, count1, count5);
                    dest = count1 + count5;
                    cursor3 += count5;
                    len3 -= count5;
                    if (len3 <= 1) {
                        break loop0;
                    }
                    count1 = dest;
                    dest = count1 + 1;
                    cursor2 = cursor4 + 1;
                    a[count1] = a[cursor4];
                    len4--;
                    if (len4 == 0) {
                        cursor4 = cursor2;
                        break loop0;
                    }
                    count2 = gallopLeft((Comparable) tmp[cursor3], a, cursor2, len4, 0);
                    if (count2 != 0) {
                        cursor4 = cursor2;
                    } else {
                        System.arraycopy(a, cursor2, a, dest, count2);
                        dest += count2;
                        cursor4 = cursor2 + count2;
                        len4 -= count2;
                        if (len4 == 0) {
                            break loop0;
                        } else {
                            break loop0;
                        }
                    }
                    count1 = dest + 1;
                    cursor1 = cursor3 + 1;
                    a[dest] = tmp[cursor3];
                    len3--;
                    if (len3 == 1) {
                        dest = count1;
                        cursor3 = cursor1;
                        break loop0;
                    }
                    minGallop--;
                    if (count5 >= 7) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (count2 >= 7) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2 && !z) {
                        break;
                    } else {
                        cursor3 = cursor1;
                    }
                } else {
                    dest = count1 + 1;
                    cursor2 = cursor4 + 1;
                    a[count1] = a[cursor4];
                    len4--;
                    if (len4 == 0) {
                        cursor4 = cursor2;
                        break loop0;
                    }
                    count2 = gallopLeft((Comparable) tmp[cursor3], a, cursor2, len4, 0);
                    if (count2 != 0) {
                        cursor4 = cursor2;
                    } else {
                        System.arraycopy(a, cursor2, a, dest, count2);
                        dest += count2;
                        cursor4 = cursor2 + count2;
                        len4 -= count2;
                        if (len4 == 0) {
                            break loop0;
                        }
                        break loop0;
                        break loop0;
                    }
                    count1 = dest + 1;
                    cursor1 = cursor3 + 1;
                    a[dest] = tmp[cursor3];
                    len3--;
                    if (len3 == 1) {
                        dest = count1;
                        cursor3 = cursor1;
                        break loop0;
                    }
                    minGallop--;
                    if (count5 >= 7) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (count2 >= 7) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z2 && !z) {
                        break;
                    } else {
                        cursor3 = cursor1;
                    }
                }
            }
            if (minGallop < 0) {
                minGallop = 0;
            }
            minGallop += 2;
            cursor3 = cursor1;
        }
        this.minGallop = minGallop < 1 ? 1 : minGallop;
        if (len3 == 1) {
            System.arraycopy(a, cursor4, a, dest, len4);
            a[dest + len4] = tmp[cursor3];
        } else {
            if (len3 == 0) {
                throw new IllegalArgumentException("Comparison method violates its general contract!");
            }
            System.arraycopy(tmp, cursor3, a, dest, len3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:53:0x0100  */
    /* JADX WARN: Code duplicated, block: B:55:0x0108  */
    /* JADX WARN: Code duplicated, block: B:56:0x010a  */
    /* JADX WARN: Code duplicated, block: B:58:0x010e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0110  */
    /* JADX WARN: Code duplicated, block: B:65:0x0121 A[LOOP:2: B:23:0x007d->B:65:0x0121, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5 A[EDGE_INSN: B:71:0x00d5->B:41:0x00d5 BREAK  A[LOOP:0: B:10:0x0041->B:64:0x0118, LOOP_LABEL: LOOP:0: B:10:0x0041->B:64:0x0118], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00d3 A[SYNTHETIC] */
    private void mergeHi(int base1, int len1, int base2, int len2) {
        int dest;
        int cursor2;
        int count2;
        int cursor1;
        boolean z;
        boolean z2;
        int len3 = len2;
        Object[] a = this.a;
        Object[] tmp = ensureCapacity(len3);
        System.arraycopy(a, base2, tmp, 0, len3);
        int cursor3 = 1;
        int cursor4 = (base1 + len1) - 1;
        int cursor5 = len3 - 1;
        int dest2 = (base2 + len3) - 1;
        int count3 = dest2 - 1;
        int cursor6 = cursor4 - 1;
        a[dest2] = a[cursor4];
        int len4 = len1 - 1;
        if (len4 == 0) {
            System.arraycopy(tmp, 0, a, count3 - (len3 - 1), len3);
            return;
        }
        if (len3 == 1) {
            int dest3 = count3 - len4;
            System.arraycopy(a, (cursor6 - len4) + 1, a, dest3 + 1, len4);
            a[dest3] = tmp[cursor5];
            return;
        }
        int minGallop = this.minGallop;
        loop0: while (true) {
            int count1 = 0;
            int count4 = 0;
            do {
                if (((Comparable) tmp[cursor5]).compareTo(a[cursor6]) < 0) {
                    dest = count3 - 1;
                    int cursor7 = cursor6 - 1;
                    a[count3] = a[cursor6];
                    count1++;
                    len4--;
                    if (len4 == 0) {
                        cursor6 = cursor7;
                        break loop0;
                    } else {
                        count4 = 0;
                        cursor6 = cursor7;
                        count3 = dest;
                    }
                } else {
                    dest = count3 - 1;
                    int cursor8 = cursor5 - 1;
                    a[count3] = tmp[cursor5];
                    count4++;
                    len3--;
                    if (len3 == cursor3) {
                        cursor5 = cursor8;
                        break loop0;
                    } else {
                        count1 = 0;
                        cursor5 = cursor8;
                        count3 = dest;
                    }
                }
            } while ((count1 | count4) < minGallop);
            while (true) {
                int count5 = len4 - gallopRight((Comparable) tmp[cursor5], a, base1, len4, len4 - 1);
                if (count5 != 0) {
                    dest = count3 - count5;
                    cursor6 -= count5;
                    len4 -= count5;
                    System.arraycopy(a, cursor6 + 1, a, dest + 1, count5);
                    if (len4 == 0) {
                        break loop0;
                    }
                    count3 = dest;
                    dest = count3 - 1;
                    cursor2 = cursor5 - 1;
                    a[count3] = tmp[cursor5];
                    len3--;
                    if (len3 == cursor3) {
                        cursor5 = cursor2;
                        break loop0;
                    }
                    count2 = len3 - gallopLeft((Comparable) a[cursor6], tmp, 0, len3, len3 - 1);
                    if (count2 != 0) {
                        cursor5 = cursor2;
                    } else {
                        dest -= count2;
                        cursor5 = cursor2 - count2;
                        len3 -= count2;
                        System.arraycopy(tmp, cursor5 + 1, a, dest + 1, count2);
                        if (len3 <= 1) {
                            break loop0;
                        } else {
                            break loop0;
                        }
                    }
                    count3 = dest - 1;
                    cursor1 = cursor6 - 1;
                    a[dest] = a[cursor6];
                    len4--;
                    if (len4 == 0) {
                        cursor6 = cursor1;
                        dest = count3;
                        break loop0;
                    }
                    minGallop--;
                    if (count5 >= 7) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (count2 >= 7) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 && !z) {
                        break;
                    }
                    cursor6 = cursor1;
                    cursor3 = 1;
                } else {
                    dest = count3 - 1;
                    cursor2 = cursor5 - 1;
                    a[count3] = tmp[cursor5];
                    len3--;
                    if (len3 == cursor3) {
                        cursor5 = cursor2;
                        break loop0;
                    }
                    count2 = len3 - gallopLeft((Comparable) a[cursor6], tmp, 0, len3, len3 - 1);
                    if (count2 != 0) {
                        cursor5 = cursor2;
                    } else {
                        dest -= count2;
                        cursor5 = cursor2 - count2;
                        len3 -= count2;
                        System.arraycopy(tmp, cursor5 + 1, a, dest + 1, count2);
                        if (len3 <= 1) {
                            break loop0;
                        }
                        break loop0;
                        break loop0;
                    }
                    count3 = dest - 1;
                    cursor1 = cursor6 - 1;
                    a[dest] = a[cursor6];
                    len4--;
                    if (len4 == 0) {
                        cursor6 = cursor1;
                        dest = count3;
                        break loop0;
                    }
                    minGallop--;
                    if (count5 >= 7) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (count2 >= 7) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 && !z) {
                        break;
                    }
                    cursor6 = cursor1;
                    cursor3 = 1;
                }
            }
            if (minGallop < 0) {
                minGallop = 0;
            }
            minGallop += 2;
            cursor6 = cursor1;
            cursor3 = 1;
        }
        this.minGallop = minGallop < 1 ? 1 : minGallop;
        if (len3 == 1) {
            int dest4 = dest - len4;
            System.arraycopy(a, (cursor6 - len4) + 1, a, dest4 + 1, len4);
            a[dest4] = tmp[cursor5];
        } else {
            if (len3 == 0) {
                throw new IllegalArgumentException("Comparison method violates its general contract!");
            }
            System.arraycopy(tmp, 0, a, dest - (len3 - 1), len3);
        }
    }

    private Object[] ensureCapacity(int minCapacity) {
        int newSize;
        if (this.tmp.length < minCapacity) {
            int newSize2 = minCapacity | (minCapacity >> 1);
            int newSize3 = newSize2 | (newSize2 >> 2);
            int newSize4 = newSize3 | (newSize3 >> 4);
            int newSize5 = newSize4 | (newSize4 >> 8);
            int newSize6 = (newSize5 | (newSize5 >> 16)) + 1;
            if (newSize6 < 0) {
                newSize = minCapacity;
            } else {
                newSize = Math.min(newSize6, this.a.length >>> 1);
            }
            Object[] newArray = new Object[newSize];
            this.tmp = newArray;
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
