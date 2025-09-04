package r_graph.b_topological;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class e_CourseSchedule2 {
    public static void main(String[] args) {
        int[][] arr = {{1,0},{2,0},{3,1},{3,2}};
        System.out.println(Arrays.toString(findOrder(4, arr)));
    }
    static int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        for(int[] i : prerequisites) adj.get(i[1]).add(i[0]);

        int[] indeg = new int[numCourses];
        for(List<Integer> i : adj){
            for(int j : i){
                indeg[j]++;
            }
        }
        int[] ans = new int[numCourses];
        int index = 0;
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < indeg.length; i++){
            if(indeg[i] == 0) q.add(i);
        }
        while(!q.isEmpty()){
            int temp = q.remove();
            ans[index++] = temp;
            for(int i : adj.get(temp)){
                indeg[i]--;
                if(indeg[i] == 0){
                    q.add(i);
                }
            }
        }
        if(index != numCourses) return new int[]{};
        return ans;
    }
}
