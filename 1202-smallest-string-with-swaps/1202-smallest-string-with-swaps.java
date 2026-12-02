
import java.util.*;

class Solution {

    int[] parent;
    int[] size;

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs
    ) {

        int n = s.length();

        parent = new int[n];
        size = new int[n];

        // Initialize DSU.
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Build connected components.
        for (List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);

            union(u, v);
        }

        // Group characters by component root.
        Map<Integer, PriorityQueue<Character>> map =
            new HashMap<>();

        for (int i = 0; i < n; i++) {

            int root = find(i);

            map.putIfAbsent(
                root,
                new PriorityQueue<>()
            );

            map.get(root).offer(s.charAt(i));
        }

        // Reconstruct lexicographically smallest string.
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {

            int root = find(i);

            char smallest = map.get(root).poll();

            result.append(smallest);
        }

        return result.toString();
    }

    private int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    private void union(int x, int y) {

        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) return;

        if (size[rootX] < size[rootY]) {
            parent[rootX] = rootY;
            size[rootY] += size[rootX];
        } else {
            parent[rootY] = rootX;
            size[rootX] += size[rootY];
        }
    }
}
