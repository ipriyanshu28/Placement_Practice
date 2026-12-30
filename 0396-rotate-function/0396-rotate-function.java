class Solution {
    public int maxRotateFunction(int[] nums) {
        int n = nums.length;
        long sum = 0;
        long current = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            current += (long) i * nums[i];
        }
        long max = current;
        for (int k = 1; k < n; k++) {
            current = current + sum - (long) n * nums[n - k];
            if (current > max) {
                max = current;
            }
        }
        return (int) max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna