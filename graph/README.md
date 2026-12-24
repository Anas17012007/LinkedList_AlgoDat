# Package `anaslib.graph`

Implementasi **Weighted Graph** generik (`WeightedGraph<T>`) berbasis *dynamic adjacency matrix* yang mendukung mode **tak berarah (undirected)** maupun **berarah (directed)**.

## Desain Internal & Integrasi
- Menyimpan tabel label vertex (`Object[]`), matriks bobot (`int[][]`), dan matriks konektivitas (`boolean[][]`) yang otomatis membesar 2x saat kapasitas penuh—tanpa `java.util`.
- `bfs(T start)` menggunakan `AnasQueue<Integer>` dari `anaslib.queue`.
- `dfs(T start)` berjalan **iteratif** menggunakan `AnasStack<Integer>` dari `anaslib.stack`.
- `shortestPath(T source, T target)` merekonstruksi lintasan Dijkstra menggunakan `AnasStack`.
- `kruskal()` mengurutkan seluruh sisi dengan `MergeSort.sort(...)` dari `anaslib.sorting` ($O(E \log E)$) dan memakai Union-Find dengan *path halving* + *union by rank*.

## Ringkasan API

| Method | Fungsi | Kompleksitas |
|---|---|---|
| `WeightedGraph()` / `WeightedGraph(boolean directed)` | Buat graf tak berarah / berarah | $O(1)$ |
| `addVertex(T label)` / `hasVertex(T label)` | Tambah / cek vertex | $O(V)$ |
| `addEdge(T from, T to, int weight)` / `removeEdge(T from, T to)` | Tambah / hapus sisi berbobot | $O(V)$ |
| `hasEdge(T from, T to)` / `getWeight(T from, T to)` | Cek sisi / ambil bobot | $O(V)$ |
| `neighbors(T label)` | Daftar tetangga beserta bobot | $O(V)$ |
| `bfs(T start)` / `dfs(T start)` | Penelusuran melebar & mendalam | $O(V^2)$ |
| `dijkstra(T source)` / `shortestPath(T source, T target)` | Jarak & rute terpendek (bobot non-negatif) | $O(V^2)$ |
| `prim(T start)` | Minimum Spanning Tree (graf tak berarah) | $O(V^2)$ |
| `kruskal()` | Minimum Spanning Tree / Forest (graf tak berarah) | $O(V^2 + E \log E)$ |
| `vertexCount()` / `edgeCount()` / `isEmpty()` / `clear()` | Informasi dan reset graf | $O(1)$ |

## Demo
Lihat `../demo/MainGraph.java`.
