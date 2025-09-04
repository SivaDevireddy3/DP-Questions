package r_graph.c_shortestpath;

import java.util.Arrays;
import java.util.PriorityQueue;

class pair9 {
    int row;
    int col;
    int dist;
    pair9(int row,int col,int dist) {
        this.row = row;
        this.col = col;
        this.dist = dist;
    }
}
public class c_MinimumEffort {
    public static void main(String[] args) {
        int[][] arr = {{1,2,2},{3,8,2},{5,3,5}};
        System.out.println(minimumEffortPath(arr));
    }
    static int minimumEffortPath(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;
        int[] delRow = {0,-1,0,1};
        int[] delCol = {-1,0,1,0};
        int[][] effort = new int[n][m];
        for(int[] i : effort) Arrays.fill(i, Integer.MAX_VALUE);
        PriorityQueue<pair9> pq = new PriorityQueue<>((a,b) -> a.dist - b.dist);
        pq.add(new pair9(0,0,0));
        effort[0][0] = 0;
        while(!pq.isEmpty()) {
            pair9 p = pq.poll();
            int row = p.row;
            int col = p.col;
            int dist = p.dist;
            if(row == n-1 && col == m-1) return dist;
            for(int i = 0; i < 4; i++) {
                int nrow = row + delRow[i];
                int ncol = col + delCol[i];
                if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m) {
                    int newEffort = Math.max(Math.abs(heights[nrow][ncol] - heights[row][col]),dist);
                    if(newEffort < effort[nrow][ncol]) {
                        effort[nrow][ncol] = newEffort;
                        pq.add(new pair9(nrow,ncol,newEffort));
                    }
                }
            }
        }
        return 0;
    }
}
