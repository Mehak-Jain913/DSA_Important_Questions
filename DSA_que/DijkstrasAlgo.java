import java.util.ArrayList;
import java.util.PriorityQueue;

public class DijkstrasAlgo {

    // Edge Class
    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int wt) {
            this.src = s;
            this.dest = d;
            this.wt = wt;
        }
    }

    // Create Graph
    public static void createGraph(ArrayList<Edge>[] graph) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));

        graph[1].add(new Edge(1, 2, 1));
        graph[1].add(new Edge(1, 3, 7));

        graph[2].add(new Edge(2, 4, 3));

        graph[4].add(new Edge(4, 3, 2));
        graph[4].add(new Edge(4, 5, 5));

        graph[3].add(new Edge(3, 5, 1));
    }

    // Pair Class for Priority Queue
    static class Pair implements Comparable<Pair> {

        int node;
        int dist;

        public Pair(int n, int d) {
            this.node = n;
            this.dist = d;
        }

        @Override
        public int compareTo(Pair p2) {

            return this.dist - p2.dist;
        }
    }

    // Dijkstra Algorithm
    public static void dijkstras(
            ArrayList<Edge>[] graph,
            int src,
            int V) {

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        int[] dist = new int[V];

        for (int i = 0; i < V; i++) {

            if (i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }

        boolean[] visited = new boolean[V];

        pq.add(new Pair(src, 0));

        while (!pq.isEmpty()) {

            Pair curr = pq.remove();

            if (!visited[curr.node]) {

                visited[curr.node] = true;

                for (int i = 0;
                     i < graph[curr.node].size();
                     i++) {

                    Edge e = graph[curr.node].get(i);

                    int u = e.src;
                    int v = e.dest;
                    int wt = e.wt;

                    if (dist[u] != Integer.MAX_VALUE
                            && dist[u] + wt < dist[v]) {

                        dist[v] = dist[u] + wt;

                        pq.add(new Pair(v, dist[v]));
                    }
                }
            }
        }

        // Print shortest distances
        System.out.println(
                "Shortest distances from source "
                        + src + ":");

        for (int i = 0; i < V; i++) {

            System.out.println(
                    src + " -> " + i
                            + " = " + dist[i]);
        }
    }

    public static void main(String[] args) {

        int V = 6;

        ArrayList<Edge>[] graph =
                new ArrayList[V];

        createGraph(graph);

        int src = 0;

        dijkstras(graph, src, V);
    }
}

//Shortest distances from source to all vertices