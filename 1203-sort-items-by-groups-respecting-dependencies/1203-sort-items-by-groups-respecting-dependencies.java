class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems){
        int nextGroupId = m;
        for (int i = 0; i < n;i++){
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        List<Set<Integer>> groupGraph = new ArrayList<>(nextGroupId);
        int[] groupIndegree = new int[nextGroupId];
        for (int i = 0; i < nextGroupId; i++) {
            groupGraph.add(new HashSet<>());
        }
        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;
                int prevGroup = group[prev];
                if (prevGroup != currGroup && groupGraph.get(prevGroup).add(currGroup)) {
                    groupIndegree[currGroup]++;
                }
            }
        }
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        if (itemOrder.size() < n) {
            return new int[0];
        }
        List<List<Integer>> setAdj = new ArrayList<>(nextGroupId);
        for (int i = 0; i < nextGroupId; i++) {
            setAdj.add(new ArrayList<>(groupGraph.get(i)));
        }
        List<Integer> groupOrder = topoSort(setAdj, groupIndegree, nextGroupId);
        if (groupOrder.size() < nextGroupId) {
            return new int[0];
        }
        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int item : itemOrder) {
            groupedItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }
        int[] result = new int[n];
        int idx = 0;
        for (int grp : groupOrder) {
            List<Integer> itemsInGroup = groupedItems.get(grp);
            if (itemsInGroup != null) {
                for (int item : itemsInGroup) {
                    result[idx++] = item;
                }
            }
        }
        return result;
    }
    private List<Integer> topoSort(List<List<Integer>> adj, int[] indegree, int totalNodes) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < totalNodes; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        List<Integer> order = new ArrayList<>(totalNodes);
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for(int v : adj.get(u)){
                if(--indegree[v] == 0){
                    queue.offer(v);
                }
            }
        }
        return order;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna