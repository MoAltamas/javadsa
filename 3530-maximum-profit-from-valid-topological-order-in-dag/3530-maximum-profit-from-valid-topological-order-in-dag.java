
import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int total = 1 << n;

        // Prerequisites of every node
        int[] need = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            need[v] |= (1 << u);
        }

        // dp[mask] = maximum profit for processed nodes
        int[] dp = new int[total];

        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Next position (1-based)
            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Already processed
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // Check whether all prerequisites are processed
                if ((mask & need[i]) == need[i]) {

                    int newMask = mask | (1 << i);

                    dp[newMask] = Math.max(
                        dp[newMask],
                        dp[mask] + score[i] * pos
                    );
                }
            }
        }

        return dp[total - 1];
    }
}
