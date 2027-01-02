class Solution {
    public int longestValidSubarray(int[] nums) {
        int[] na=nums;
        int n=na.length;
        if(n<2)return 0;
        long[] pr=new long[n+1];
        for(int i=0;i<n;i++){
            pr[i+1]=pr[i]+na[i];
        }
        for(int l=n;l>=2;l--){
            for(int i=0;i<=n-l;i++){
                int j=i+l-1;
                long sum=pr[j+1]-pr[i];
                if(sum%l==0){
                    long avg=sum/l;
                    boolean found=false;
                    for(int k=i;k<=j;k++){
                        if (na[k]==avg){
                            found=true;
                            break;
                        }
                    }
                    if(!found){
                        return l;
                    }
                }
            }
        }
        return 0;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna