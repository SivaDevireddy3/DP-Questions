package r_graph.b_topological;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class f_SafeStates {
    public static void main(String[] args) {
        // reverse all links
        int[][] adj = {{1,2},{2,3},{5},{0},{5},{},{}};
        System.out.println(eventualSafeNodesBFS(adj));
        System.out.println(eventualSafeNodesDFS(adj));
    }
    // BFS Solution
    static List<Integer> eventualSafeNodesBFS(int[][] adj) {
        int V = adj.length;
        List<List<Integer>> graph = new ArrayList<>();
        int[] indeg = new int[V];
        for(int i = 0; i < V; i++) graph.add(new ArrayList<>());
        for(int i = 0; i < V; i++) {
            for(int j = 0; j < adj[i].length; j++) {
                graph.get(adj[i][j]).add(i);
                indeg[i]++;
            }
        }
       Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < indeg.length; i++){
            if(indeg[i] == 0) q.add(i);
        }
        List<Integer> ans = new ArrayList<>();
        while(!q.isEmpty()){
            int temp = q.remove();
            ans.add(temp);
            for(int i : graph.get(temp)){
                indeg[i]--;
                if(indeg[i] == 0){
                    q.add(i);
                }
            }
        }
        Collections.sort(ans);
        return ans;
    }
    // DFS Solution
    static List<Integer> eventualSafeNodesDFS(int[][] graph) {
        int V = graph.length;
        int[] safe = new int[V];
        boolean[] b = new boolean[V];
        boolean[] stack = new boolean[V];
        for(int i = 0; i < V; i++){
            dfs(graph,b,stack,i,safe);
        }
        List<Integer> ans = new ArrayList<>();
        for(int i = 0; i < V; i++) {
            if(safe[i] == 1) ans.add(i);
        }
        return ans;
    }
    static boolean dfs(int[][] graph,boolean[] b,boolean[] stack,int s,int[] safe){
        b[s] = true;
        stack[s] = true;
        for(int i : graph[s]){
            if(b[i] == false){
                if(dfs(graph,b,stack,i,safe)) return true;
            }
            else if(stack[i] == true) return true;
        }
        safe[s] = 1;
        stack[s] = false;
        return false;
    }
}
