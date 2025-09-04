package r_graph.a_grids;
import java.util.Arrays;

public class f_SurroundedRegions {
    public static void main(String[] args) {
        char[][] arr = {{'X','X','X','X'},{'X','O','O','X'},{'X','X','O','X'},{'X','O','X','X'}};
        solve(arr);
        System.out.println(Arrays.deepToString(arr));
    }
    static void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;
        int[] delRow = {0,-1,0,1};
        int[] delCol = {-1,0,1,0};
        boolean[][] vis = new boolean[n][m];
        for(int i = 0; i < m; i++) {
            if(board[0][i] == 'O' && !vis[0][i]) dfs(n,m,board,0,i,delRow,delCol,vis);
            if(board[n-1][i] == 'O' && !vis[n-1][i]) dfs(n,m,board,n-1,i,delRow,delCol,vis);
        }
        for(int i = 0; i < n; i++) {
            if(board[i][0] == 'O' && !vis[i][0]) dfs(n,m,board,i,0,delRow,delCol,vis);
            if(board[i][m-1] == 'O' && !vis[i][m-1]) dfs(n,m,board,i,m-1,delRow,delCol,vis);
        }
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(board[i][j] == 'O' && !vis[i][j]) board[i][j] = 'X';
            }
        }
    }
    static void dfs(int n,int m,char[][] board,int row,int col,int[] delRow,int[] delCol,boolean[][] vis) {
        vis[row][col] = true;
        for(int i = 0; i < 4; i++) {
            int nrow = row + delRow[i];
            int ncol = col + delCol[i];
            if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && board[nrow][ncol] == 'O' && !vis[nrow][ncol]) {
                dfs(n,m,board,nrow,ncol,delRow,delCol,vis);
            }
        }
    }
}
