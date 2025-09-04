package r_graph.a_grids;

public class g_NumberOfEnclaves {
    public static void main(String[] args) {
        int[][] arr = {{0,0,0,0},{1,0,1,0},{0,1,1,0},{0,0,0,0}};
        System.out.println(numEnclaves(arr));
    }
    static int numEnclaves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[] delRow = {0,-1,0,1};
        int[] delCol = {-1,0,1,0};
        boolean[][] vis = new boolean[n][m];
        for(int i = 0; i < m; i++) {
            if(grid[0][i] == 1 && !vis[0][i]) dfs(n,m,grid,0,i,vis,delRow,delCol);
            if(grid[n-1][i] == 1 && !vis[n-1][i]) dfs(n,m,grid,n-1,i,vis,delRow,delCol);
        }
        for(int i = 0; i < n; i++) {
            if(grid[i][0] == 1 && !vis[i][0]) dfs(n,m,grid,i,0,vis,delRow,delCol);
            if(grid[i][m-1] == 1 && !vis[i][m-1]) dfs(n,m,grid,i,m-1,vis,delRow,delCol);
        }
        int count = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == 1 && !vis[i][j]) count++;
            }
        }
        return count;
    }
    static void dfs(int n,int m,int[][] grid,int row,int col,boolean[][] vis,int[] delRow,int[] delCol) {
        vis[row][col] = true;
        for(int i = 0; i < 4; i++) {
            int nrow = row + delRow[i];
            int ncol = col + delCol[i];
            if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && grid[nrow][ncol] == 1 && !vis[nrow][ncol]){
                dfs(n,m,grid,nrow,ncol,vis,delRow,delCol);
            }
        }
    }
}
