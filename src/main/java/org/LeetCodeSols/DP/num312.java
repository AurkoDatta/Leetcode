package org.LeetCodeSols.DP;

/***
 * bursting balloons forward is hard to reason about because popping one changes who ends up next to whatever's left, so the dp instead works backward from which balloon is the last one popped in a given range
 * balloons is nums padded with a 1 at index 0 and index n + 1, standing in for the walls on either side of the array that can never be burst and are worth multiplying by when nothing else is there
 * dp[left][right] holds the most coins obtainable from popping every balloon in balloons[left..right], on the assumption that balloons[left - 1] and balloons[right + 1] are still standing untouched the whole time
 * for a fixed left and right, k walks across every index in that range as a candidate for the balloon popped last, since being last means everything else inside [left, right] has already been cleared out by the time it goes
 * with only balloons[left - 1] and balloons[right + 1] left standing at that point, popping k pays out balloons[left - 1] * balloons[k] * balloons[right + 1], on top of whatever dp[left][k - 1] and dp[k + 1][right] already banked for clearing the two sides independently
 * dp[left][right] takes the best of those payouts over every choice of k, and the outer loop grows len from 1 up to n so that the smaller ranges a wider one depends on are always already filled in
 * dp[1][n] ends up covering the entire original array, with the two padding 1s at balloons[0] and balloons[n + 1] acting as its never-popped walls, which is exactly the answer being returned
 */

public class num312 {
    public static int maxCoins(int[] nums) {
        int n = nums.length;
        int[] balloons = new int[n + 2];
        balloons[0] = 1;
        balloons[n + 1] = 1;
        for (int i = 0; i < n; i++) {
            balloons[i + 1] = nums[i];
        }

        int[][] dp = new int[n + 2][n + 2];

        for (int len = 1; len <= n; len++) {
            for (int left = 1; left <= n - len + 1; left++) {
                int right = left + len - 1;
                for (int k = left; k <= right; k++) {
                    int coins = balloons[left - 1] * balloons[k] * balloons[right + 1] + dp[left][k - 1] + dp[k + 1][right];
                    dp[left][right] = Math.max(dp[left][right], coins);
                }
            }
        }

        return dp[1][n];
    }
}
