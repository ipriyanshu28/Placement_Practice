class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> indexmap=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            indexmap.put(nums[i],i);
        }
        for(int[] op : operations){
            int oldVal=op[0];
            int newVal=op[1];
            int idx=indexmap.remove(oldVal);
            nums[idx]=newVal;
            indexmap.put(newVal,idx);
        }
        return nums;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna