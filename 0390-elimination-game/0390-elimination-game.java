class Solution {
    public int lastRemaining(int n) {
        int head=1,step=1,rem=n;
        boolean lefttoright=true;
        while(rem>1){
            if(lefttoright || rem%2==1){
                head+=step;
            }
            rem/=2;
            step*=2;
            lefttoright=!lefttoright;
        }
        return head;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna