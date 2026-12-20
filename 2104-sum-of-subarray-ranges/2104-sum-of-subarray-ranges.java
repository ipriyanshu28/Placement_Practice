class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMax = 0;
        long sumMin = 0;
        int[] stack = new int[n];
        int top = -1;
        for (int i = 0; i <= n; i++) {
            int cur = (i == n) ? Integer.MAX_VALUE : nums[i];
            while (top >= 0 && nums[stack[top]] <= cur) {
                int mid = stack[top--];
                int left = (top < 0) ? -1 : stack[top];
                sumMax += (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack[++top] = i;
        }
        top = -1;
        for (int i = 0; i <= n; i++) {
            int cur = (i == n) ? Integer.MIN_VALUE : nums[i];
            while (top >= 0 && nums[stack[top]] >= cur) {
                int mid = stack[top--];
                int left = (top < 0) ? -1 : stack[top];
                sumMin += (long) nums[mid] * (mid - left) * (i - mid);
            }
            stack[++top] = i;
        }

        return sumMax - sumMin;
    }
}
    

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna