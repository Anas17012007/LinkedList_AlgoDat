# Package `anaslib.tree`

Implementasi **Binary Search Tree (BST)** generik (`BinarySearchTree<T extends Comparable<T>>`) yang menjaga urutan elemen secara otomatis dan mendukung operasi hapus untuk seluruh kasus node.

## Desain Internal
- Node disimpan sebagai `private static class TreeNode<T>` berisi `key`, `left`, dan `right`.
- Key duplikat ditolak (`insert` mengembalikan `false`), sedangkan key `null` melempar `IllegalArgumentException`.
- Penghapusan (`remove`) menangani 3 kondisi: node daun, node dengan 1 anak, dan node dengan 2 anak (mengganti key dengan *inorder successor*).
- Traversal `levelOrder()` memakai `AnasQueue` dari `anaslib.queue`.

## Ringkasan API

| Method | Fungsi | Kompleksitas (Rata-rata / Terburuk) |
|---|---|---|
| `insert(T key)` | Tambah elemen sesuai aturan BST | $O(\log n)$ / $O(n)$ |
| `contains(T key)` | Cek keberadaan key | $O(\log n)$ / $O(n)$ |
| `remove(T key)` | Hapus elemen dari BST | $O(\log n)$ / $O(n)$ |
| `min()` / `max()` | Ambil nilai terkecil / terbesar | $O(\log n)$ / $O(n)$ |
| `preorder()` / `inorder()` / `postorder()` / `levelOrder()` | 4 mode traversal | $O(n)$ |
| `height()` / `leafCount()` | Tinggi pohon dan jumlah daun | $O(n)$ |
| `size()` / `isEmpty()` / `clear()` | Status dan reset pohon | $O(1)$ |

## Demo
Lihat `../demo/MainTree.java`.
