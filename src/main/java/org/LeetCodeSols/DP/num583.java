package org.LeetCodeSols.DP;

/***
 * dp[i][j] holds the length of the longest common subsequence between the first i characters of word1 and the first j characters of word2
 * row 0 and column 0 stay at 0 since an empty string shares no characters with anything else
 * when word1.charAt(i - 1) matches word2.charAt(j - 1), that shared character extends whatever subsequence ended right before it, so dp[i][j] is dp[i - 1][j - 1] + 1
 * when they don't match, the lcs up to this point can't use both characters at once, so dp[i][j] just takes whichever is bigger between dropping a character from word1 or from word2
 * once the table is filled, dp[m][n] holds the lcs length for the two full strings
 * every character outside that shared subsequence has to be deleted on its own side, so the answer is just however many characters are left over in word1 plus however many are left over in word2 once the lcs length is subtracted from each
 */

public class num583 {
    public static int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        int lcs = dp[m][n];
        return (m - lcs) + (n - lcs);
    }
}
