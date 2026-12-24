# Package `anaslib.sorting`

Kumpulan 6 algoritma pengurutan klasik dengan dukungan tipe lengkap: `int[]` (ascending & descending), `double[]`, array generic `T[]` (`Comparable<T>`), serta `DoublyLinkedList<T>` dari `anaslib.linkedlist`.

## Daftar Algoritma & Varian Implementasi

| Class | Varian Implementasi | Waktu (Terburuk) | Ruang Tambahan |
|---|---|---|---|
| `BubbleSort` | Boundary tracking (`lastSwap`) untuk mempercepat penghentian | $O(n^2)$ | $O(1)$ |
| `SelectionSort` | Pemilihan elemen minimum/maksimum per iterasi | $O(n^2)$ | $O(1)$ |
| `InsertionSort` | Pergeseran langsung pada subarray terurut | $O(n^2)$ | $O(1)$ |
| `ShellSort` | Deret gap Knuth ($h = 3h + 1$) | $O(n^{3/2})$ | $O(1)$ |
| `MergeSort` | Top-down dengan satu buffer tambahan (`aux`) yang dipakai ulang | $O(n \log n)$ | $O(n)$ |
| `QuickSort` | Partisi Hoare dengan pivot elemen tengah + tail-call elimination | $O(n^2)$ ($O(n \log n)$ rata-rata) | $O(\log n)$ |

## Overload Method di Setiap Class
- `sort(int[] data)`
- `sortDescending(int[] data)`
- `sort(double[] data)`
- `<T extends Comparable<T>> sort(T[] data)`
- `<T extends Comparable<T>> sort(DoublyLinkedList<T> list)`

`MergeSort.sort(T[])` juga digunakan langsung di dalam `anaslib.graph.WeightedGraph.kruskal()` untuk mengurutkan sisi graf dalam $O(E \log E)$.

## Demo
Lihat `../demo/MainSort.java`.
