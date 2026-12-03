import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Step 1: give each ungrouped item its own unique group
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        // Step 2: build graphs
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[groupId];
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[groupId];

        for (int i = 0; i < n; i++) itemGraph[i] = new ArrayList<>();
        for (int i = 0; i < groupId; i++) groupGraph[i] = new ArrayList<>();

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                // item edge: prev -> curr
                itemGraph[prev].add(curr);
                itemIndegree[curr]++;

                // group edge only if they belong to different groups
                if (group[prev] != group[curr]) {
                    groupGraph[group[prev]].add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        // Step 3: topological sort on both graphs
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, groupId);

        // cycle detected
        if (itemOrder.isEmpty() || groupOrder.isEmpty()) {
            return new int[0];
        }

        // Step 4: bucket items by group, preserving item topological order
        Map<Integer, List<Integer>> groupToItems = new HashMap<>();
        for (int item : itemOrder) {
            groupToItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // Step 5: output groups in group topological order
        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> items = groupToItems.get(g);
            if (items == null) continue; // group with no items (possible for ids < m)
            for (int item : items) {
                result[idx++] = item;
            }
        }
        return result;
    }

    // Kahn's algorithm; returns empty list if a cycle exists
    private List<Integer> topoSort(List<Integer>[] graph, int[] indegree, int size) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) queue.offer(i);
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph[node]) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return order.size() == size ? order : new ArrayList<>();
    }
}