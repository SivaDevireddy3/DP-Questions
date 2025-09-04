package r_graph.f_extra;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class b_Bipartite {
    public static void main(String[] args) {
        int[][] arr = {{1,3},{0,2},{1,3},{0,2}};
        System.out.println(isBipartite1(arr));
        System.out.println(isBipartite2(arr));
    }
    // BFS Solution
    static boolean isBipartite1(int[][] graph) {
        int[] color = new int[graph.length];
        Arrays.fill(color,-1);
        for(int i = 0; i < graph.length; i++) {
            if(color[i] == -1) {
                if(!bfs(graph,i,color)) return false;
            }
        }
        return true;
    }
    static boolean bfs(int[][] graph,int s,int[] color) {
        Queue<Integer> q = new LinkedList<>();
        q.add(s);
        color[s] = 0;
        while(!q.isEmpty()) {
            int temp = q.poll();
            for(int i : graph[temp]) {
                if(color[i] == -1) {
                    color[i] = 1 - color[temp];
                    q.add(i);
                }
                else if(color[i] == color[temp]) return false;
            }
        }
        return true;
    }
    // DFS Solution
    static boolean isBipartite2(int[][] graph) {
        int[] color = new int[graph.length];
        Arrays.fill(color,-1);
        for(int i = 0; i < graph.length; i++) {
            if(color[i] == -1) {
                if(!dfs(graph,i,color,0)) return false;
            }
        }
        return true;
    }
    static boolean dfs(int[][] graph,int s,int[] color,int c) {
        color[s] = c;
        for(int i : graph[s]) {
            if(color[i] == -1) {
                if(!dfs(graph,i,color,1 - color[s])) return false;
            }
            else if(color[i] == color[s]) return false;
        }
        return true;
    }
}
