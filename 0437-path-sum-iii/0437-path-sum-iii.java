/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int pathSum(TreeNode root, int targetSum) {
        java.util.Map<Long, Integer> prefixCount = new java.util.HashMap<>();
        prefixCount.put(0L, 1);
        return dfs(root, 0L, targetSum, prefixCount);
    }
    private int dfs(TreeNode node, long currSum, long targetSum, java.util.Map<Long, Integer> prefixCount) {
        if (node == null) {
            return 0;
        }
        currSum += node.val;
        int count = prefixCount.getOrDefault(currSum - targetSum, 0);
        prefixCount.put(currSum, prefixCount.getOrDefault(currSum, 0) + 1);
        count += dfs(node.left, currSum, targetSum, prefixCount);
        count += dfs(node.right, currSum, targetSum, prefixCount);
        prefixCount.put(currSum, prefixCount.get(currSum) - 1);
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna