import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int total = 1 << n;
        int[] dp = new int[total];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] == -1) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            int cur = dp[mask];

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && (mask & pre[i]) == pre[i]) {
                    int nextMask = mask | (1 << i);
                    int val = cur + score[i] * pos;
                    if (val > dp[nextMask]) {
                        dp[nextMask] = val;
                    }
                }
            }
        }

        return dp[total - 1];
    }
}