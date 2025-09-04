package r_graph.c_shortestpath;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class pair10 {
    int first;
    int second;
    pair10(int ver,int wt) {
        this.first = ver;
        this.second = wt;
    }
}
class tuple {
    int first;
    int second;
    int third;
    tuple(int stops,int node,int cost) {
        this.first = stops;
        this.second = node;
        this.third = cost;
    }
}
public class d_CheapestFlights {
    public static void main(String[] args) {
        int[][] flights = {{0,1,100},{1,2,100},{2,0,100},{1,3,600},{2,3,200}};
        System.out.println(findCheapestPrice(4,flights,0,3,1));
    }
    static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<pair10>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for(int[] i : flights) adj.get(i[0]).add(new pair10(i[1],i[2]));
        return dijkstra(n,adj,src,dst,k);
    }
    static int dijkstra(int n, List<List<pair10>> adj, int src, int dst,int k) {
        int[] dist = new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[src] = 0;
        Queue<tuple> q = new LinkedList<>();
        q.add(new tuple(0,src,0));
        while(!q.isEmpty()) {
            tuple t  = q.poll();
            int stops = t.first;
            int node = t.second;
            int cost = t.third;
            if(stops > k) continue;
            for(pair10 p : adj.get(node)) {
                if(cost + p.second < dist[p.first] && stops <= k) {
                    dist[p.first] = cost + p.second;
                    q.add(new tuple(stops+1,p.first,dist[p.first]));
                }
            }
        }
        if(dist[dst] == 2147483647) return -1;
        return dist[dst];
    }
}
