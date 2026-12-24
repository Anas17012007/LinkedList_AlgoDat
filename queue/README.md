# Package `anaslib.queue`

Implementasi **Queue (FIFO)** generik (`AnasQueue<T>`) berbasis komposisi `DoublyLinkedList<T>` dari `anaslib.linkedlist`. Digunakan langsung oleh `BinarySearchTree` (`levelOrder`) dan `WeightedGraph` (`bfs`).

## Isi Package
- `AnasQueue.java` — Struktur data antrean FIFO dengan operasi ujung $O(1)$.
- `QueueUnderflowException.java` — Exception khusus saat `dequeue()`, `peekFront()`, atau `peekRear()` dipanggil pada antrean kosong.

## Ringkasan API

| Method | Fungsi | Kompleksitas |
|---|---|---|
| `enqueue(T item)` | Masukkan elemen ke belakang antrean | $O(1)$ |
| `dequeue()` | Keluarkan elemen terdepan | $O(1)$ |
| `peekFront()` | Lihat elemen terdepan | $O(1)$ |
| `peekRear()` | Lihat elemen paling belakang | $O(1)$ |
| `size()` / `isEmpty()` / `clear()` | Status dan pengosongan antrean | $O(1)$ |
| `toString()` | Tampilan `FRONT [ ... ] REAR` | $O(n)$ |

## Demo
Lihat `../demo/MainQueue.java`.
