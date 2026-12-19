class Solution {
    public int countSubarrays(int[] nums) {
        int[] pair=nums;
        Map<Integer,Integer> seen=new HashMap<>();
        int validcounter=0;
        for(int n:pair){
            if(seen.containsKey(n)){
                validcounter++;
            }
            else{
                seen.put(n,1);
            }
        }
    return validcounter;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna