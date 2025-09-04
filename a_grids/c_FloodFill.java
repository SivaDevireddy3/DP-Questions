package r_graph.a_grids;
import java.util.Arrays;

public class c_FloodFill {
    public static void main(String[] args) {
        int[][] arr = {{1,1,1},{1,1,0},{1,0,1}};
        arr = floodFill(arr, 1, 1, 2);
        for(int[] i : arr){
            System.out.println(Arrays.toString(i));
        }
    }
    static int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int[] delRow = {-1,0,1,0};
        int[] delCol = {0,1,0,-1};
        int temp = image[sr][sc];
        dfs(image,sr,sc,color,temp,delRow,delCol);
        return image;
    }
    static void dfs(int[][] image, int sr, int sc, int color,int temp,int[] delRow,int[] delCol){
        image[sr][sc] = color;
        for(int i = 0; i < 4; i++){
            int row = sr + delRow[i];
            int col = sc + delCol[i];
            if(row >= 0 && row < image.length && col >= 0 && col < image[0].length){
                if(image[row][col] == temp && image[row][col] != color){
                    dfs(image,row,col,color,temp,delRow,delCol);
                }
            }
        }
    }
}
