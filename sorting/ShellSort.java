package anaslib.sorting;

import anaslib.linkedlist.DoublyLinkedList;

public class ShellSort {

    private ShellSort() {
    }

    public static void sort(int[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        int n = data.length;
        int gap = knuthInitialGap(n);
        while (gap > 0) {
            for (int i = gap; i < n; i++) {
                int current = data[i];
                int j = i;
                while (j >= gap && data[j - gap] > current) {
                    data[j] = data[j - gap];
                    j -= gap;
                }
                data[j] = current;
            }
            gap /= 3;
        }
    }

    public static void sortDescending(int[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        int n = data.length;
        int gap = knuthInitialGap(n);
        while (gap > 0) {
            for (int i = gap; i < n; i++) {
                int current = data[i];
                int j = i;
                while (j >= gap && data[j - gap] < current) {
                    data[j] = data[j - gap];
                    j -= gap;
                }
                data[j] = current;
            }
            gap /= 3;
        }
    }

    public static void sort(double[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        int n = data.length;
        int gap = knuthInitialGap(n);
        while (gap > 0) {
            for (int i = gap; i < n; i++) {
                double current = data[i];
                int j = i;
                while (j >= gap && data[j - gap] > current) {
                    data[j] = data[j - gap];
                    j -= gap;
                }
                data[j] = current;
            }
            gap /= 3;
        }
    }

    public static <T extends Comparable<T>> void sort(T[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        int n = data.length;
        int gap = knuthInitialGap(n);
        while (gap > 0) {
            for (int i = gap; i < n; i++) {
                T current = data[i];
                int j = i;
                while (j >= gap && data[j - gap].compareTo(current) > 0) {
                    data[j] = data[j - gap];
                    j -= gap;
                }
                data[j] = current;
            }
            gap /= 3;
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

    private static int knuthInitialGap(int n) {
        int h = 1;
        while (h < n / 3) {
            h = 3 * h + 1;
        }
        return h;
    }
}
