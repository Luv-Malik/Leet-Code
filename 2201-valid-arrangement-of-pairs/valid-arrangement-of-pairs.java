import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        int startNode = pairs[0][0];
        for (int u : outDegree.keySet()) {
            int out = outDegree.getOrDefault(u, 0);
            int in = inDegree.getOrDefault(u, 0);
            if (out - in == 1) {
                startNode = u;
                break;
            }
        }

        List<int[]> reversedEdges = new ArrayList<>(pairs.length);
        Deque<Integer> nodeStack = new ArrayDeque<>();
        Deque<Integer> edgeStartStack = new ArrayDeque<>();
        nodeStack.push(startNode);

        while (!nodeStack.isEmpty()) {
            int curr = nodeStack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                int next = neighbors.removeFirst();
                nodeStack.push(next);
                edgeStartStack.push(curr);
            } else {
                nodeStack.pop();
                if (!edgeStartStack.isEmpty()) {
                    int prev = edgeStartStack.pop();
                    reversedEdges.add(new int[]{prev, curr});
                }
            }
        }

        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            result[i] = reversedEdges.get(pairs.length - 1 - i);
        }
        return result;
    }
}