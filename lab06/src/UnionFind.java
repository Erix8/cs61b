import java.util.ArrayList;
import java.util.List;

public class UnionFind {
    int[] parent;

    /* Creates a UnionFind data structure holding N items. Initially, all
       items are in disjoint sets. */
    public UnionFind(int N) {
        parent = new int[N];
        for (int i = 0; i < N; ++i) {
            parent[i] = -1;
        }
    }

    /* Returns the size of the set V belongs to. */
    public int sizeOf(int v) {
        return -parent[find(v)];
    }

    /* Returns the parent of V. If V is the root of a tree, returns the
       negative size of the tree for which V is the root. */
    public int parent(int v) {
        if (v >= parent.length) {
            throw new IllegalArgumentException("Illegal data point to find parent.");
        }
        return parent[v];
    }

    /* Returns true if nodes/vertices V1 and V2 are connected. */
    public boolean connected(int v1, int v2) {
        return find(v1) == find(v2);
    }

    /* Returns the root of the set V belongs to. Path-compression is employed
       allowing for fast search-time. If invalid items are passed into this
       function, throw an IllegalArgumentException. */
    public int find(int v) {
        if (v >= parent.length) {
            throw new IllegalArgumentException("Illegal data point to find root.");
        }
        List<Integer> tranversed = new ArrayList<>();
        int r = v;
        while (parent[r] >= 0) {
            tranversed.add(r);
            r = parent[r];
        }
        for (int i: tranversed) {
            parent[i] = r;
        }
        return r;
    }

    /* Connects two items V1 and V2 together by connecting their respective
       sets. V1 and V2 can be any element, and a union-by-size heuristic is
       used. If the sizes of the sets are equal, tie break by connecting V1's
       root to V2's root. Union-ing an item with itself or items that are
       already connected should not change the structure. */
    public void union(int v1, int v2) {
        if (v1 != v2 && !connected(v1, v2)) {
            if (sizeOf(v1) <= sizeOf(v2)) {
                parent[find(v2)] -= sizeOf(v1);
                parent[find(v1)] = find(v2);
            } else {
                parent[find(v1)] -= sizeOf(v2);
                parent[find(v2)] = find(v1);
            }
        }
    }
}
