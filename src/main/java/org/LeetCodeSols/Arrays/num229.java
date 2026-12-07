package org.LeetCodeSols.Arrays;

import java.util.ArrayList;
import java.util.List;

/***
 * any array can have at most two elements that appear more than n/3 times, since three such elements would already need more than n elements total, so the whole problem comes down to tracking two candidates at once instead of just one
 * candidate1 and candidate2 hold the current guesses, with count1 and count2 tracking how much backing each guess currently has, both starting at zero so neither candidate is trusted yet
 * walking nums, a number matching an already backed candidate just adds to that candidate's count, since another occurrence of it showed up
 * when the number doesn't match either backed candidate, an empty candidate slot gets claimed first, giving that number a count of one so it can start being tracked
 * if both slots are already taken by other candidates, neither of them gets credit for this number, so count1 and count2 both get knocked down instead, which is how a number that isn't actually a majority eventually gets its earlier backers cancelled out
 * this voting pass only narrows things down to two possible candidates, it doesn't prove either one is a real majority, so a second pass recounts the exact occurrences of candidate1 and candidate2 across the whole array
 * only the candidates whose real count clears nums.length / 3 make it into result, since the voting pass alone can leave a candidate standing even when it never actually appeared that often
 */

public class num229 {
    public static List<Integer> majorityElement(int[] nums) {
        int candidate1 = 0, candidate2 = 0, count1 = 0, count2 = 0;

        for (int num : nums) {
            if (count1 != 0 && num == candidate1) {
                count1++;
            } else if (count2 != 0 && num == candidate2) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }

        count1 = 0;
        count2 = 0;
        for (int num : nums) {
            if (num == candidate1) {
                count1++;
            } else if (num == candidate2) {
                count2++;
            }
        }

        List<Integer> result = new ArrayList<>();
        if (count1 > nums.length / 3) {
            result.add(candidate1);
        }
        if (count2 > nums.length / 3) {
            result.add(candidate2);
        }

        return result;
    }
}
