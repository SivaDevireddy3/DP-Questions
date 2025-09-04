package r_graph.a_grids;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

class pair6 {
    String string;
    int steps;
    pair6(String string,int steps) {
        this.string = string;
        this.steps = steps;
    }
}
public class i_WordLadder1 {
    public static void main(String[] args) {
        String beginWord = "hit";
        String endWord = "cog";
        List<String> list = new ArrayList<>();
        list.addAll(Arrays.asList("hot","dot","dog","lot","log","cog"));
        System.out.println(ladderLength(beginWord,endWord,list));
    }
    static int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> set = new HashSet<>();
        for(String s : wordList) set.add(s);
        if(!set.contains(endWord)) return 0;
        Queue<pair6> q = new LinkedList<>();
        q.add(new pair6(beginWord, 1));
        while(!q.isEmpty()) {
            pair6 p = q.poll();
            String s = p.string;
            int steps = p.steps;
            for(int i = 0; i < s.length(); i++) {
                StringBuilder sb = new StringBuilder(s);
                for(char ch = 'a'; ch <= 'z'; ch++) {
                    sb.replace(i,i+1,ch+"");
                    String k = sb.toString();
                    if(k.equals(endWord)) return steps + 1;
                    if(set.contains(sb.toString())) {
                        q.add(new pair6(sb.toString(),steps+1));
                        set.remove(sb.toString());
                    }
                }
            }
        }
        return 0;
    }
}
