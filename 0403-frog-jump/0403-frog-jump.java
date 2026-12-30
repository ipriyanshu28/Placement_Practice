class Solution {
    private Map<Integer, Integer> posToIdx;
    private Boolean[][] memo;
    private int target;

    public boolean canCross(int[] stones) {
        int n = stones.length;
        if (stones[1] != 1) {
            return false;
        }
        for (int i = 1; i < n; i++) {
            if (stones[i] - stones[i - 1] > i) {
                return false;
            }
        }

        posToIdx = new HashMap<>(n * 2);
        for (int i = 0; i < n; i++) {
            posToIdx.put(stones[i], i);
        }

        target = stones[n - 1];
        memo = new Boolean[n][n + 1];
        return dfs(stones, 1, 1);
    }

    private boolean dfs(int[] stones, int idx, int lastJump) {
        if (stones[idx] == target) {
            return true;
        }
        if (memo[idx][lastJump] != null) {
            return memo[idx][lastJump];
        }

        int pos = stones[idx];
        for (int nextJump = lastJump - 1; nextJump <= lastJump + 1; nextJump++) {
            if (nextJump <= 0) {
                continue;
            }
            Integer nextIdx = posToIdx.get(pos + nextJump);
            if (nextIdx != null && dfs(stones, nextIdx, nextJump)) {
                return memo[idx][lastJump] = true;
            }
        }

        return memo[idx][lastJump] = false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna