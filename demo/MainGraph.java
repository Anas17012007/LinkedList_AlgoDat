import anaslib.graph.WeightedGraph;

public class MainGraph {
    public static void main(String[] args) {
        WeightedGraph<String> peta = new WeightedGraph<>();
        peta.addEdge("Jakarta", "Bandung", 150);
        peta.addEdge("Jakarta", "Cirebon", 220);
        peta.addEdge("Bandung", "Cirebon", 130);
        peta.addEdge("Bandung", "Yogyakarta", 390);
        peta.addEdge("Cirebon", "Semarang", 230);
        peta.addEdge("Semarang", "Yogyakarta", 120);
        peta.addEdge("Semarang", "Surabaya", 350);
        peta.addEdge("Yogyakarta", "Surabaya", 325);

        System.out.println("Peta graf      : " + peta);
        System.out.println("Vertex / Edge  : " + peta.vertexCount() + " / " + peta.edgeCount());
        System.out.println("Tetangga BDG   : " + peta.neighbors("Bandung"));
        System.out.println("BFS Jakarta    : " + peta.bfs("Jakarta"));
        System.out.println("DFS Jakarta    : " + peta.dfs("Jakarta"));
        System.out.println("Dijkstra JKT   : " + peta.dijkstra("Jakarta"));
        System.out.println("Rute JKT->SBY  : " + peta.shortestPath("Jakarta", "Surabaya"));
        System.out.println("Prim MST       : " + peta.prim("Jakarta"));
        System.out.println("Kruskal MST    : " + peta.kruskal());

        peta.addEdge("Denpasar", "Mataram", 110);
        System.out.println("Rute JKT->DPS  : " + peta.shortestPath("Jakarta", "Denpasar"));
        System.out.println("Kruskal Forest : " + peta.kruskal());

        peta.removeEdge("Jakarta", "Cirebon");
        System.out.println("Setelah hapus JKT-CRB, edge=" + peta.edgeCount());

        WeightedGraph<String> alur = new WeightedGraph<>(true);
        alur.addEdge("Start", "Proses", 3);
        alur.addEdge("Proses", "Selesai", 4);
        System.out.println("Directed Graph : " + alur + " | rute=" + alur.shortestPath("Start", "Selesai"));
    }
}
