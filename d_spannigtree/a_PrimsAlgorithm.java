package r_graph.d_spannigtree;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

class pair11 {
    int node;
    int wt;
    pair11(int node,int wt) {
        this.node = node;
        this.wt = wt;
    }
}
class tuplePrim {
    int wt;
    int node;
    int parent;
    tuplePrim(int wt,int node,int parent) {
        this.wt = wt;
        this.node = node;
        this.parent = parent;
    }
}
public class a_PrimsAlgorithm {
    public static void main(String[] args) {
        int[][] arr  = { {1, 2, 2}, {1, 4, 6}, {2, 1, 2}, {2, 3, 3}, {2, 4, 8}, {2, 5, 5}, {3, 2, 3},
                        {3, 5, 7}, {4, 1, 6}, {4, 2, 8}, {4, 5, 9}, {5, 2, 5}, {5, 3, 7},{5, 4, 9}};
        List<List<Integer>> g = new ArrayList<>();
        for(int[] it : arr) {
            g.add(new ArrayList<>(Arrays.asList(it[0],it[1],it[2])));
        }    
        System.out.println(calculatePrimsMST(5,14,g));          
    }
    static List<List<Integer>> calculatePrimsMST(int n, int m, List<List<Integer>> g){
        List<List<pair11>> adj = new ArrayList<>();
        for(int i = 0; i <= n; i++) adj.add(new ArrayList<>());
        for(List<Integer> list : g) {
            adj.get(list.get(0)).add(new pair11(list.get(1),list.get(2)));
            adj.get(list.get(1)).add(new pair11(list.get(0),list.get(2)));
        }

        List<List<Integer>> ans = new ArrayList<>();
        boolean[] vis = new boolean[n + 1];
        PriorityQueue<tuplePrim> pq = new PriorityQueue<>((a,b)->a.wt-b.wt);
        pq.add(new tuplePrim(0,1,-1));
        while(!pq.isEmpty()) {
            tuplePrim t = pq.poll();
            int wt = t.wt;
            int node = t.node;
            int parent = t.parent;
            if(!vis[node]) {
                vis[node] = true;
                if(parent != -1) {
                    List<Integer> list = new ArrayList<>();
                    list.add(parent);
                    list.add(node);
                    list.add(wt);
                    ans.add(new ArrayList<>(list));
                }
                for(pair11 p : adj.get(node)) {
                    if(!vis[p.node]) {
                        pq.add(new tuplePrim(p.wt,p.node,node));
                    }
                }
            }
        }
        return ans;
    }
}
