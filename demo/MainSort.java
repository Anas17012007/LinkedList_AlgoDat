import anaslib.linkedlist.DoublyLinkedList;
import anaslib.sorting.BubbleSort;
import anaslib.sorting.InsertionSort;
import anaslib.sorting.MergeSort;
import anaslib.sorting.QuickSort;
import anaslib.sorting.SelectionSort;
import anaslib.sorting.ShellSort;

import java.util.Arrays;

public class MainSort {
    public static void main(String[] args) {
        int[] skor = {78, 42, 95, 19, 63, 42, 88, 7};
        System.out.println("Skor awal (int[]) : " + Arrays.toString(skor));
        testAscending(skor);

        int[] desc = skor.clone();
        QuickSort.sortDescending(desc);
        System.out.println("QuickSort desc    : " + Arrays.toString(desc));

        double[] ipk = {3.45, 2.90, 3.98, 3.15, 3.70};
        MergeSort.sort(ipk);
        System.out.println("\nIPK urut (double[]): " + Arrays.toString(ipk));

        String[] kota = {"Surabaya", "Bandung", "Medan", "Denpasar", "Aceh"};
        ShellSort.sort(kota);
        System.out.println("Kota urut (String[]): " + Arrays.toString(kota));

        DoublyLinkedList<Integer> daftarAngka = new DoublyLinkedList<>();
        for (int n : skor) {
            daftarAngka.append(n);
        }
        System.out.println("\nDoublyLinkedList awal: " + daftarAngka);
        testLinkedListSort(daftarAngka);

        int[] kosong = {};
        int[] tunggal = {100};
        BubbleSort.sort(kosong);
        InsertionSort.sort(tunggal);
        MergeSort.sort((int[]) null);
        System.out.println("\nEdge cases OK -> kosong=" + Arrays.toString(kosong)
                + ", tunggal=" + Arrays.toString(tunggal));
    }

    private static void testAscending(int[] source) {
        int[] a = source.clone();
        BubbleSort.sort(a);
        System.out.println("  BubbleSort      : " + Arrays.toString(a));

        a = source.clone();
        SelectionSort.sort(a);
        System.out.println("  SelectionSort   : " + Arrays.toString(a));

        a = source.clone();
        InsertionSort.sort(a);
        System.out.println("  InsertionSort   : " + Arrays.toString(a));

        a = source.clone();
        ShellSort.sort(a);
        System.out.println("  ShellSort       : " + Arrays.toString(a));

        a = source.clone();
        MergeSort.sort(a);
        System.out.println("  MergeSort       : " + Arrays.toString(a));

        a = source.clone();
        QuickSort.sort(a);
        System.out.println("  QuickSort       : " + Arrays.toString(a));
    }

    private static void testLinkedListSort(DoublyLinkedList<Integer> source) {
        DoublyLinkedList<Integer> copy = source.copy();
        BubbleSort.sort(copy);
        System.out.println("  List Bubble     : " + copy);

        copy = source.copy();
        SelectionSort.sort(copy);
        System.out.println("  List Selection  : " + copy);

        copy = source.copy();
        InsertionSort.sort(copy);
        System.out.println("  List Insertion  : " + copy);

        copy = source.copy();
        ShellSort.sort(copy);
        System.out.println("  List Shell      : " + copy);

        copy = source.copy();
        MergeSort.sort(copy);
        System.out.println("  List Merge      : " + copy);

        copy = source.copy();
        QuickSort.sort(copy);
        System.out.println("  List Quick      : " + copy);
    }
}
