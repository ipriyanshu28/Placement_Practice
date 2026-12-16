class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int adults = numAdults;
        int children = numChildren + 1;
        int time = 0;
        while (true) {
            int cTake = Math.min(8, children);
            int aTake = Math.min(4, adults);
            int unusedFromChildren = 8 - cTake;
            int unusedFromAdults = 4 - aTake;
            int extraForChildren = Math.min(children - cTake, unusedFromAdults);
            int extraForAdults = Math.min(adults - aTake, unusedFromChildren);
            int totalChildrenServed = cTake + extraForChildren;
            int totalAdultsServed = aTake + extraForAdults;
            if (children <= totalChildrenServed) {
                return time;
            }
            children -= totalChildrenServed;
            adults -= totalAdultsServed;
            time += 5;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna