class Solution {
    public int lengthLongestPath(String input) {
        String[] lines=input.split("\n");
        int[] pathlen=new int[lines.length+1];
        int maxlen=0;
        for(String line : lines){
            int depth=0;
            while(depth<line.length() && line.charAt(depth)=='\t'){
                depth++;
            }
            int namelen=line.length()-depth;
            int curlen=pathlen[depth]+namelen+(depth>0?1:0);
            if(line.indexOf('.',depth) != -1){
                maxlen=Math.max(maxlen,curlen);
            }
            else{
                pathlen[depth+1]=curlen;
            }
        }
        return maxlen;
    }
}
        
 

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna