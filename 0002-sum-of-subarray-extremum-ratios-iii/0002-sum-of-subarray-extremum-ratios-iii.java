class Solution {
    public long extremumRatioSum(int[] nums) {
        int[] extreme=nums;long totalsum=0;
        long currentstreak=0;
        for(int i=0;i<extreme.length;i++){
            if(i>0 && extreme[i]==extreme[i-1]){
                currentstreak++;
            }
            else{
                currentstreak=1;
            }
            totalsum+=currentstreak;
        }
        return totalsum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna