class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        int distinct = 0;
        for (int f : freq) {
            if (f > 0) distinct++;
        }
        int excess = distinct - k;
        if (excess <= 0) return 0;
        java.util.Arrays.sort(freq);
        int deletions = 0;
        for (int f : freq) {
            if (f == 0) continue;
            deletions += f;
            excess--;
            if (excess == 0) break;
        }
        return deletions;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna