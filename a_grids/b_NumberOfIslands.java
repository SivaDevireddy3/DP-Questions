package r_graph.a_grids;

import java.util.LinkedList;
import java.util.Queue;
class pair1{
    int first;
    int sec;
    pair1(int i,int j) {
        first = i;
        sec = j;
    }
}
public class b_NumberOfIslands {
    public static void main(String[] args) {
        char[][] ch = {{'0','1','1','1','0','0','0'},{'0','0','1','1','0','1','0'}};
        System.out.println(numIslands(ch));
    }
    static int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        int count = 0;
        for(int i = 0; i < n; i++) {
           for(int j = 0; j < m; j++) {
            if(grid[i][j] == '1' && vis[i][j] == false){
                bfs(grid,vis,i,j);
                count++;
            }
           }
        }
        return count;
    }
    static void bfs(char[][] grid,boolean[][] vis,int row,int col){
        int n = grid.length;
        int m = grid[0].length;
        vis[row][col] = true;
        Queue<pair1> q = new LinkedList<>();
        q.add(new pair1(row,col));
        while(!q.isEmpty()) {
            int first = q.peek().first;
            int sec = q.peek().sec;
            q.remove();
            for(int i = -1; i <= 1; i++){
                for(int j = -1; j <= 1; j++){
                    int nrow = first + i;
                    int ncol = sec + j;
                    if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < m){
                        if(vis[nrow][ncol] == false && grid[nrow][ncol] == '1'){
                            vis[nrow][ncol] = true;
                            q.add(new pair1(nrow,ncol));
                        }
                    }
                }
            }
        }
    }
}
