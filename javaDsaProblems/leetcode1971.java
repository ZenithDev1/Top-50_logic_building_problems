package javaDsaProblems;

import java.util.*;

public class leetcode1971 {
    
}

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        
        if(source==destination){
            return true;
        }

        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0;i < n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] e : edges){
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        boolean[] visited = new boolean[n];
        ArrayList<Integer> res = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        visited[source]=true;
        q.add(source);
        
        while(!q.isEmpty()){
            int node = q.poll();
            if(node == destination){
                return true;
            }
            for(int neighbour :adj.get(node)){
                if(!visited[neighbour]){
                    visited[neighbour]=true;
                    q.add(neighbour);
                }
            }
        }
        return false;
    }
}