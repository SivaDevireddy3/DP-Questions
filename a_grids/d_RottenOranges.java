package r_graph.a_grids;

import java.util.LinkedList;
import java.util.Queue;

class pair2{
    int row;
    int col;
    int time;
    pair2(int i,int j,int k){
        row = i;
        col = j;
        time = k;
    }
}
public class d_RottenOranges {
    public static void main(String[] args) {
        int[][] grid = {{2,1,1},{1,1,0},{0,1,1}};
        System.out.println(orangesRotting(grid));
    }
    static int orangesRotting(int[][] grid) {
        Queue<pair2> q = new LinkedList<>();
        int n = grid.length;
        int m = grid[0].length;
        int cntFresh = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 2) q.add(new pair2(i,j,0));
                else if(grid[i][j] == 1) cntFresh++;
            }
        }
        int[] delRow = {-1,0,1,0};
        int[] delCol = {0,1,0,-1};
        int maxTime = 0;
        int count = 0;
        while(!q.isEmpty()){
            pair2 p = q.poll();
            int row = p.row;
            int col = p.col;
            int time = p.time;
            maxTime = Math.max(maxTime,time);
            for(int i = 0; i < 4; i++){
                int nrow = row + delRow[i];
                int ncol = col + delCol[i];
                if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && grid[nrow][ncol] == 1){
                    q.add(new pair2(nrow,ncol,time + 1));
                    count++;
                    grid[nrow][ncol] = 2;
                }
            }
        }
        if(count != cntFresh) return -1;
        return maxTime;
    }
}
