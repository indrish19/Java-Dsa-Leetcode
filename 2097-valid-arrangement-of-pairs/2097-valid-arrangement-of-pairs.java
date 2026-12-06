
import java.util.*;

class Solution {

    Map<Integer, Deque<Integer>> graph = new HashMap<>();
    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        
        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            graph.putIfAbsent(u, new ArrayDeque<>());
            graph.get(u).offerLast(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }


        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

      
        dfs(start);

      
        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    void dfs(int node) {

        while (graph.containsKey(node) &&
               !graph.get(node).isEmpty()) {

            int next = graph.get(node).pollLast();

            dfs(next);
        }

        path.add(node);
    }
}
