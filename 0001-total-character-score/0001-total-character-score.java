class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq=new int[26];
        for(int i=0;i<word.length();i++){
            freq[word.charAt(i)-'a']++;
        }
        int totalscore=0;
        for(int i=0;i<chars.length();i++){
            int charidx=chars.charAt(i)-'a';
            totalscore+=Math.min(freq[charidx],limits[i]);
        }
        return totalscore;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna