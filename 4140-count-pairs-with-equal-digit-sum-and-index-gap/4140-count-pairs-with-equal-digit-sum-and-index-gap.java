class Solution {
    public long countPairs(int[] nums, int d) {
        int n=nums.length;
        long ans=0;
        Map<Integer,Long> freq = new HashMap<>();
        for(int j=0;j<n;j++){
            if(j>=d){
                int leftSum = getDigitSum(nums[j-d]);
                freq.put(leftSum,freq.getOrDefault(leftSum,0L)+1L);
            }
            int curSum = getDigitSum(nums[j]);
            ans += freq.getOrDefault(curSum, 0L);
        }
        return ans;
    }
    private int getDigitSum(int x){
        int sum=0;
        while(x>0){
            sum += x%10;
            x /= 10;
        }
        return sum;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna