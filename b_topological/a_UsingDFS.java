package r_graph.b_topological;

import java.util.ArrayList;
import java.util.Stack;

public class a_UsingDFS {
    public static void main(String[] args) {
        
    }
    static int[] topoSort(int V, ArrayList<ArrayList<Integer>> adj) {
        boolean[] vis = new boolean[V];
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < V; i++) {
            if(!vis[i]) {
                dfs(adj,i,vis,st);
            }
        }
        int[] ans = new int[V];
        int index = 0;
        while(!st.isEmpty()) {
            ans[index++] = st.pop();
        }
        return ans;
    }
    static void dfs(ArrayList<ArrayList<Integer>> adj,int s,boolean[] vis,Stack<Integer> st) {
        vis[s] = true;
        for(int i : adj.get(s)) {
            if(!vis[i]) {
                dfs(adj,i,vis,st);
            }
        }
        st.push(s);
    }
}
