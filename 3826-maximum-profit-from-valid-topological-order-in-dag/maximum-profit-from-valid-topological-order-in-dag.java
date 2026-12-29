
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int size = 1 << n;

        int[] prereq = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prereq[v] |= (1 << u);
        }

        int[] dp = new int[size];

        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                int bit = 1 << i;

                if ((mask & bit) != 0) {
                    continue;
                }

                if ((prereq[i] & mask) == prereq[i]) {

                    int newMask = mask | bit;

                    int profit = dp[mask] + score[i] * position;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return dp[size - 1];
    }
}
