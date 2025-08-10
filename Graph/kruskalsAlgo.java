import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class kruskalsAlgo {
    static class Edge implements Comparable<Edge> {
        int src, dest, wg;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wg = w;
        }

        // Compare edges based on weight
        @Override
        public int compareTo(Edge e) {
            return this.wg - e.wg; // Sorting in ascending order of weight
        }
    }

    static int n = 7;
    static int par[] = new int[n];
    static int rank[] = new int[n];

    // Initialization function
    public static void init(int v) {
        for (int i = 0; i < v; i++) {
            par[i] = i;
            rank[i] = 0;  // Initialize ranks to 0
        }
    }

    // Find with path compression
    public static int find(int x) {
        if (x != par[x]) {
            par[x] = find(par[x]);  // Path compression
        }
        return par[x];
    }

    // Union by rank
    public static void union(int a, int b) {
        int parA = find(a);
        int parB = find(b);

        if (parA != parB) {
            if (rank[parA] == rank[parB]) {
                par[parB] = parA;
                rank[parA]++;
            } else if (rank[parA] < rank[parB]) {
                par[parA] = parB;
            } else {
                par[parB] = parA;
            }
        }
    }

    // Kruskal's Algorithm Implementation
    public static void kruskalsAlgo(ArrayList<Edge> edges, int v) {
        init(v); // Initialize the Disjoint Set
        Collections.sort(edges); // Sort edges by weight
        int mstCost = 0;
        int count = 0; // Number of edges in MST

        for (int i = 0; count < v - 1; i++) {
            Edge e = edges.get(i);

            int parA = find(e.src);
            int parB = find(e.dest);

            // If they belong to different sets, include this edge in MST
            if (parA != parB) {
                union(e.src, e.dest);
                mstCost += e.wg;
                count++;
                System.out.println("Edge Included: " + e.src + " - " + e.dest + " (Weight: " + e.wg + ")");
            }
        }
        System.out.println("Minimum Cost of MST: " + mstCost);
    }

    public static void main(String[] args) {
        int v = 5;
        ArrayList<Edge> edges = new ArrayList<>();

        // Add edges to the edge list
        edges.add(new Edge(0, 1, 2));
        edges.add(new Edge(0, 2, 4));
        edges.add(new Edge(1, 2, -4));
        edges.add(new Edge(2, 3, 2));
        edges.add(new Edge(3, 4, 4));
        edges.add(new Edge(4, 1, -1));

        kruskalsAlgo(edges, v);
    }
}
