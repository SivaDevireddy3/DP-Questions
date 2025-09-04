package r_graph.a_grids;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

class pair4 {
    int row;
    int col;
    int dist;
    pair4(int row,int col,int dist) {
        this.row = row;
        this.col = col;
        this.dist = dist;
    }
}
public class e_NearestZero {
    public static void main(String[] args) {
        int[][] arr = {{0,1,0},{0,0,1},{0,1,1}};
        System.out.println(Arrays.deepToString(updateMatrix(arr)));
    }
    static int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        boolean[][] vis = new boolean[n][m]; //Without visited array can also be solved using the ans array
        int[][] ans = new int[n][m];
        Queue<pair4> q = new LinkedList<>();
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(mat[i][j] == 0) q.add(new pair4(i,j,0));
            }
        }
        int[] delRow = {0,-1,0,1};
        int[] delCol = {-1,0,1,0};
        while(!q.isEmpty()) {
            pair4 p = q.poll();
            int row = p.row;
            int col = p.col;
            int dist = p.dist;
            for(int it = 0; it < 4; it++) {
                int nrow = row + delRow[it];
                int ncol = col + delCol[it];
                if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m && mat[nrow][ncol] == 1 && !vis[nrow][ncol]) {
                    ans[nrow][ncol] = dist + 1;
                    vis[nrow][ncol] = true;
                    q.add(new pair4(nrow,ncol,dist+1));
                }
            }
        }
        return ans;
    }
}
