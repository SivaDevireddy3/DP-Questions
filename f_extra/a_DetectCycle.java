package r_graph.f_extra;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class pair3{
    int i;
    int p;
    pair3(int i,int p){
        this.i = i;
        this.p = p;
    }
}
public class a_DetectCycle {
    public static void main(String[] args) {
        
    }
    static boolean isCycle(int V, ArrayList<ArrayList<Integer>> adj) {
        boolean[] b = new boolean[V];
        for(int i = 0; i < V; i++){
            if(!b[i]){
                if(bfs(adj,b,i)) return true;
                if(dfs(adj,b,i,-1)) return true;
            }
        }
        return false;
    }
    static boolean bfs(ArrayList<ArrayList<Integer>> adj,boolean[] b,int s){
        Queue<pair3> q = new LinkedList<>();
        q.add(new pair3(s,-1));
        b[s] = true;
        while(!q.isEmpty()){
            pair3 pr = q.poll();
            int i = pr.i;
            int p = pr.p;
            for(int node : adj.get(i)){
                if(!b[node]){
                    q.add(new pair3(node,i));
                    b[node] = true;
                }
                else if(node != p) return true;
            }
        }
        return false;
    }
    static boolean dfs(ArrayList<ArrayList<Integer>> adj,boolean[] b,int s,int p){
        b[s] = true;
        for(int i : adj.get(s)){
            if(!b[i]){
                if(dfs(adj,b,i,s)) return true;
            }
            else if(i != p) return true;
        }
        return false;
    }
}
