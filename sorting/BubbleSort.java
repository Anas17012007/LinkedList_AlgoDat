package anaslib.sorting;

import anaslib.linkedlist.DoublyLinkedList;

public class BubbleSort {

    private BubbleSort() {
    }

    public static void sort(int[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        int limit = data.length - 1;
        while (limit > 0) {
            int lastSwap = 0;
            for (int i = 0; i < limit; i++) {
                if (data[i] > data[i + 1]) {
                    int tmp = data[i];
                    data[i] = data[i + 1];
                    data[i + 1] = tmp;
                    lastSwap = i;
                }
            }
            limit = lastSwap;
        }
    }

    public static void sortDescending(int[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        int limit = data.length - 1;
        while (limit > 0) {
            int lastSwap = 0;
            for (int i = 0; i < limit; i++) {
                if (data[i] < data[i + 1]) {
                    int tmp = data[i];
                    data[i] = data[i + 1];
                    data[i + 1] = tmp;
                    lastSwap = i;
                }
            }
            limit = lastSwap;
        }
    }

    public static void sort(double[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        int limit = data.length - 1;
        while (limit > 0) {
            int lastSwap = 0;
            for (int i = 0; i < limit; i++) {
                if (data[i] > data[i + 1]) {
                    double tmp = data[i];
                    data[i] = data[i + 1];
                    data[i + 1] = tmp;
                    lastSwap = i;
                }
            }
            limit = lastSwap;
        }
    }

    public static <T extends Comparable<T>> void sort(T[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        int limit = data.length - 1;
        while (limit > 0) {
            int lastSwap = 0;
            for (int i = 0; i < limit; i++) {
                if (data[i].compareTo(data[i + 1]) > 0) {
                    T tmp = data[i];
                    data[i] = data[i + 1];
                    data[i + 1] = tmp;
                    lastSwap = i;
                }
            }
            limit = lastSwap;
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
