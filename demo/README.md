# Package `demo`

Berisi 6 program demonstrasi mandiri yang menguji seluruh fitur, edge case, serta integrasi lintas modul pada `AnasLibrary`.

## Daftar Demo

| File | Modul yang Diuji | Skenario |
|---|---|---|
| `MainLinkedList.java` | `anaslib.linkedlist` | Playlist lagu: sisip, ubah, balik urutan (`reverse`), hapus dua ujung, `copy`, exception |
| `MainStack.java` | `anaslib.stack` | Riwayat undo, `StackUnderflowException`, konversi infix ke postfix, evaluasi postfix |
| `MainQueue.java` | `anaslib.queue` | Antrean pasien klinik, `peekFront`/`peekRear`, `QueueUnderflowException`, pemakaian ulang |
| `MainSort.java` | `anaslib.sorting` + `DoublyLinkedList` | 6 algoritma sort pada `int[]` (asc/desc), `double[]`, `String[]`, `DoublyLinkedList<Integer>`, dan edge case |
| `MainTree.java` | `anaslib.tree` + `AnasQueue` | BST angka & string, 4 traversal, `min`/`max`, penolakan duplikat, hapus daun & root |
| `MainGraph.java` | `anaslib.graph` + `Queue`/`Stack`/`MergeSort` | Jaringan kota Indonesia (BFS, DFS iteratif, Dijkstra, Prim, Kruskal, graf terputus, hapus sisi, dan directed graph) |

## Menjalankan Seluruh Demo

Dari folder root repository:

```powershell
# 1. Compile seluruh library dan kemas menjadi AnasLibrary.jar
javac -d build\lib linkedlist\*.java stack\*.java queue\*.java sorting\*.java tree\*.java graph\*.java
jar cf AnasLibrary.jar -C build\lib .

# 2. Compile seluruh demo
javac -cp AnasLibrary.jar -d build\demo demo\*.java

# 3. Jalankan tiap demo
java -cp "AnasLibrary.jar;build\demo" MainLinkedList
java -cp "AnasLibrary.jar;build\demo" MainStack
java -cp "AnasLibrary.jar;build\demo" MainQueue
java -cp "AnasLibrary.jar;build\demo" MainSort
java -cp "AnasLibrary.jar;build\demo" MainTree
java -cp "AnasLibrary.jar;build\demo" MainGraph
```
