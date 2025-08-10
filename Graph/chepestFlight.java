import java.util.*;

public class chepestFlight {
    static class Edge {
        int src, dest, wg;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wg = w;
        }
    }

    @SuppressWarnings("unchecked")
    public static void createGraph(int flight[][], ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < flight.length; i++) {
            int src = flight[i][0];
            int dest = flight[i][1];
            int wg = flight[i][2];

            Edge e = new Edge(src, dest, wg);
            graph[src].add(e);
        }
    }

    static class Info {
        int v, cost, stops;

        public Info(int v, int c, int s) {
            this.v = v;
            this.cost = c;
            this.stops = s;
        }
    }

    @SuppressWarnings("unchecked")
    public static int cheapestFlight(int n, int flight[][], int src, int dest, int k) {
        ArrayList<Edge>[] graph = (ArrayList<Edge>[]) new ArrayList[n];
        createGraph(flight, graph);

        int dist[] = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        Queue<Info> q = new LinkedList<>();
        q.add(new Info(src, 0, 0));

        while (!q.isEmpty()) {
            Info curr = q.remove();
            if (curr.stops > k) {
                continue;
            }

            for (Edge w : graph[curr.v]) {
                int u = w.src;
                int v = w.dest;
                int wg = w.wg;

                if (dist[u] != Integer.MAX_VALUE && dist[u] + wg < dist[v]) {
                    dist[v] = dist[u] + wg;
                    q.add(new Info(v, dist[v], curr.stops + 1));
                }
            }
        }

        return (dist[dest] == Integer.MAX_VALUE) ? -1 : dist[dest];
    }

    public static void main(String args[]) {
        int n = 4;
        int flight[][] = {{0, 1, 100}, {1, 2, 100}, {1, 3, 600}, {2, 0, 100}, {2, 3, 200}};
        int src = 0, dest = 3, k = 1;

        int result = cheapestFlight(n, flight, src, dest, k);
        System.out.println("Cheapest Price: " + result);
    }
}
