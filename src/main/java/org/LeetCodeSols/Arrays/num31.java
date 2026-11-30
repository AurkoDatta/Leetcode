package org.LeetCodeSols.Arrays;

/***
 * i starts at the second to last index and walks left as long as nums[i] is bigger than or equal to the value right after it, since that whole stretch is already sitting in its highest possible order
 * the moment nums[i] is smaller than nums[i + 1], i has landed on the pivot, the rightmost spot where swapping in a slightly bigger value from further right can make the whole number larger
 * if no such pivot exists, i ends up at -1, meaning the array is already in fully descending order and is the last permutation, so there's nothing bigger to build and only the final reverse below runs
 * when a pivot is found, j starts at the last index and walks left until it hits a value bigger than nums[i], which is guaranteed to exist since nums[i + 1] onward is descending and nums[i] < nums[i + 1]
 * swapping nums[i] and nums[j] plants the smallest value from the tail that's still bigger than nums[i] into position i, giving the smallest possible increase at that spot
 * everything after index i is still in descending order after that swap, so reversing it into ascending order makes that suffix as small as it can be, which produces the very next permutation overall
 */

public class num31 {
    public static void nextPermutation(int[] nums) {
        int n = nums.length;
        int i = n - 2;

        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }

        if (i >= 0) {
            int j = n - 1;
            while (nums[j] <= nums[i]) {
                j--;
            }
            swap(nums, i, j);
        }

        reverse(nums, i + 1, n - 1);
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private static void reverse(int[] nums, int left, int right) {
        while (left < right) {
            swap(nums, left, right);
            left++;
            right--;
        }
    }
}
