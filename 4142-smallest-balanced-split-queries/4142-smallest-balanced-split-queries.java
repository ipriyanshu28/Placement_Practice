class Solution {
    public int[] balancedSplits(String s, String[] queries) {
        int n=s.length();
        int[] first=new int[26];int[] last=new int[26];
        Arrays.fill(first,-1);
        Arrays.fill(last,-1);
        for(int i=0;i<n;i++){
            int ch=s.charAt(i)-'a';
            if(first[ch]==-1){
                first[ch] = i;
            }
            last[ch] = i;
        }
        int[][] memo=new int[26][26];
        for(int[] row : memo){
            Arrays.fill(row,-2);
        }
        int q=queries.length;
        int[] ans=new int[q];

        for(int idx=0;idx<q;idx++){
            int c=queries[idx].charAt(0)-'a';
            int d=queries[idx].charAt(1)-'a';
            if(memo[c][d]!=-2){
                ans[idx] = memo[c][d];
                continue;
            }
            int lo=0,hi=n-2;
            int candidate=-1;

            while(lo<=hi){
                int mid=lo+(hi-lo)/2;
                int leftCount=0;
                int rightCount=0;
                for(int ch=c;ch<=d;ch++){
                    if(first[ch]!=-1){
                        if(first[ch]<=mid){
                            leftCount++;
                        }
                        if(last[ch]>mid){
                            rightCount++;
                        }
                    }
                }
                if(leftCount>=rightCount){
                    candidate=mid;
                    hi=mid-1;
                } 
                else{
                    lo=mid+1;
                }
            }
            int res=-1;
            if(candidate != -1){
                int leftCount=0;
                int rightCount=0;
                for(int ch=c;ch<=d;ch++){
                    if(first[ch]!=-1){
                        if(first[ch]<=candidate){
                            leftCount++;
                        }
                        if(last[ch]>candidate){
                            rightCount++;
                        }
                    }
                }
                if(leftCount==rightCount){
                    res=candidate;
                }
            }
            memo[c][d]=res;
            ans[idx]=res;
        }
        return ans;   
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna