import java.util.*;

public class disjointSet {
    static int n = 7;
    static int par[] = new int[n];
    static int rank[] = new int[n];

    // Initialization function
    public static void init() {
        for (int i = 0; i < n; i++) {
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

    public static void main(String args[]) {
        init();
        union(1, 3);
        System.out.println(find(3));  // Should print the representative of set containing 3
        union(2, 4);
        union(3, 6);
        union(1, 4);
        System.out.println(find(3));  // Should print the representative of set containing 3
        System.out.println(find(4));  // Should print the representative of set containing 4
        union(1, 5);
    }
}
