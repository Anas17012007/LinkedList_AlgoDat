# Package `anaslib.linkedlist`

Implementasi **Doubly Linked List** generik (`DoublyLinkedList<T>`) dengan pointer dua arah (`prev` dan `next`), berfungsi sebagai fondasi bagi modul `stack`, `queue`, dan `sorting`.

## Desain Internal
- Node disimpan sebagai `private static class Node<T>` berisi `item`, `prev`, dan `next`.
- Menyimpan referensi `head`, `tail`, dan `count` sehingga operasi di awal maupun akhir list berlangsung dalam $O(1)$.
- Pencarian indeks (`locate(index)`) otomatis dimulai dari `head` jika `index < count / 2` dan dari `tail` jika lebih dekat ke ujung belakang.

## Ringkasan API

| Method | Fungsi | Kompleksitas |
|---|---|---|
| `append(T item)` | Tambah elemen di akhir | $O(1)$ |
| `prepend(T item)` | Tambah elemen di awal | $O(1)$ |
| `insertAt(int index, T item)` | Sisipkan pada indeks tertentu | $O(n)$ |
| `get(int index)` / `set(int index, T item)` | Baca / ubah elemen di indeks | $O(n)$ |
| `first()` / `last()` | Ambil elemen pertama / terakhir | $O(1)$ |
| `removeFirst()` / `removeLast()` | Hapus dan kembalikan elemen ujung | $O(1)$ |
| `removeAt(int index)` / `removeValue(T item)` | Hapus berdasarkan posisi / nilai | $O(n)$ |
| `reverse()` | Membalik urutan list secara in-place | $O(n)$ |
| `contains(T item)` / `indexOf(T item)` | Pencarian elemen | $O(n)$ |
| `copy()` / `toArray()` | Duplikasi list / konversi ke `Object[]` | $O(n)$ |
| `size()` / `isEmpty()` / `clear()` | Status dan pengosongan list | $O(1)$ |
| `toString()` / `toReverseString()` | Format maju dan mundur | $O(n)$ |

## Demo
Lihat `../demo/MainLinkedList.java`.
