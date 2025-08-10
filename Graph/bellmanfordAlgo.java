import java.util.*;

public class bellmanfordAlgo {
    static class Edge {
        int src;
        int dest;
        int wg;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wg = w;
        }
    }

    static void createGraph(List<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));
        graph[1].add(new Edge(1, 2, -4));
        graph[2].add(new Edge(2, 3, 2));
        graph[3].add(new Edge(3, 4, 4));
        graph[4].add(new Edge(4, 1, -1));
    }

    static void bellmanFord(List<Edge>[] graph, int src) {
        int dist[] = new int[graph.length];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        int v = graph.length;

        for (int i = 1; i < v; i++) {
            for (int j = 0; j < v; j++) {
                for (Edge e : graph[j]) {
                    int u = e.src;
                    int vtx = e.dest;
                    int wt = e.wg;

                    if (dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[vtx]) {
                        dist[vtx] = dist[u] + wt;
                    }
                }
            }
        }

        // Check for negative weight cycles
        for (int j = 0; j < v; j++) {
            for (Edge e : graph[j]) {
                int u = e.src;
                int vtx = e.dest;
                int wt = e.wg;

                if (dist[u] != Integer.MAX_VALUE && dist[u] + wt < dist[vtx]) {
                    System.out.println("Graph contains negative weight cycle");
                    return;
                }
            }
        }

        // Print results
        for (int i = 0; i < dist.length; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.println("Vertex " + i + " is unreachable");
            } else {
                System.out.println("Distance from source to vertex " + i + " is " + dist[i]);
            }
        }
    }

    public static void main(String args[]) {
        int v = 5;
        List<Edge>[] graph = new ArrayList[v]; // Safe declaration
        createGraph(graph);
        int src = 0;
        bellmanFord(graph, src);
    }
}
