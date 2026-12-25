package org.LeetCodeSols.Arrays;

/***
 * scanning from the left, max tracks the biggest value seen so far, and any nums[i] smaller than max can't possibly be in its correct sorted position since something bigger already came before it, so right gets pushed out to i every time that happens
 * scanning from the right at the same time using the mirrored index n - 1 - i, min tracks the smallest value seen so far from that side, and any nums[n - 1 - i] bigger than min is out of place for the same reason in reverse, so left gets pulled back to n - 1 - i every time that happens
 * running both scans together in one pass works fine since they only ever read off their own side of the array, with left and right each marking the furthest point in their direction where an out of order value was found
 * right only ever gets overwritten when a later value turns out smaller than it should be, so by the time the loop finishes right sits on the last index that has to be included in the subarray that gets sorted
 * left works the same way from the other side, ending on the first index that has to be included
 * if right never moves off -1, no value was ever found out of place in the whole scan, meaning the array is already sorted, so 0 is returned instead of right - left + 1
 */

public class num581 {
    public static int findUnsortedSubarray(int[] nums) {
        int n = nums.length;
        int left = -1;
        int right = -1;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if (nums[i] < max) {
                right = i;
            } else {
                max = nums[i];
            }

            if (nums[n - 1 - i] > min) {
                left = n - 1 - i;
            } else {
                min = nums[n - 1 - i];
            }
        }

        return right == -1 ? 0 : right - left + 1;
    }
}
