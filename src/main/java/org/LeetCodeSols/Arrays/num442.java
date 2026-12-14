package org.LeetCodeSols.Arrays;

import java.util.ArrayList;
import java.util.List;

/***
 * every value in nums is between 1 and n, so each value can be mapped to an index by subtracting 1, which lets the array itself double as a hash table for which values have already turned up
 * abs(num) is used to read the current value because some earlier number may have already negated this slot, and the negation shouldn't be mistaken for the number actually being negative
 * nums[index] being negative means whatever value maps to that index has already been seen once before, so index + 1 is a duplicate and gets added straight to the result
 * when nums[index] isn't negative yet, it just gets flipped negative in place to mark that this value has now shown up, without needing any separate set or map to track it
 * since every slot only ever gets negated once, the whole array is covered in a single pass and the duplicates fall out directly from which slots ended up negative twice
 */

public class num442 {
    public static List<Integer> findDuplicates(int[] nums) {
        List<Integer> result = new ArrayList<>();

        for (int num : nums) {
            int index = Math.abs(num) - 1;
            if (nums[index] < 0) {
                result.add(index + 1);
            } else {
                nums[index] = -nums[index];
            }
        }

        return result;
    }
}
