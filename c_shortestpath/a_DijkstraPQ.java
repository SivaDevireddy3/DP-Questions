package r_graph.c_shortestpath;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

class iPair {
    int first;
    int second;
    iPair(int first,int second) {
        this.first = first;
        this.second = second;
    }
}
class pair7 {
    int dist;
    int node;
    pair7(int dist,int node) {
        this.dist = dist;
        this.node = node;
    }
}
public class a_DijkstraPQ {
    public static void main(String[] args) {
        int[][] arr = {{0,1,6},{1,0,3},{6,3,0}};
        ArrayList<ArrayList<iPair>> adj = new ArrayList<>();
        for(int i = 0; i < arr.length; i++) adj.add(new ArrayList<>());
        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr.length; j++) {
                if(arr[i][j] != 0) {
                    adj.get(i).add(new iPair(j, arr[i][j]));
                }
            }
        }
        System.out.println(Arrays.toString(dijkstra(adj, 2)));
    }
    static int[] dijkstra(ArrayList<ArrayList<iPair>> adj, int src) {
        int v = adj.size();
        int[] ans = new int[v];
        Arrays.fill(ans,Integer.MAX_VALUE);
        ans[src] = 0;
        PriorityQueue<pair7> q = new PriorityQueue<>((a,b) -> a.dist - b.dist);
        q.add(new pair7(0,src));
        while(!q.isEmpty()) {
            pair7 p  = q.poll();
            int node = p.node;
            int dist = p.dist;
            for(iPair p1 : adj.get(node)) {
                if(dist + p1.second < ans[p1.first]) {
                    ans[p1.first] = dist + p1.second;
                    q.add(new pair7(ans[p1.first],p1.first));
                }
            }
        }
        return ans;
    }
}
