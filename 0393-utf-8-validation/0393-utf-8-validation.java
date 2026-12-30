class Solution {
    public boolean validUtf8(int[] data) {
        int remaining = 0;

        for (int num : data) {
            int b = num & 0xFF;

            if (remaining == 0) {
                if ((b & 0x80) == 0) {
                    remaining = 0;
                } else if ((b & 0xE0) == 0xC0) {
                    remaining = 1;
                } else if ((b & 0xF0) == 0xE0) {
                    remaining = 2;
                } else if ((b & 0xF8) == 0xF0) {
                    remaining = 3;
                } else {
                    return false;
                }
            } else {
                if ((b & 0xC0) != 0x80) {
                    return false;
                }
                remaining--;
            }
        }
        return remaining == 0;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna