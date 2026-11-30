package javaDsaProblems;

import java.util.*;

public class leetcode841 {
    
}

class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {

        int n = rooms.size();
        boolean[] visited = new boolean[n];

        Queue<Integer> queue = new ArrayDeque<>();
        
        visited[0] = true;
        queue.offer(0);
        int visitedCount = 0;

        while (!queue.isEmpty()) {
            int room = queue.poll();
            visitedCount++;
            for (int key : rooms.get(room)) {
                if (!visited[key]) {
                    visited[key] = true;
                    queue.offer(key);
                }
            }
        }
        return visitedCount == n;
    }
}