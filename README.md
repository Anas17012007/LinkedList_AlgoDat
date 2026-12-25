# AnasLibrary

Library Java mandiri (*zero external dependencies*, tanpa koleksi `java.util`) untuk Tugas Akhir mata kuliah **Algoritma dan Struktur Data (AlgoDat)**.

Seluruh modul dirancang saling terintegrasi melalui arsitektur berlapis di bawah namespace `anaslib.*`, terenkapsulasi penuh, dan siap dikemas menjadi file `.jar` (`AnasLibrary.jar`) untuk dipakai ulang di proyek Java lain.

---

## Arsitektur & Integrasi Antar Package

Berbeda dari kumpulan file terpisah, setiap modul di `AnasLibrary` saling memanfaatkan satu sama lain:

```text
                anaslib.linkedlist (DoublyLinkedList<T>)
                   ▲               ▲                ▲
                   │ komposisi     │ komposisi      │ sort(list)
                   │               │                │
       anaslib.stack          anaslib.queue     anaslib.sorting
       (AnasStack<T>)         (AnasQueue<T>)    (6 algoritma sort)
             ▲                      ▲  ▲                ▲
             │ DFS & shortestPath   │  │ levelOrder     │ Kruskal O(E log E)
             │                      │  └──────────┐     │
             └──────────────┐       │             │     │
                            │       │      anaslib.tree │
                            │       │   (BinarySearchTree)
                         anaslib.graph (WeightedGraph<T>)
```

- **`anaslib.stack.AnasStack<T>`** dan **`anaslib.queue.AnasQueue<T>`** dibangun melalui komposisi `DoublyLinkedList<T>` sehingga semua operasi ujung berjalan dalam $O(1)$.
- **`anaslib.sorting.*`** meng-`import DoublyLinkedList` sehingga 6 algoritma sorting bisa mengurutkan `int[]`, `double[]`, array generic `T[]`, **sekaligus** `DoublyLinkedList<T>`.
- **`anaslib.tree.BinarySearchTree<T>`** memakai `AnasQueue` untuk traversal `levelOrder()`.
- **`anaslib.graph.WeightedGraph<T>`** berbasis *dynamic adjacency matrix*, mendukung graf berarah maupun tak berarah, memakai `AnasQueue` untuk **BFS**, `AnasStack` untuk **DFS iteratif** dan rekonstruksi jalur **Dijkstra**, serta `MergeSort` untuk mengurutkan sisi pada **Kruskal $O(E \log E)$**.

---

## Peta Modul

| Package | Class Utama | Fitur Kunci |
|---|---|---|
| `anaslib.linkedlist` | `DoublyLinkedList<T>` | Pointer dua arah (`prev`/`next`), akses dua sisi, `reverse`, `copy`, `toArray`, `toReverseString` |
| `anaslib.stack` | `AnasStack<T>`, `StackUnderflowException` | LIFO berbasis `DoublyLinkedList`, ditambah `infixToPostfix` dan `evaluatePostfix` |
| `anaslib.queue` | `AnasQueue<T>`, `QueueUnderflowException` | FIFO berbasis `DoublyLinkedList`, `enqueue`, `dequeue`, `peekFront`, `peekRear` |
| `anaslib.sorting` | `BubbleSort`, `SelectionSort`, `InsertionSort`, `ShellSort`, `MergeSort`, `QuickSort` | Ascending & descending (`int[]`), `double[]`, generic `T[]`, dan `DoublyLinkedList<T>`; Knuth gap untuk ShellSort, shared buffer untuk MergeSort, Hoare partition untuk QuickSort |
| `anaslib.tree` | `BinarySearchTree<T>` | BST terurut: `insert`, `contains`, `remove` (3 kasus), `min`, `max`, 4 traversal, `height`, `leafCount` |
| `anaslib.graph` | `WeightedGraph<T>` | Undirected & directed matrix dinamis, `removeEdge`, BFS, iterative DFS, Dijkstra + `shortestPath`, Prim, Kruskal $O(E \log E)$ |

