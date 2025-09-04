package r_graph.b_topological;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class g_AlienDictionary {
    public static void main(String[] args) {
        String[] arr = {"baa","abcd","abca","cab","cad"};
        System.out.println(findOrder(arr, 5, 4));
    }
    static String findOrder(String[] dict, int n, int k) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < k; i++) adj.add(new ArrayList<>());
        for(int i = 1; i < n; i++) {
            String s1 = dict[i - 1];
            String s2 = dict[i];
            int len = Math.min(s1.length(),s2.length());
            int j = 0;
            while(j < len) {
                if(s1.charAt(j) != s2.charAt(j)) {
                    adj.get(s1.charAt(j)-'a').add(s2.charAt(j)-'a');
                    break;
                }
                j++;
            }
        }
        int[] in = new int[k];
        for(List<Integer> list : adj) {
            for(int j : list) {
                in[j]++;
            }
        }
        String ans = "";
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < k; i++) {
            if(in[i] == 0) q.add(i);
        }
        while(!q.isEmpty()) {
            int temp = q.poll();
            ans += (char)(temp+'a');
            for(int i : adj.get(temp)) {
                in[i]--;
                if(in[i] == 0) q.add(i);
            }
        }
        if(ans.length() != k) return "";
        return ans;
    }
}
