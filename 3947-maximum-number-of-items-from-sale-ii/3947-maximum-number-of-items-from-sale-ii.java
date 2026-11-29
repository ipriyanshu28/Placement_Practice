import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        long minPrice = Long.MAX_VALUE;
        int maxFactor = 0;

        for (int[] item : items) {
            if (item[1] < minPrice) {
                minPrice = item[1];
            }
            if (item[0] > maxFactor) {
                maxFactor = item[0];
            }
        }

        long[] factorFreq = new long[maxFactor + 1];
        for (int[] item : items) {
            factorFreq[item[0]]++;
        }

        long[] multipleCount = new long[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            for (int mult = f; mult <= maxFactor; mult += f) {
                multipleCount[f] += factorFreq[mult];
            }
        }

        long[][] pairs = new long[n][2];
        int count = 0;
        for (int[] item : items) {
            long gain = multipleCount[item[0]] - 1;
            long price = item[1];
            if (gain > 0 && price < 2 * minPrice) {
                pairs[count][0] = price;
                pairs[count][1] = gain;
                count++;
            }
        }

        Arrays.sort(pairs, 0, count, Comparator.comparingLong(a -> a[0]));

        long remBudget = budget;
        long totalItems = 0;

        for (int i = 0; i < count; i++) {
            long price = pairs[i][0];
            long gain = pairs[i][1];
            if (remBudget < price) {
                break;
            }
            long take = Math.min(gain, remBudget / price);
            totalItems += take * 2;
            remBudget -= take * price;
        }

        totalItems += remBudget / minPrice;
        return (int) totalItems;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna