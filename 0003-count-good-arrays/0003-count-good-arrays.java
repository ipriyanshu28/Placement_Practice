class Solution {
    public int countGoodArrays(int[] nums) {
        int n =nums.length;
        int MOD=1_000_000_007;
        int[] extreme=nums;
        long[] dp=new long[102];
        for(int i=1;i<=extreme[0];i++){
            dp[i]=1;
        }
        for(int i=1;i<n;i++){
            long[] nextdp=new long[102];
            int limit=extreme[i];
            for(int j=1;j<=limit;j++){
                nextdp[j]=(dp[j-1]+dp[j]+dp[j+1])%MOD;
            }
            dp=nextdp;
        }
        long total=0;
        for(int i=1;i<=extreme[n-1];i++){
            total=(total+dp[i])%MOD;
        }
    return (int)total;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna