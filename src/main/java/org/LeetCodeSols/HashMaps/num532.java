package org.LeetCodeSols.HashMaps;

import java.util.HashMap;
import java.util.Map;

/***
 * counts tallies how many times each distinct value shows up in nums, which is all that matters since a pair is defined purely by which two values it uses, not by where they sit in the array
 * for k equal to zero, a valid pair can only be two copies of the same value, so a value only contributes to the answer if its own count is more than one, meaning there's actually a second copy of it around to pair with
 * for k not equal to zero, a value num pairs with num + k, and checking counts.containsKey(num + k) is enough to know a partner exists somewhere in the array without caring how many copies of it there are
 * walking the distinct values in counts instead of the raw array means every unique value only ever gets checked once, so a pair like (num, num + k) can't accidentally get counted twice just because num or num + k happens to repeat many times
 * result ends up counting exactly one pair per distinct value that has a valid partner (or a duplicate of itself when k is zero), which is exactly the number of unique k-diff pairs the problem is asking for
 */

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
