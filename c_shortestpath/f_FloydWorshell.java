package r_graph.c_shortestpath;

import java.util.Arrays;

public class f_FloydWorshell {
    public static void main(String[] args) {
        int[][] mat = {{0, 1, 43},{1, 0, 6}, {-1, -1, 0}};
        shortestDistance(mat);
        System.out.println(Arrays.deepToString(mat));
    }
    static void shortestDistance(int[][] mat) {
        int n = mat.length;
        for (int via = 0; via < n; via++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (mat[i][via] != -1 && mat[via][j] != -1) {
                        if (mat[i][j] == -1 || mat[i][via] + mat[via][j] < mat[i][j]) {
                            mat[i][j] = mat[i][via] + mat[via][j];
                        }
                    }
                }
            }
        }
    }
}
