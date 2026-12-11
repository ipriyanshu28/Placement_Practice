class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int noReplace = 0;
        int oneReplace = 0;

        for (int j = 0; j < m; j++) {
            char c = t.charAt(j);
            int nextOne = oneReplace;
            if (oneReplace < n && s.charAt(oneReplace) == c) {
                nextOne = Math.max(nextOne, oneReplace + 1);
            }
            nextOne = Math.max(nextOne, Math.min(n, noReplace + 1));

            if (noReplace < n && s.charAt(noReplace) == c) {
                noReplace++;
            }
            oneReplace = nextOne;
        }

        return oneReplace >= n;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna