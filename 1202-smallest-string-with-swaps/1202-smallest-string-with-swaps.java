class Solution {
    private int[] parent;
    private int[] rank;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // 1. Union all swappable index pairs
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // 2. Group characters by their component's root in a min-heap
        Map<Integer, PriorityQueue<Character>> componentChars = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            componentChars.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }

        // 3. Reconstruct the string by polling the smallest char for each index's component
        StringBuilder result = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            int root = find(i);
            result.append(componentChars.get(root).poll());
        }

        return result.toString();
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path compression
        }
        return parent[x];
    }

    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX == rootY) return;

        // Union by rank
        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}