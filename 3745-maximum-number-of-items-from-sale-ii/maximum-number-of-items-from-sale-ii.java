import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxF = 0;

        for (int[] item : items) {
            maxF = Math.max(maxF, item[0]);
        }

        int[] freq = new int[maxF + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Count how many item factors are divisible by each factor
        int[] divisible = freq.clone();

        for (int f = 1; f <= maxF; f++) {
            for (int j = 2 * f; j <= maxF; j += f) {
                divisible[f] += freq[j];
            }
        }

        // Number of free-item opportunities for each factor
        int[] gain = new int[maxF + 1];

        for (int f = 1; f <= maxF; f++) {
            gain[f] = divisible[f] - 1;
        }

        // Sort by price
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        int minPrice = items[0][1];
        long remaining = budget;
        long bonusItems = 0;

        // Greedily purchase bonus-eligible items
        for (int[] item : items) {
            int f = item[0];
            int price = item[1];

            if (price > 2L * minPrice) {
                break;
            }

            int available = gain[f];

            if (available <= 0 || remaining < price) {
                continue;
            }

            long buy = Math.min(available, remaining / price);

            remaining -= buy * price;
            bonusItems += buy;
        }

        // Use remaining budget to buy the cheapest items
        return (int) (2 * bonusItems + remaining / minPrice);
    }
}