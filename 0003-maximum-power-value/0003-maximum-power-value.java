class Solution {
    public int maximumPowerValue(int n) {
        int temp=n;
        long MOD=1_000_000_007L;
        if(temp==1)return 1;
        int b=1;
        double max=0.0;
        for(int i=2;i<=temp;i++){
            int j=temp-i;
            double curr=j*Math.log(i);
            if(curr>max){
                max=curr;
                b=i;
            }
        }
        return (int)modPow(b,temp-b,MOD);
    }
    private long modPow(long base,long exp,long mod){
        long sol=1;
        base%=mod;
        while(exp>0){
            if((exp&1)==1){
                sol=(sol*base)%mod;
            }
            base=(base*base)%mod;
            exp >>= 1;
        }
        return sol;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna