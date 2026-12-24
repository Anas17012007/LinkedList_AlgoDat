# Package `anaslib.stack`

Implementasi **Stack (LIFO)** generik (`AnasStack<T>`) yang memanfaatkan `DoublyLinkedList<T>` dari `anaslib.linkedlist`, dilengkapi utilitas konversi ekspresi **Infix ke Postfix** dan evaluasi postfix.

## Isi Package
- `AnasStack.java` — Struktur data LIFO berbasis komposisi `DoublyLinkedList<T>` + utilitas ekspresi aritmetika.
- `StackUnderflowException.java` — Exception khusus saat `pop()` atau `peek()` dipanggil pada stack kosong.

## Ringkasan API

| Method | Fungsi | Kompleksitas |
|---|---|---|
| `push(T item)` | Tambah elemen ke puncak stack | $O(1)$ |
| `pop()` | Ambil dan hapus elemen puncak | $O(1)$ |
| `peek()` | Lihat elemen puncak tanpa menghapus | $O(1)$ |
| `size()` / `isEmpty()` / `clear()` | Informasi dan reset stack | $O(1)$ |
| `toString()` | Tampilan `TOP [ ... ] BOTTOM` | $O(n)$ |
| `AnasStack.infixToPostfix(String expr)` | Konversi ekspresi infix ke postfix (mendukung `+`, `-`, `*`, `/`, `^`, tanda kurung) | $O(n)$ |
| `AnasStack.evaluatePostfix(String postfix)` | Evaluasi ekspresi postfix numerik satu digit | $O(n)$ |

## Demo
Lihat `../demo/MainStack.java`.
