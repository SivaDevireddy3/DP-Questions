package r_graph.d_spannigtree;

import java.util.ArrayList;
import java.util.List;

public class d_IslandsOnlineQueries {
    public static void main(String[] args) {
        int[][] q = {{1,1},{0,1},{3,3},{3,4}};
        System.out.println(numOfIslands(4,5,q));
    }
    static List<Integer> numOfIslands(int rows, int cols, int[][] operators) {
        DisjointSet obj = new DisjointSet(rows * cols);
        List<Integer> ans = new ArrayList<>();
        boolean[][] vis = new boolean[rows][cols];
        int[] delRow = {0,-1,0,1};
        int[] delCol = {-1,0,1,0};
        int count = 0;
        for(int[] i : operators) {
            int row = i[0];
            int col = i[1];
            if(vis[row][col]) {
                ans.add(count);
                continue;
            }
            vis[row][col] = true;
            count++;
            for(int it = 0; it < 4; it++) {
                int nrow = row + delRow[it];
                int ncol = col + delCol[it];
                if(nrow >= 0 && nrow < rows && ncol >= 0 && ncol < cols && vis[nrow][ncol]) {
                    int node1 = row * cols + col;
                    int node2 = nrow * cols + ncol;
                    if(obj.findUltimateParent(node1) != obj.findUltimateParent(node2)) {
                        count--;
                        obj.unionBySize(node1,node2);
                    } 
                }
            }
            ans.add(count);
        }
        return ans;
    }
}
