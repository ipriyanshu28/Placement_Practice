class Solution {
    public int longestArithmetic(int[] nums) {
        int n=nums.length;
        if(n<=2)return n;
        int[] leftlen=new int[n];
        int[] leftdif=new int[n];
        leftlen[0]=1;
        for(int i=1;i<n;i++){
            int d=nums[i]-nums[i-1];
            if(i>=2 && nums[i-1]-nums[i-2]==d){
                leftlen[i]=leftlen[i-1]+1;
            }
            else{
                leftlen[i]=2;
            }
            leftdif[i]=d;
        }
        int[]rightlen=new int[n];
        int[] rightdif=new int[n];
        rightlen[n-1]=1;
        for(int i=n-2;i>=0;i--){
            int d=nums[i+1]-nums[i];
            if(i+2<n && nums[i+2]-nums[i+1]==d){
                rightlen[i]=rightlen[i+1]+1;
            }
            else{
                rightlen[i]=2;
            }
            rightdif[i]=d;
        }
        int ans=2;
        for(int i=0;i<n;i++){
            ans=Math.max(ans,Math.min(n,leftlen[i]+1));
            ans=Math.max(ans,Math.min(n,rightlen[i]+1));
        }
        for(int i=1;i<n-1;i++){
            int span=nums[i+1]-nums[i-1];
            if(span%2==0){
                int d=span/2;
                int l=(i - 1 >= 1 && leftdif[i - 1] == d) ? leftlen[i - 1] : 1;
                int r=(i + 1 < n - 1 && rightdif[i + 1] == d) ? rightlen[i + 1] : 1;
                ans=Math.max(ans,l+r+1);
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna