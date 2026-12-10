class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> idMap = new HashMap<>();
        int distinctCount = 0;
        for(int val : nums){
            if(!idMap.containsKey(val)){
                idMap.put(val, distinctCount++);
            }
        }
        if(distinctCount <= 1){
            return 0;
        }
        DSU dsu = new DSU(distinctCount);
        for (int i = 0; i < n / 2; i++) {
            int u = idMap.get(nums[i]);
            int v = idMap.get(nums[n - 1 - i]);
            if(u != v){
                dsu.union(u, v);
            }
        }
        return distinctCount - dsu.components;
    }
    private static class DSU{
        int[] parent;
        int[] rank;
        int components;
        DSU(int n){
            parent = new int[n];
            rank = new int[n];
            components = n;
            for(int i = 0; i < n; i++){
                parent[i] = i;
            }
        }
        int find(int x){
            if(parent[x] != x){
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }
        void union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra == rb) {
                return;
            }
            if(rank[ra] < rank[rb]) {
                parent[ra] = rb;
            } 
            else if (rank[ra] > rank[rb]){
                parent[rb] = ra;
            }
            else{
                parent[rb] = ra;
                rank[ra]++;
            }
            components--;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna