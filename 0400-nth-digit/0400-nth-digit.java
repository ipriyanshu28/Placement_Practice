class Solution {
    public int findNthDigit(int n) {
        long rem = n;
        long digitLength = 1;
        long count = 9;
        long start = 1;
        while (rem > digitLength * count) {
            rem -= digitLength * count;
            digitLength++;
            count *= 10;
            start *= 10;
        }
        long num = start + (rem - 1) / digitLength;
        int digitIndex = (int) ((rem - 1) % digitLength);
        return Long.toString(num).charAt(digitIndex) - '0';
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna