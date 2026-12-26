package org.LeetCodeSols.DP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/***
 * dp.get(i) is a map from a common difference to the length of the longest arithmetic subsequence ending right at i that uses that difference
 * for every pair i, j with j before i, diff is just nums[i] minus nums[j]
 * if j already had a run going with that same diff, nums[i] extends it by one, otherwise nums[i] and nums[j] on their own start a run of length two
 * dp.get(i) keeps whichever option is longer for that diff, since more than one earlier j could feed into the same diff ending at i
 * result tracks the longest run found across every index and every diff, which ends up being the answer once the whole array has been scanned
 */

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
