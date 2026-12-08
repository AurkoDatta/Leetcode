package org.LeetCodeSols.DP;

/***
 * dp[i][j] holds the length of the common subarray that ends exactly at nums1[i - 1] and nums2[j - 1], so a match at those two positions only counts if the run leading up to it also matched
 * the extra row and column at index 0 act as a border of zeros, meaning there's nothing before the start of either array to extend a run from, so every real comparison lines up with i - 1 and j - 1
 * walking i across nums1 and j across nums2, whenever the two elements being compared are equal, dp[i][j] is built by taking dp[i - 1][j - 1], the length of whatever matching run ended right before this pair, and adding one for the current match
 * when the elements don't match, dp[i][j] is left at its default of zero, since a shared subarray ending here would require this exact pair to agree, and any mismatch breaks the run rather than shrinking it
 * maxLen is updated every time a new dp[i][j] is computed, keeping track of the longest run seen anywhere in the grid rather than just the one ending at the final indices
 * once both loops finish, maxLen holds the length of the longest subarray that appears in both nums1 and nums2
 */

public class num718 {
    public static int findLength(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;
        int[][] dp = new int[m + 1][n + 1];
        int maxLen = 0;

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (nums1[i - 1] == nums2[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    maxLen = Math.max(maxLen, dp[i][j]);
                }
            }
        }

        return maxLen;
    }
}
