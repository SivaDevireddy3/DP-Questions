package r_graph.b_topological;

import java.util.ArrayList;

public class c_DetectCycleInDirected {
    public static void main(String[] args) {
        
    }
    // DFS Solution
    static boolean isCyclic(int V, ArrayList<ArrayList<Integer>> adj) {
       boolean[] b = new boolean[V];
        boolean[] stack = new boolean[V];
        for(int i = 0; i < V; i++){
            if(dfs(adj,b,stack,i)) return true;
        }
        return false;
    }
    static boolean dfs(ArrayList<ArrayList<Integer>> adj,boolean[] b,boolean[] stack,int s){
        b[s] = true;
        stack[s] = true;
        for(int i : adj.get(s)){
            if(b[i] == false){
                if(dfs(adj,b,stack,i)) return true;
            }
            else if(stack[i] == true) return true;
        }
        stack[s] = false;
        return false;
    }
}
