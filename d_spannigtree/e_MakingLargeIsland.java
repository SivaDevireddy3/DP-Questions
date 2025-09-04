package r_graph.d_spannigtree;

import java.util.HashSet;

public class e_MakingLargeIsland {
    public static void main(String[] args) {
        int[][] arr = {{1,0,1,0},{0,0,0,1},{1,0,1,0},{0,1,1,1}};
        System.out.println(largestIsland(arr));
    }
    static int largestIsland(int[][] grid) {
        int n = grid.length;
        DisjointSet obj = new DisjointSet(n * n);
        int[] delRow = {0,-1,0,1};
        int[] delCol = {-1,0,1,0};
        int countOnes = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 1) {
                    countOnes++;
                    for(int it = 0; it < 4; it++) {
                        int nrow = i + delRow[it];
                        int ncol = j + delCol[it];
                        if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < n && grid[nrow][ncol] == 1) {
                            int sum1 = i * n + j;
                            int sum2 = nrow * n + ncol;
                            if(obj.findUltimateParent(sum1) != obj.findUltimateParent(sum2)) {
                                obj.unionBySize(sum1,sum2);
                            }
                        }
                    }
                }
            }
        }
        if(countOnes == n * n) return n * n;
        int ans = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 0) {
                    HashSet<Integer> set = new HashSet<>();
                    for(int it = 0; it < 4; it++) {
                        int nrow = i + delRow[it];
                        int ncol = j + delCol[it];
                        if(nrow >= 0 && nrow < n && ncol >= 0 && ncol < n && grid[nrow][ncol] == 1) {
                            set.add(obj.findUltimateParent(nrow * n + ncol));
                        }
                    }
                    int sum = 0;
                    for(int it : set) sum += obj.size[it];
                    ans = Math.max(ans,sum + 1);
                }
            }
        }
        return ans;
    }
}
