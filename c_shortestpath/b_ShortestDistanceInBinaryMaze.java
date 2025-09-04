package r_graph.c_shortestpath;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

class pair8 {
    int row;
    int col;
    pair8(int row,int col) {
        this.row = row;
        this.col = col;
    }
}
public class b_ShortestDistanceInBinaryMaze {
    public static void main(String[] args) {
        int[][] arr = {{0,0,0},{1,1,0},{1,1,0}};
        System.out.println(shortestPathBinaryMatrix(arr));
    }
    static int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1) return -1;
        Queue<pair8> q = new LinkedList<>();
        int[][] distance = new int[n][n];
        for(int[] i : distance) Arrays.fill(i,-1);
        distance[0][0] = 0;
        q.add(new pair8(0,0));
        while(!q.isEmpty()) {
            pair8 p = q.poll();
            int row = p.row;
            int col = p.col;
            for(int i = -1; i <= 1; i++) {
                for(int j = -1; j <= 1; j++) {
                    int nrow = row + i;
                    int ncol = col + j;
                    if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < n && grid[nrow][ncol] == 0 && distance[nrow][ncol] == -1) {
                        distance[nrow][ncol] = distance[row][col] + 1;
                        q.add(new pair8(nrow,ncol));
                    }
                }
            }
        }
        System.out.println(Arrays.deepToString(distance));
        if(distance[n-1][n-1] == -1) return -1;
        return distance[n-1][n-1] + 1;
    }
}
