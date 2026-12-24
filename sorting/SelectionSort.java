package anaslib.sorting;

import anaslib.linkedlist.DoublyLinkedList;

public class SelectionSort {

    private SelectionSort() {
    }

    public static void sort(int[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        for (int pos = 0; pos < data.length - 1; pos++) {
            int best = pos;
            for (int scan = pos + 1; scan < data.length; scan++) {
                if (data[scan] < data[best]) {
                    best = scan;
                }
            }
            if (best != pos) {
                int tmp = data[pos];
                data[pos] = data[best];
                data[best] = tmp;
            }
        }
    }

    public static void sortDescending(int[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        for (int pos = 0; pos < data.length - 1; pos++) {
            int best = pos;
            for (int scan = pos + 1; scan < data.length; scan++) {
                if (data[scan] > data[best]) {
                    best = scan;
                }
            }
            if (best != pos) {
                int tmp = data[pos];
                data[pos] = data[best];
                data[best] = tmp;
            }
        }
    }

    public static void sort(double[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        for (int pos = 0; pos < data.length - 1; pos++) {
            int best = pos;
            for (int scan = pos + 1; scan < data.length; scan++) {
                if (data[scan] < data[best]) {
                    best = scan;
                }
            }
            if (best != pos) {
                double tmp = data[pos];
                data[pos] = data[best];
                data[best] = tmp;
            }
        }
    }

    public static <T extends Comparable<T>> void sort(T[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        for (int pos = 0; pos < data.length - 1; pos++) {
            int best = pos;
            for (int scan = pos + 1; scan < data.length; scan++) {
                if (data[scan].compareTo(data[best]) < 0) {
                    best = scan;
                }
            }
            if (best != pos) {
                T tmp = data[pos];
                data[pos] = data[best];
                data[best] = tmp;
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
