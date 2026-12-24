package anaslib.sorting;

import anaslib.linkedlist.DoublyLinkedList;

public class MergeSort {

    private MergeSort() {
    }

    public static void sort(int[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        int[] aux = new int[data.length];
        mergeSortInt(data, aux, 0, data.length - 1, true);
    }

    public static void sortDescending(int[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        int[] aux = new int[data.length];
        mergeSortInt(data, aux, 0, data.length - 1, false);
    }

    private static void mergeSortInt(int[] data, int[] aux, int lo, int hi, boolean asc) {
        if (lo >= hi) {
            return;
        }
        int mid = lo + ((hi - lo) >>> 1);
        mergeSortInt(data, aux, lo, mid, asc);
        mergeSortInt(data, aux, mid + 1, hi, asc);
        for (int k = lo; k <= hi; k++) {
            aux[k] = data[k];
        }
        int left = lo;
        int right = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (left > mid) {
                data[k] = aux[right++];
            } else if (right > hi) {
                data[k] = aux[left++];
            } else if (asc ? aux[left] <= aux[right] : aux[left] >= aux[right]) {
                data[k] = aux[left++];
            } else {
                data[k] = aux[right++];
            }
        }
    }

    public static void sort(double[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        double[] aux = new double[data.length];
        mergeSortDouble(data, aux, 0, data.length - 1);
    }

    private static void mergeSortDouble(double[] data, double[] aux, int lo, int hi) {
        if (lo >= hi) {
            return;
        }
        int mid = lo + ((hi - lo) >>> 1);
        mergeSortDouble(data, aux, lo, mid);
        mergeSortDouble(data, aux, mid + 1, hi);
        for (int k = lo; k <= hi; k++) {
            aux[k] = data[k];
        }
        int left = lo;
        int right = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (left > mid) {
                data[k] = aux[right++];
            } else if (right > hi) {
                data[k] = aux[left++];
            } else if (aux[left] <= aux[right]) {
                data[k] = aux[left++];
            } else {
                data[k] = aux[right++];
            }
        }
    }

    @SuppressWarnings("unchecked")
    public static <T extends Comparable<T>> void sort(T[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        T[] aux = (T[]) new Comparable<?>[data.length];
        mergeSortGeneric(data, aux, 0, data.length - 1);
    }

    private static <T extends Comparable<T>> void mergeSortGeneric(T[] data, T[] aux, int lo, int hi) {
        if (lo >= hi) {
            return;
        }
        int mid = lo + ((hi - lo) >>> 1);
        mergeSortGeneric(data, aux, lo, mid);
        mergeSortGeneric(data, aux, mid + 1, hi);
        for (int k = lo; k <= hi; k++) {
            aux[k] = data[k];
        }
        int left = lo;
        int right = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (left > mid) {
                data[k] = aux[right++];
            } else if (right > hi) {
                data[k] = aux[left++];
            } else if (aux[left].compareTo(aux[right]) <= 0) {
                data[k] = aux[left++];
            } else {
                data[k] = aux[right++];
            }
        }
    }

    @SuppressWarnings("unchecked")
    public static <T extends Comparable<T>> void sort(DoublyLinkedList<T> list) {
        if (list == null || list.size() < 2) {
            return;
        }
        Object[] raw = list.toArray();
        T[] buffer = (T[]) new Comparable<?>[raw.length];
        for (int i = 0; i < raw.length; i++) {
            buffer[i] = (T) raw[i];
        }
        sort(buffer);
        list.clear();
        for (T item : buffer) {
            list.append(item);
        }
    }
}
