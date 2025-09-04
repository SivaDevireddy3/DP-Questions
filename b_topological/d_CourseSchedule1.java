package r_graph.b_topological;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class d_CourseSchedule1 {
    public static void main(String[] args) {
        int[][] arr = {{1,0},{0,1}};
        System.out.println(canFinish(2, arr));
    }
    static boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        for(int[] i : prerequisites) adj.get(i[0]).add(i[1]);

        int[] in = new int[numCourses];
        for(List<Integer> i : adj) {
            for(int j : i) {
                in[j]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < in.length; i++) {
            if(in[i] == 0) q.add(i);
        }
        int count = 0;
        while(!q.isEmpty()) {
            int temp = q.poll();
            count++;
            for(int i : adj.get(temp)) {
                in[i]--;
                if(in[i] == 0) q.add(i);
            }
        }
        return count == numCourses;
    }
}
