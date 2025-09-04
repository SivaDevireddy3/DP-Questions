package r_graph.a_grids;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class a_NumberOfProvinces {
    public static void main(String[] args) {
        int[][] arr = {{1,1,0},{1,1,0},{0,0,1}};
        System.out.println(fun(arr));
    }
    static int fun(int[][] isConnected){
        int V = isConnected.length;
            ArrayList<ArrayList<Integer>> list = new ArrayList<>();
            for(int i = 0; i <= V; i++){
                list.add(new ArrayList<>());
            }
            for(int i = 0; i < V; i++) {
                for(int j = 0; j < i; j++) {
                    if(isConnected[i][j] == 1){
                        list.get(i+1).add(j+1);
                        list.get(j+1).add(i+1);
                    }
                }
            }
            boolean[] b = new boolean[V + 1];
            int count = 0;
            for(int i = 1; i < V + 1; i++){
                if(b[i] == false){
                    count++;
                    bfs(list,b,i);
                }
            }
            return count;
        }
    static void bfs(ArrayList<ArrayList<Integer>> list,boolean[] b,int s){
        b[s] = true;
        Queue<Integer> q = new LinkedList<>();
        q.add(s);
        while(!q.isEmpty()){
            int temp = q.poll();
            for(int i : list.get(temp)){
                if(b[i] == false){
                    q.add(i);
                    b[i] = true;
                }
            }
        }
    }
}
