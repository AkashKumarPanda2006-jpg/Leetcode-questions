
import java.util.*;

class Solution {

    public int[] sortItems(
        int n,
        int m,
        int[] group,
        List<List<Integer>> beforeItems
    ) {

        // Step 1: Give every ungrouped item a unique group.
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create group and item structures.
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Step 3: Build both dependency graphs.
        for (int i = 0; i < n; i++) {

            for (int j : beforeItems.get(i)) {

                if (group[i] == group[j]) {

                    // Same group: item-level dependency.
                    itemGraph.get(j).add(i);
                    itemIndegree[i]++;

                } else {

                    // Different groups: group-level dependency.
                    groupGraph.get(group[j]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Topologically sort groups.
        List<Integer> allGroups = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            allGroups.add(i);
        }

        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree, allGroups);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Step 5: Sort items inside each group.
        List<Integer> answer = new ArrayList<>();

        for (int g : groupOrder) {

            List<Integer> items = groupItems.get(g);

            List<Integer> itemOrder =
                topoSort(itemGraph, itemIndegree, items);

            // A cycle exists inside this group.
            if (itemOrder.size() != items.size()) {
                return new int[0];
            }

            answer.addAll(itemOrder);
        }

        // Convert List<Integer> to int[].
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = answer.get(i);
        }

        return result;
    }

    // Kahn's Algorithm
    private List<Integer> topoSort(
        List<List<Integer>> graph,
        int[] indegree,
        List<Integer> nodes
    ) {

        Queue<Integer> queue = new LinkedList<>();

        // Only consider the nodes belonging to this graph/group.
        for (int node : nodes) {
            if (indegree[node] == 0) {
                queue.offer(node);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {

            int node = queue.poll();
            order.add(node);

            for (int neighbor : graph.get(node)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return order;
    }
}
