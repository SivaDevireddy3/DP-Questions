package r_graph.b_topological;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class b_UsingBFS {
    public static void main(String[] args) {
        
    }
    static int[] topoSort(int V, ArrayList<ArrayList<Integer>> adj) 
    {
        int[] indeg = new int[V];
        for(List<Integer> i : adj){
            for(int j : i){
                indeg[j]++;
            }
        }
        int[] ans = new int[V];
        int index = 0;
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < indeg.length; i++){
            if(indeg[i] == 0) q.add(i);
        }
        while(!q.isEmpty()){
            int temp = q.remove();
            ans[index++] = temp;
            for(int i : adj.get(temp)){
                indeg[i]--;
                if(indeg[i] == 0){
                    q.add(i);
                }
            }
        }
        return ans;
    }
}
