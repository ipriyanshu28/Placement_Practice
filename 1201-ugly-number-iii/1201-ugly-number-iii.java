class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2_000_000_000L;
        long lcmAB = lcm(a, b);
        long lcmBC = lcm(b, c);
        long lcmAC = lcm(a, c);
        long lcmABC = lcm(lcmAB, c);
        while(low<high){
            long mid=low+(high-low)/2;
            long count = countUgly(mid, a, b, c, lcmAB, lcmBC, lcmAC, lcmABC);
            if(count >= n){
                high = mid;
            }
            else 
            {
                low = mid + 1;
            }
        }
        return (int) low;
    }
    private long countUgly(long x, long a, long b, long c,
                           long lcmAB, long lcmBC, long lcmAC, long lcmABC) {
        return (x / a) + (x / b) + (x / c)
                - (x / lcmAB) - (x / lcmBC) - (x / lcmAC)
                + (x / lcmABC);
    }
    private long gcd(long x, long y){
        while (y != 0){
            long tmp = x % y;
            x = y;
            y = tmp;
        }
        return x;
    }
    private long lcm(long x, long y){
        return (x / gcd(x, y)) * y;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna