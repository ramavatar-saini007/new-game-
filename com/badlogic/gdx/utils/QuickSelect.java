package com.badlogic.gdx.utils;

import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public class QuickSelect<T> {
    private T[] array;
    private Comparator<? super T> comp;

    /* JADX WARN: Multi-variable type inference failed */
    public int select(T[] items, Comparator<T> comparator, int n, int size) {
        this.array = items;
        this.comp = comparator;
        return recursiveSelect(0, size - 1, n);
    }

    private int partition(int i, int i2, int i3) {
        T t = this.array[i3];
        swap(i2, i3);
        int i4 = i;
        for (int i5 = i; i5 < i2; i5++) {
            if (this.comp.compare(this.array[i5], t) == -1) {
                swap(i4, i5);
                i4++;
            }
        }
        swap(i2, i4);
        return i4;
    }

    private int recursiveSelect(int left, int right, int k) {
        if (left == right) {
            return left;
        }
        int pivotIndex = medianOfThreePivot(left, right);
        int pivotNewIndex = partition(left, right, pivotIndex);
        int pivotDist = (pivotNewIndex - left) + 1;
        if (pivotDist == k) {
            return pivotNewIndex;
        }
        if (k < pivotDist) {
            int result = recursiveSelect(left, pivotNewIndex - 1, k);
            return result;
        }
        int result2 = pivotNewIndex + 1;
        return recursiveSelect(result2, right, k - pivotDist);
    }

    private int medianOfThreePivot(int leftIdx, int rightIdx) {
        T left = this.array[leftIdx];
        int midIdx = (leftIdx + rightIdx) / 2;
        T mid = this.array[midIdx];
        T right = this.array[rightIdx];
        if (this.comp.compare(left, mid) > 0) {
            if (this.comp.compare(mid, right) > 0) {
                return midIdx;
            }
            if (this.comp.compare(left, right) > 0) {
                return rightIdx;
            }
            return leftIdx;
        }
        if (this.comp.compare(left, right) > 0) {
            return leftIdx;
        }
        if (this.comp.compare(mid, right) > 0) {
            return rightIdx;
        }
        return midIdx;
    }

    private void swap(int left, int right) {
        T tmp = this.array[left];
        this.array[left] = this.array[right];
        this.array[right] = tmp;
    }
}
