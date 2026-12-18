class Solution {
    public List<Integer> lexicalOrder(int n) {
        List<Integer> res=new ArrayList<>(n);
        int curr=1;
        for(int i=0;i<n;i++){
            res.add(curr);
            if(curr*10<=n){
                curr *= 10;
            }
            else{
                while(curr%10 == 9 || curr+1>n){
                    curr /= 10;
                }
                curr++;
            }
        }
        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna