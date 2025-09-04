package r_graph.a_grids;

import java.util.HashSet;

public class h_DistinctIslands {
    public static void main(String[] args) {
        int[][] arr = {{1,1,0,0,0},{1,1,0,0,0},{0,0,0,0,0},{0,0,0,1,1},{0,0,0,1,1}};
        System.out.println(countDistinctIslands(arr));
    }
    static int countDistinctIslands(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[] delRow = {0,-1,0,1};
        int[] delCol = {-1,0,1,0};
        boolean[][] vis = new boolean[n][m];
        HashSet<String> set = new HashSet<>();
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == 1 && !vis[i][j]) {
                    String[] arr = new String[1];
                    dfs(n,m,grid,vis,i,j,delRow,delCol,arr,i,j);
                    set.add(arr[0]);
                }
            }
        }
        System.out.println(set);
        return set.size();
    }
    static void dfs(int n,int m,int[][] grid,boolean[][] vis,int row,int col,int[] delRow,int[] delCol,String[] arr,int oRow,int oCol) {
        vis[row][col] = true;
        arr[0] += ":" + (oRow - row) + (oCol - col);
        for(int i = 0; i < 4; i++) {
            int nrow = row + delRow[i];
            int ncol = col + delCol[i];
            if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && grid[nrow][ncol] == 1 && !vis[nrow][ncol]) {
                dfs(n,m,grid,vis,nrow,ncol,delRow,delCol,arr,oRow,oCol);
            }
        }
    }
}
