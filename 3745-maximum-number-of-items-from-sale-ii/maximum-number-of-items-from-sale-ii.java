import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cnt = new int[n + 1];

        for (int[] item : items) {
            cnt[item[0]]++;
        }

        int[] div = new int[n + 1];

        for (int f = 1; f <= n; f++) {
            for (int j = f; j <= n; j += f) {
                div[f] += cnt[j];
            }
        }

        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
        }

        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long remaining = budget;
        long res = 0;

        for (int[] item : items) {
            int f = item[0];
            int p = item[1];
            int k = div[f] - 1;

            if (p >= 2L * minPrice) {
                break;
            }

            if (k <= 0) continue;

            long x = Math.min(k, remaining / p);

            res += 2 * x;
            remaining -= x * p;
        }

        res += remaining / minPrice;

        return (int) res;
    }
}