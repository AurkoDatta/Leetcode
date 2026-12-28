package org.LeetCodeSols.DP;

import java.util.HashMap;
import java.util.Map;

public class num1218 {
    public static int longestSubsequence(int[] arr, int difference) {
        Map<Integer, Integer> dp = new HashMap<>();
        int result = 1;

        for (int num : arr) {
            int length = dp.getOrDefault(num - difference, 0) + 1;
            dp.put(num, length);
            result = Math.max(result, length);
        }

        return result;
    }
}
