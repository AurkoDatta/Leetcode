package org.LeetCodeSols.HashMaps;

import java.util.HashMap;
import java.util.Map;

public class num532 {
    public static int findPairs(int[] nums, int k) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int num : nums) {
            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }

        int result = 0;

        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            int num = entry.getKey();
            if (k == 0) {
                if (entry.getValue() > 1) {
                    result++;
                }
            } else if (counts.containsKey(num + k)) {
                result++;
            }
        }

        return result;
    }
}
