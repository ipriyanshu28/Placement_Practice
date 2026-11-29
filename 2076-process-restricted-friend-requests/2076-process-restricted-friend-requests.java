class Solution {
    private int[] parent;
    private int[] rank;
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent=new int[n];
        rank=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        boolean[] ans = new boolean[requests.length];
        for (int i=0;i<requests.length;i++){
            int u = requests[i][0];
            int v = requests[i][1];
            int rootU = find(u);
            int rootV = find(v);
            if(rootU == rootV){
                ans[i] = true;
                continue;
            }
            boolean canMerge = true;
            for(int[] res : restrictions){
                int rootX = find(res[0]);
                int rootY = find(res[1]);
                if((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)){
                    canMerge = false;
                    break;
                }
            }
            if(canMerge){
                union(rootU, rootV);
                ans[i] = true;
            } 
            else{
                ans[i] = false;
            }
        }
        return ans;
    }
    private int find(int x){
        if(parent[x] != x){
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    private void union(int rootA, int rootB){
        if(rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } 
        else if(rank[rootA] > rank[rootB]){
            parent[rootB] = rootA;
        } 
        else{
            parent[rootB] = rootA;
            rank[rootA]++;
        } 
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna