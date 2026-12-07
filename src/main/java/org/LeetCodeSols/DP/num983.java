package org.LeetCodeSols.DP;

public class num983 {
    public static int mincostTickets(int[] days, int[] costs) {
        int n = days.length;
        int[] dp = new int[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            int j7 = i;
            while (j7 < n && days[j7] < days[i] + 7) {
                j7++;
            }

            int j30 = i;
            while (j30 < n && days[j30] < days[i] + 30) {
                j30++;
            }

            dp[i] = Math.min(dp[i + 1] + costs[0], Math.min(dp[j7] + costs[1], dp[j30] + costs[2]));
        }

        return dp[0];
    }
}
