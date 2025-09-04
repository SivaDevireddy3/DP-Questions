package r_graph.e_stronglyconnected;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class a_KosarajuAlgorithm {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < 5; i++) adj.add(new ArrayList<>());
        adj.get(0).add(2);
        adj.get(0).add(3);
        adj.get(1).add(0);
        adj.get(2).add(1);
        adj.get(3).add(4);
        System.out.println(kosaraju(5,adj));
    }
    static int kosaraju(int V, ArrayList<ArrayList<Integer>> adj) {
        Stack<Integer> st = new Stack<>();
        boolean[] vis = new boolean[V];
        for(int i = 0; i < V; i++) {
            if(!vis[i]) {
                dfs(adj,i,vis,st);
            }
        }
        ArrayList<ArrayList<Integer>> adjRev = new ArrayList<>();
        for(int i = 0; i < V; i++) adjRev.add(new ArrayList<>());
        for(int i = 0; i < adj.size(); i++) {
            for(int u : adj.get(i)) {
                adjRev.get(u).add(i);
            }
        }
        Stack<Integer> s = new Stack<>();
        Arrays.fill(vis,false);
        int scc = 0;
        while(!st.isEmpty()) {
            int temp = st.pop();
            if(!vis[temp]) {
                scc++;
                dfs(adjRev,temp,vis,s);
            }
        }
        return scc;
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
