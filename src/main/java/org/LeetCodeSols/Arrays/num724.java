package org.LeetCodeSols.Arrays;

/***
 * total is computed first as the sum of every element in nums, since knowing the whole sum up front means the sum of everything to the right of any index can be worked out without rescanning the array each time
 * leftSum tracks the running sum of everything strictly to the left of the current index as the second loop advances, starting at 0 since there's nothing to the left of index 0
 * at each index, rightSum is derived as total minus leftSum minus the current element itself, which is exactly the sum of everything strictly to the right of that index
 * the moment leftSum and rightSum come out equal, that index is a valid pivot and gets returned right away
 * leftSum only picks up nums[i] after the current index has already been checked, so it stays correct for whichever index comes next
 * if the loop finishes without ever finding a match, there's no pivot index in the array, so -1 is returned
 */

public class num724 {
    public static int pivotIndex(int[] nums) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }

        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            int rightSum = total - leftSum - nums[i];
            if (leftSum == rightSum) {
                return i;
            }
            leftSum += nums[i];
        }

        return -1;
    }
}
