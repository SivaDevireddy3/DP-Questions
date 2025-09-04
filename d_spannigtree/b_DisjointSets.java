package r_graph.d_spannigtree;

class DisjointSet {
    int[] rank;
    int[] parent;
    int[] size;
    DisjointSet(int n) {
        rank = new int[n + 1];
        parent = new int[n + 1];
        size = new int[n + 1];
        for(int i = 0; i <= n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }
    int findUltimateParent(int node) {
        if(node == parent[node]) return node;
        return parent[node] = findUltimateParent(parent[node]);
    }
    void unionByRank(int u,int v) {
        int ult_u = findUltimateParent(u);
        int ult_v = findUltimateParent(v);
        if(ult_u == ult_v) return;
        if(rank[ult_u] < rank[ult_v]) {
            parent[ult_u] = ult_v;
        }
        else if(rank[ult_v] < rank[ult_u]) {
            parent[ult_v] = ult_u;
        }
        else {
            parent[ult_v] = ult_u;
            rank[ult_u]++;
        }
    }
    void unionBySize(int u,int v) {
        int ult_u = findUltimateParent(u);
        int ult_v = findUltimateParent(v);
        if(ult_u == ult_v) return;
        if(size[ult_u] < size[ult_v]) {
            parent[ult_u] = ult_v;
            size[ult_v] += size[ult_u];
        } else {
            parent[ult_v] = ult_u;
            size[ult_u] += size[ult_v];
        }
    }
}
public class b_DisjointSets {
    public static void main(String[] args) {
        DisjointSet obj = new DisjointSet(7);
        obj.unionBySize(1,2);
        obj.unionBySize(2,3);
        obj.unionBySize(4,5);
        obj.unionBySize(6,7);
        obj.unionBySize(5,6);
        System.out.println(obj.findUltimateParent(3) == obj.findUltimateParent(7));
        obj.unionBySize(3,7);
        System.out.println(obj.findUltimateParent(3) == obj.findUltimateParent(7));
    }
}
