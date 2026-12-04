package org.LeetCodeSols.DP;

/***
 * dp[i][j] tracks the minimum number of operations needed to turn the first i characters of word1 into the first j characters of word2
 * dp[i][0] is set to i for every i, since turning any prefix of word1 into an empty word2 just means deleting all of its characters one at a time
 * dp[0][j] is set to j for every j, since building up an empty word1 into any prefix of word2 just means inserting all of its characters one at a time
 * for every other cell, a matching pair of characters at word1.charAt(i - 1) and word2.charAt(j - 1) means no operation is needed on this step, so dp[i][j] just inherits dp[i - 1][j - 1]
 * when the characters don't match, one operation has to be spent, and it's applied to whichever of replacing, deleting from word1, or inserting into word1 leaves the smallest remaining subproblem, which is the minimum of dp[i - 1][j - 1], dp[i - 1][j], and dp[i][j - 1]
 * dp[m][n] at the end holds the minimum number of operations needed to turn the whole of word1 into the whole of word2
 */

public class num72 {
    public static int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
                }
            }
        }

        return dp[m][n];
    }
}
