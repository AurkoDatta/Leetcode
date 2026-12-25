package org.LeetCodeSols.DP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class num1027 {
    public static int longestArithSeqLength(int[] nums) {
        int n = nums.length;
        List<Map<Integer, Integer>> dp = new ArrayList<>();
        int result = 1;

        for (int i = 0; i < n; i++) {
            dp.add(new HashMap<>());
            for (int j = 0; j < i; j++) {
                int diff = nums[i] - nums[j];
                int length = dp.get(j).getOrDefault(diff, 1) + 1;
                dp.get(i).put(diff, Math.max(dp.get(i).getOrDefault(diff, 0), length));
                result = Math.max(result, length);
            }
        }

        return result;
    }
}
