class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int[] current = nums;
        for(int step = 0; step < k; step++){
            int[] updated = current.clone();
            for(int i = 0; i < n; i++){
                int delta = 0;
                if(i > 0&&current[i]>current[i-1]){
                    delta++;
                }
                if(i<n-1&&current[i]<=current[i+1]){
                    delta--;
                }
                updated[i] += delta;
            }
            current=updated;
        }

        return current;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna