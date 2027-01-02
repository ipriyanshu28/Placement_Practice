class Solution {
    public int scoresSum(int[] nums) {
        int sum=0;
        for(int num : nums){
            int[] freq=new int[10];
            int temp=Math.abs(num);
        while(temp>0){
            freq[temp%10]++;
            temp/=10;
        }
        for(int digit=0;digit<10;digit++){
            if(freq[digit]>=2){
                sum+=digit*freq[digit];
            }
        }
    }
    return sum;
}
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna