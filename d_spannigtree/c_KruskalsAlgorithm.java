package r_graph.d_spannigtree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

class tupleKruskal {
	int wt;
	int u;
	int v;
	tupleKruskal(int wt,int u,int v) {
		this.wt = wt;
		this.u = u;
		this.v = v;
	}
}
public class c_KruskalsAlgorithm {
    public static void main(String[] args) {
        int[][] arr  = { {1, 2, 2}, {1, 4, 6}, {2, 1, 2}, {2, 3, 3}, {2, 4, 8}, {2, 5, 5}, {3, 2, 3},
                        {3, 5, 7}, {4, 1, 6}, {4, 2, 8}, {4, 5, 9}, {5, 2, 5}, {5, 3, 7},{5, 4, 9}};
        List<List<Integer>> g = new ArrayList<>();
        for(int[] it : arr) {
            g.add(new ArrayList<>(Arrays.asList(it[0],it[1],it[2])));
        }    
        System.out.println(minimumSpanningTree(g,5));
    }
    static int minimumSpanningTree(List<List<Integer>> edges, int n) {
		DisjointSet obj = new DisjointSet(n);
        int ans = 0;
        PriorityQueue<tupleKruskal> pq = new PriorityQueue<>((a,b) -> a.wt - b.wt);
        for(List<Integer> it : edges) pq.add(new tupleKruskal(it.get(2),it.get(0),it.get(1)));
        while(!pq.isEmpty()) {
            tupleKruskal t = pq.poll();
            int wt = t.wt;
            int u = t.u;
            int v = t.v;
            if(obj.findUltimateParent(u) != obj.findUltimateParent(v)) {
                ans += wt;
                obj.unionBySize(u,v);
            }
        }
        return ans;
	}
}
