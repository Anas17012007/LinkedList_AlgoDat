package anaslib.sorting;

import anaslib.linkedlist.DoublyLinkedList;

public class InsertionSort {

    private InsertionSort() {
    }

    public static void sort(int[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        for (int i = 1; i < data.length; i++) {
            int current = data[i];
            int j = i - 1;
            while (j >= 0 && data[j] > current) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = current;
        }
    }

    public static void sortDescending(int[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        for (int i = 1; i < data.length; i++) {
            int current = data[i];
            int j = i - 1;
            while (j >= 0 && data[j] < current) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = current;
        }
    }

    public static void sort(double[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        for (int i = 1; i < data.length; i++) {
            double current = data[i];
            int j = i - 1;
            while (j >= 0 && data[j] > current) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = current;
        }
    }

    public static <T extends Comparable<T>> void sort(T[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        for (int i = 1; i < data.length; i++) {
            T current = data[i];
            int j = i - 1;
            while (j >= 0 && data[j].compareTo(current) > 0) {
                data[j + 1] = data[j];
                j--;
            }
            data[j + 1] = current;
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
