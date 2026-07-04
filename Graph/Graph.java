
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

// class Edge{
//         int src;
//         int des;

//         Edge(int src, int des){
//             this.src=src;
//             this.des=des;
//         }
//     }

public class Graph {
    // static class Edge{
    // int src;
    // int des;

    // Edge(int src, int des){
    // this.src=src;
    // this.des=des;
    // }
    // }

    class Edge {
        int src;
        int des;

        Edge(int src, int des) {
            this.src = src;
            this.des = des;
        }
    }

    public void createGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));
        graph[1].add(new Edge(1, 3));
        graph[1].add(new Edge(1, 0));
        graph[2].add(new Edge(2, 3));
        graph[2].add(new Edge(2, 0));
        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 2));
    }

    public void bfs(ArrayList<Edge> graph[], boolean[] visited, int i) {
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        while (!q.isEmpty()) {
            int curr = q.remove();
            if (!visited[curr]) {
                System.out.print(curr + " ");
                visited[curr] = true;
                for (int j = 0; j < graph[curr].size(); j++) {
                    Edge e = graph[curr].get(j);
                    q.add(e.des);
                }
            }
        }
    }

    public static void main(String[] args) {

        Graph g = new Graph();
        int v = 4;

        ArrayList<Edge> graph[] = new ArrayList[v];
        g.createGraph(graph);

        // Printing Neighbours of vertex 2

        for (int i = 0; i < graph[2].size(); i++) {
            Edge e = graph[2].get(i);
            System.out.print(e.des + " ");
        }

        System.out.println("-----------------------------------------");

        boolean[] visited = new boolean[v];
        for (int i = 0; i < v; i++) {
            if (visited[i] == false) {
                g.bfs(graph, visited, i);
            }
        }
    }
}

// Edge List -> Use In -> MST
// 2D Matrix ->Implicit Graph -> Use In ->Flood Fill Algorithm