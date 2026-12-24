package anaslib.sorting;

import anaslib.linkedlist.DoublyLinkedList;

public class QuickSort {

    private QuickSort() {
    }

    public static void sort(int[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        hoareSortInt(data, 0, data.length - 1, true);
    }

    public static void sortDescending(int[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        hoareSortInt(data, 0, data.length - 1, false);
    }

    private static void hoareSortInt(int[] data, int lo, int hi, boolean asc) {
        while (lo < hi) {
            int split = hoarePartitionInt(data, lo, hi, asc);
            if (split - lo < hi - split) {
                hoareSortInt(data, lo, split, asc);
                lo = split + 1;
            } else {
                hoareSortInt(data, split + 1, hi, asc);
                hi = split;
            }
        }
    }

    private static int hoarePartitionInt(int[] data, int lo, int hi, boolean asc) {
        int pivot = data[lo + ((hi - lo) >>> 1)];
        int i = lo - 1;
        int j = hi + 1;
        while (true) {
            do {
                i++;
            } while (asc ? data[i] < pivot : data[i] > pivot);
            do {
                j--;
            } while (asc ? data[j] > pivot : data[j] < pivot);
            if (i >= j) {
                return j;
            }
            int tmp = data[i];
            data[i] = data[j];
            data[j] = tmp;
        }
    }

    public static void sort(double[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        hoareSortDouble(data, 0, data.length - 1);
    }

    private static void hoareSortDouble(double[] data, int lo, int hi) {
        while (lo < hi) {
            int split = hoarePartitionDouble(data, lo, hi);
            if (split - lo < hi - split) {
                hoareSortDouble(data, lo, split);
                lo = split + 1;
            } else {
                hoareSortDouble(data, split + 1, hi);
                hi = split;
            }
        }
    }

    private static int hoarePartitionDouble(double[] data, int lo, int hi) {
        double pivot = data[lo + ((hi - lo) >>> 1)];
        int i = lo - 1;
        int j = hi + 1;
        while (true) {
            do {
                i++;
            } while (data[i] < pivot);
            do {
                j--;
            } while (data[j] > pivot);
            if (i >= j) {
                return j;
            }
            double tmp = data[i];
            data[i] = data[j];
            data[j] = tmp;
        }
    }

    public static <T extends Comparable<T>> void sort(T[] data) {
        if (data == null || data.length < 2) {
            return;
        }
        hoareSortGeneric(data, 0, data.length - 1);
    }

    private static <T extends Comparable<T>> void hoareSortGeneric(T[] data, int lo, int hi) {
        while (lo < hi) {
            int split = hoarePartitionGeneric(data, lo, hi);
            if (split - lo < hi - split) {
                hoareSortGeneric(data, lo, split);
                lo = split + 1;
            } else {
                hoareSortGeneric(data, split + 1, hi);
                hi = split;
            }
        }
    }

    private static <T extends Comparable<T>> int hoarePartitionGeneric(T[] data, int lo, int hi) {
        T pivot = data[lo + ((hi - lo) >>> 1)];
        int i = lo - 1;
        int j = hi + 1;
        while (true) {
            do {
                i++;
            } while (data[i].compareTo(pivot) < 0);
            do {
                j--;
            } while (data[j].compareTo(pivot) > 0);
            if (i >= j) {
                return j;
            }
            T tmp = data[i];
            data[i] = data[j];
            data[j] = tmp;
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
