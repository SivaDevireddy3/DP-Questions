package r_graph.c_shortestpath;

import java.util.Arrays;

public class e_BellamanFord {
    public static void main(String[] args) {
        int[][] edges = {{0,1,5}, {1,0,3}, {1,2,-1}, {2,0,1}};
        System.out.println(Arrays.toString(bellmanFord(3,edges,2)));
    }
    static int[] bellmanFord(int V, int[][] edges, int src) {
        int[] dist = new int[V];
        Arrays.fill(dist,100000000);
        dist[src] = 0;
        for(int i = 1; i <= V; i++) {
            for(int[] list : edges) {
                int u = list[0];
                int v = list[1];
                int wt = list[2];
                if(dist[u] != 100000000 && dist[u] + wt < dist[v]) {
                    dist[v] = dist[u] + wt;
                }
            }
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];
            if (dist[u] != 100000000 && dist[u] + wt < dist[v]) {
                return new int[]{-1};
            }
        }
        return dist;
    }
}
