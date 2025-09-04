package r_graph.b_topological;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class pair5 {
    int edge;
    int weight;
    pair5 (int e,int w) {
        edge = e;
        weight = w;
    }
}
public class h_ShortestPathInDAG {
    public static void main(String[] args) {
        int[][] arr = {{0,1,2},{0,4,1},{4,5,4},{4,2,2},{1,2,3},{2,3,6},{5,3,1}};
        System.out.println(Arrays.toString(shortestPath(6,7,arr)));
    }
    static int[] shortestPath(int N,int M, int[][] edges) {
	    List<List<pair5>> adj = new ArrayList<>();
	    for(int i = 1; i <= N; i++) adj.add(new ArrayList<>());
	    int[] indegree = new int[N];
	    for(int[] i : edges) {
	        adj.get(i[0]).add(new pair5(i[1],i[2]));
	        indegree[i[1]]++;
	    }
	    Queue<Integer> q = new LinkedList<>();
	    for(int i = 0; i < N; i++) {
	        if(indegree[i] == 0) q.add(i);
	    }
	    List<Integer> topo = new ArrayList<>();
	    while(!q.isEmpty()) {
	        int temp = q.poll();
	        topo.add(temp);
	        for(pair5 p : adj.get(temp)) {
	            indegree[p.edge]--;
	            if(indegree[p.edge] == 0) q.add(p.edge);
	        }
	    }
	    int[] ans = new int[N];
	    Arrays.fill(ans, Integer.MAX_VALUE);
	    ans[0] = 0;
	    for(int i : topo) {
	        if(ans[i] != Integer.MAX_VALUE) {
    	        for(pair5 p : adj.get(i)) {
    	            ans[p.edge] = Math.min(ans[p.edge], p.weight + ans[i]);
    	        }
	        }
	    }
	    for(int i = 0; i < ans.length; i++) {
	        if(ans[i] == Integer.MAX_VALUE) ans[i] = -1;
	    }
	    return ans;
	}
}
