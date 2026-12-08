class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalsum = 0;
        for(int num : nums){
            totalsum += num;
        }
        long leftsum = 0;
        long mindif = Long.MAX_VALUE;
        int bestindex = 0;
        for(int i = 0; i < n; i++){
            leftsum += nums[i];
            long leftavg = leftsum / (i + 1);
            int rightcount = n - i - 1;
            long rightavg = (rightcount == 0) ? 0 : (totalsum - leftsum) / rightcount;
            long diff = Math.abs(leftavg - rightavg);
            if(diff < mindif){
                mindif = diff;
                bestindex = i;
            }
        }
        return bestindex;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna