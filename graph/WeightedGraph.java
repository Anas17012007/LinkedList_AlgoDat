package anaslib.graph;

import anaslib.queue.AnasQueue;
import anaslib.sorting.MergeSort;
import anaslib.stack.AnasStack;

public class WeightedGraph<T> {

    private static final int INITIAL_CAPACITY = 8;

    private static class EdgeRecord implements Comparable<EdgeRecord> {
        private final int u;
        private final int v;
        private final int weight;

        private EdgeRecord(int u, int v, int weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }

        @Override
        public int compareTo(EdgeRecord other) {
            return Integer.compare(this.weight, other.weight);
        }
    }

    private final boolean directed;
    private Object[] vertices;
    private int[][] matrix;
    private boolean[][] connected;
    private int vertexCount;
    private int edgeCount;

    public WeightedGraph() {
        this(false);
    }

    public WeightedGraph(boolean directed) {
        this.directed = directed;
        this.vertices = new Object[INITIAL_CAPACITY];
        this.matrix = new int[INITIAL_CAPACITY][INITIAL_CAPACITY];
        this.connected = new boolean[INITIAL_CAPACITY][INITIAL_CAPACITY];
        this.vertexCount = 0;
        this.edgeCount = 0;
    }

    public boolean isDirected() {
        return directed;
    }

    public boolean addVertex(T label) {
        if (indexOf(label) != -1) {
            return false;
        }
        ensureCapacity(vertexCount + 1);
        vertices[vertexCount++] = label;
        return true;
    }

    public boolean hasVertex(T label) {
        return indexOf(label) != -1;
    }

    public boolean addEdge(T from, T to, int weight) {
        if (sameLabel(from, to)) {
            return false;
        }
        int u = indexOf(from);
        int v = indexOf(to);
        if (u != -1 && v != -1 && connected[u][v]) {
            return false;
        }
        if (u == -1) {
            addVertex(from);
            u = vertexCount - 1;
        }
        if (v == -1) {
            addVertex(to);
            v = vertexCount - 1;
        }
        connected[u][v] = true;
        matrix[u][v] = weight;
        if (!directed) {
            connected[v][u] = true;
            matrix[v][u] = weight;
        }
        edgeCount++;
        return true;
    }

    public boolean removeEdge(T from, T to) {
        int u = indexOf(from);
        int v = indexOf(to);
        if (u == -1 || v == -1 || !connected[u][v]) {
            return false;
        }
        connected[u][v] = false;
        matrix[u][v] = 0;
        if (!directed) {
            connected[v][u] = false;
            matrix[v][u] = 0;
        }
        edgeCount--;
        return true;
    }

    public boolean hasEdge(T from, T to) {
        int u = indexOf(from);
        int v = indexOf(to);
        return u != -1 && v != -1 && connected[u][v];
    }

    public int getWeight(T from, T to) {
        int u = indexOf(from);
        int v = indexOf(to);
        if (u == -1 || v == -1 || !connected[u][v]) {
            throw new IllegalArgumentException("Edge does not exist");
        }
        return matrix[u][v];
    }

    public int vertexCount() {
        return vertexCount;
    }

    public int edgeCount() {
        return edgeCount;
    }

    public boolean isEmpty() {
        return vertexCount == 0;
    }

    public void clear() {
        this.vertices = new Object[INITIAL_CAPACITY];
        this.matrix = new int[INITIAL_CAPACITY][INITIAL_CAPACITY];
        this.connected = new boolean[INITIAL_CAPACITY][INITIAL_CAPACITY];
        this.vertexCount = 0;
        this.edgeCount = 0;
    }

    public String neighbors(T label) {
        int u = indexOf(label);
        if (u == -1) {
            return "[]";
        }
        return formatNeighbors(u);
    }

    public String bfs(T start) {
        int startIdx = indexOf(start);
        if (startIdx == -1) {
            return "[]";
        }
        boolean[] visited = new boolean[vertexCount];
        AnasQueue<Integer> queue = new AnasQueue<>();
        StringBuilder sb = new StringBuilder("[");

        visited[startIdx] = true;
        queue.enqueue(startIdx);
        while (!queue.isEmpty()) {
            int u = queue.dequeue();
            appendToken(sb, vertices[u]);
            for (int v = 0; v < vertexCount; v++) {
                if (connected[u][v] && !visited[v]) {
                    visited[v] = true;
                    queue.enqueue(v);
                }
            }
        }
        return sb.append("]").toString();
    }

    public String dfs(T start) {
        int startIdx = indexOf(start);
        if (startIdx == -1) {
            return "[]";
        }
        boolean[] visited = new boolean[vertexCount];
        AnasStack<Integer> stack = new AnasStack<>();
        StringBuilder sb = new StringBuilder("[");

        stack.push(startIdx);
        while (!stack.isEmpty()) {
            int u = stack.pop();
            if (visited[u]) {
                continue;
            }
            visited[u] = true;
            appendToken(sb, vertices[u]);
            for (int v = vertexCount - 1; v >= 0; v--) {
                if (connected[u][v] && !visited[v]) {
                    stack.push(v);
                }
            }
        }
        return sb.append("]").toString();
    }

    public String dijkstra(T source) {
        int srcIdx = indexOf(source);
        if (srcIdx == -1) {
            return "{}";
        }
        int[] dist = new int[vertexCount];
        int[] prev = new int[vertexCount];
        computeShortestPaths(srcIdx, dist, prev);

        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < vertexCount; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(vertices[i]).append("=");
            sb.append(dist[i] == Integer.MAX_VALUE ? "INF" : dist[i]);
        }
        return sb.append("}").toString();
    }

    public String shortestPath(T source, T target) {
        int srcIdx = indexOf(source);
        int dstIdx = indexOf(target);
        if (srcIdx == -1 || dstIdx == -1) {
            return "no route";
        }
        int[] dist = new int[vertexCount];
        int[] prev = new int[vertexCount];
        computeShortestPaths(srcIdx, dist, prev);
        if (dist[dstIdx] == Integer.MAX_VALUE) {
            return "no route";
        }
        AnasStack<Object> route = new AnasStack<>();
        for (int at = dstIdx; at != -1; at = prev[at]) {
            route.push(vertices[at]);
        }
        StringBuilder sb = new StringBuilder();
        while (!route.isEmpty()) {
            sb.append(route.pop());
            if (!route.isEmpty()) {
                sb.append(" -> ");
            }
        }
        return sb.append(" (distance: ").append(dist[dstIdx]).append(")").toString();
    }

    public String prim(T start) {
        if (directed) {
            throw new IllegalStateException("Prim MST requires an undirected graph");
        }
        int startIdx = indexOf(start);
        if (startIdx == -1) {
            return "[] total=0";
        }
        int[] key = new int[vertexCount];
        int[] parent = new int[vertexCount];
        boolean[] inMst = new boolean[vertexCount];
        for (int i = 0; i < vertexCount; i++) {
            key[i] = Integer.MAX_VALUE;
            parent[i] = -1;
        }
        key[startIdx] = 0;

        StringBuilder sb = new StringBuilder("[");
        int totalWeight = 0;
        for (int step = 0; step < vertexCount; step++) {
            int u = pickMinVertex(key, inMst);
            if (u == -1) {
                break;
            }
            inMst[u] = true;
            if (parent[u] != -1) {
                if (sb.length() > 1) {
                    sb.append(", ");
                }
                sb.append(vertices[parent[u]]).append("-").append(vertices[u])
                  .append("(").append(key[u]).append(")");
                totalWeight += key[u];
            }
            for (int v = 0; v < vertexCount; v++) {
                if (connected[u][v] && !inMst[v] && matrix[u][v] < key[v]) {
                    key[v] = matrix[u][v];
                    parent[v] = u;
                }
            }
        }
        return sb.append("] total=").append(totalWeight).toString();
    }

    public String kruskal() {
        if (directed) {
            throw new IllegalStateException("Kruskal MST requires an undirected graph");
        }
        EdgeRecord[] edges = collectUndirectedEdges();
        MergeSort.sort(edges);

        int[] parent = new int[vertexCount];
        int[] rank = new int[vertexCount];
        for (int i = 0; i < vertexCount; i++) {
            parent[i] = i;
        }

        StringBuilder sb = new StringBuilder("[");
        int totalWeight = 0;
        for (EdgeRecord e : edges) {
            int ru = findSet(parent, e.u);
            int rv = findSet(parent, e.v);
            if (ru == rv) {
                continue;
            }
            unionByRank(parent, rank, ru, rv);
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append(vertices[e.u]).append("-").append(vertices[e.v])
              .append("(").append(e.weight).append(")");
            totalWeight += e.weight;
        }
        return sb.append("] total=").append(totalWeight).toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < vertexCount; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(vertices[i]).append(": ").append(formatNeighbors(i));
        }
        return sb.append("}").toString();
    }

    private void computeShortestPaths(int srcIdx, int[] dist, int[] prev) {
        for (int i = 0; i < vertexCount; i++) {
            for (int j = 0; j < vertexCount; j++) {
                if (connected[i][j] && matrix[i][j] < 0) {
                    throw new IllegalStateException("Dijkstra requires non-negative edge weights");
                }
            }
        }
        boolean[] settled = new boolean[vertexCount];
        for (int i = 0; i < vertexCount; i++) {
            dist[i] = Integer.MAX_VALUE;
            prev[i] = -1;
        }
        dist[srcIdx] = 0;

        for (int step = 0; step < vertexCount; step++) {
            int u = pickMinVertex(dist, settled);
            if (u == -1) {
                break;
            }
            settled[u] = true;
            for (int v = 0; v < vertexCount; v++) {
                if (connected[u][v] && !settled[v] && dist[u] + matrix[u][v] < dist[v]) {
                    dist[v] = dist[u] + matrix[u][v];
                    prev[v] = u;
                }
            }
        }
    }

    private int pickMinVertex(int[] values, boolean[] done) {
        int best = -1;
        for (int i = 0; i < vertexCount; i++) {
            if (!done[i] && values[i] != Integer.MAX_VALUE) {
                if (best == -1 || values[i] < values[best]) {
                    best = i;
                }
            }
        }
        return best;
    }

    private EdgeRecord[] collectUndirectedEdges() {
        EdgeRecord[] edges = new EdgeRecord[edgeCount];
        int k = 0;
        for (int i = 0; i < vertexCount; i++) {
            for (int j = i + 1; j < vertexCount; j++) {
                if (connected[i][j]) {
                    edges[k++] = new EdgeRecord(i, j, matrix[i][j]);
                }
            }
        }
        return edges;
    }

    private int findSet(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void unionByRank(int[] parent, int[] rank, int a, int b) {
        if (rank[a] < rank[b]) {
            parent[a] = b;
        } else if (rank[a] > rank[b]) {
            parent[b] = a;
        } else {
            parent[b] = a;
            rank[a]++;
        }
    }

    private void ensureCapacity(int required) {
        if (required <= vertices.length) {
            return;
        }
        int newCap = vertices.length * 2;
        Object[] newVerts = new Object[newCap];
        int[][] newMat = new int[newCap][newCap];
        boolean[][] newConn = new boolean[newCap][newCap];
        for (int i = 0; i < vertexCount; i++) {
            newVerts[i] = vertices[i];
            for (int j = 0; j < vertexCount; j++) {
                newMat[i][j] = matrix[i][j];
                newConn[i][j] = connected[i][j];
            }
        }
        vertices = newVerts;
        matrix = newMat;
        connected = newConn;
    }

    private int indexOf(T label) {
        for (int i = 0; i < vertexCount; i++) {
            if (sameLabel(vertices[i], label)) {
                return i;
            }
        }
        return -1;
    }

    private boolean sameLabel(Object a, Object b) {
        return a == null ? b == null : a.equals(b);
    }

    private String formatNeighbors(int u) {
        StringBuilder sb = new StringBuilder("[");
        for (int v = 0; v < vertexCount; v++) {
            if (connected[u][v]) {
                if (sb.length() > 1) {
                    sb.append(", ");
                }
                sb.append(vertices[v]).append("(").append(matrix[u][v]).append(")");
            }
        }
        return sb.append("]").toString();
    }

    private void appendToken(StringBuilder sb, Object token) {
        if (sb.length() > 1) {
            sb.append(", ");
        }
        sb.append(token);
    }
}