---

## Struktur Folder

```text
AnasLibrary/
├── .gitignore
├── README.md
├── linkedlist/
│   ├── DoublyLinkedList.java
│   └── README.md
├── stack/
│   ├── AnasStack.java
│   ├── StackUnderflowException.java
│   └── README.md
├── queue/
│   ├── AnasQueue.java
│   ├── QueueUnderflowException.java
│   └── README.md
├── sorting/
│   ├── BubbleSort.java
│   ├── SelectionSort.java
│   ├── InsertionSort.java
│   ├── ShellSort.java
│   ├── MergeSort.java
│   ├── QuickSort.java
│   └── README.md
├── tree/
│   ├── BinarySearchTree.java
│   └── README.md
├── graph/
│   ├── WeightedGraph.java
│   └── README.md
└── demo/
    ├── MainLinkedList.java
    ├── MainStack.java
    ├── MainQueue.java
    ├── MainSort.java
    ├── MainTree.java
    ├── MainGraph.java
    └── README.md
```

---

## Cara Compile, Buat `.jar`, dan Jalankan Demo

### 1. Compile Library & Kemas Menjadi `AnasLibrary.jar`

**Linux / macOS / Git Bash:**
```bash
javac -d build/lib linkedlist/*.java stack/*.java queue/*.java sorting/*.java tree/*.java graph/*.java
jar cf AnasLibrary.jar -C build/lib .
```

**Windows PowerShell:**
```powershell
javac -d build\lib linkedlist\*.java stack\*.java queue\*.java sorting\*.java tree\*.java graph\*.java
jar cf AnasLibrary.jar -C build\lib .
```

### 2. Compile & Jalankan Demo Memakai `AnasLibrary.jar`

**Windows PowerShell:**
```powershell
javac -cp AnasLibrary.jar -d build\demo demo\*.java
java -cp "AnasLibrary.jar;build\demo" MainLinkedList
java -cp "AnasLibrary.jar;build\demo" MainStack
java -cp "AnasLibrary.jar;build\demo" MainQueue
java -cp "AnasLibrary.jar;build\demo" MainSort
java -cp "AnasLibrary.jar;build\demo" MainTree
java -cp "AnasLibrary.jar;build\demo" MainGraph
```

**Linux / macOS (ganti `;` dengan `:`):**
```bash
javac -cp AnasLibrary.jar -d build/demo demo/*.java
java -cp "AnasLibrary.jar:build/demo" MainGraph
```

---

## Contoh Pemakaian di Project Lain

Tambahkan `AnasLibrary.jar` ke classpath (atau *Referenced Libraries* di VS Code / IntelliJ), lalu `import` package yang dibutuhkan:

```java
import anaslib.linkedlist.DoublyLinkedList;
import anaslib.sorting.QuickSort;
import anaslib.stack.AnasStack;
import anaslib.tree.BinarySearchTree;
import anaslib.graph.WeightedGraph;

public class App {
    public static void main(String[] args) {
        DoublyLinkedList<Integer> angka = new DoublyLinkedList<>();
        angka.append(45);
        angka.append(12);
        angka.append(30);
        QuickSort.sort(angka);
        System.out.println(angka); // [12 <-> 30 <-> 45]

        System.out.println(AnasStack.infixToPostfix("(3+5)*2")); // 35+2*

        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        bst.insert(20);
        bst.insert(10);
        bst.insert(30);
        System.out.println(bst.inorder()); // [10, 20, 30]

        WeightedGraph<String> g = new WeightedGraph<>();
        g.addEdge("Jakarta", "Bandung", 150);
        g.addEdge("Bandung", "Cirebon", 130);
        System.out.println(g.shortestPath("Jakarta", "Cirebon"));
    }
}
```
MY MIMSE-REPORT
https://github.com/Anas17012007/MIMSE-REPORT
