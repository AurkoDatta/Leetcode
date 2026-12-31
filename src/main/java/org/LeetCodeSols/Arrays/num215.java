package org.LeetCodeSols.Arrays;

/***
 * findKthLargest turns "kth largest" into a target index counted from the left by computing nums.length - k, since the kth largest value is exactly what would sit at that index once the array is fully sorted
 * quickSelect only ever needs to find whatever value belongs at targetIndex, not sort the whole range, so each call only recurses into whichever side of the partition could actually contain it
 * partition picks the last element in the range as pivot and walks the rest with i and j, swapping any value at j that's no bigger than pivot into the growing block in front of i
 * once that loop finishes, swapping pivot into position i puts it exactly where it belongs, with everything smaller or equal to it on the left and everything larger on the right, so pivotIndex is pivot's true position in sorted order
 * comparing pivotIndex to targetIndex tells quickSelect whether pivot already is the answer, or which side still needs to be searched
 * left == right is the base case for a range narrowed down to a single element, which has to be the answer since there's nothing left to compare it against
 */

public class num215 {
    public static int findKthLargest(int[] nums, int k) {
        return quickSelect(nums, 0, nums.length - 1, nums.length - k);
    }

    private static int quickSelect(int[] nums, int left, int right, int targetIndex) {
        if (left == right) {
            return nums[left];
        }

        int pivotIndex = partition(nums, left, right);

        if (pivotIndex == targetIndex) {
            return nums[pivotIndex];
        } else if (pivotIndex < targetIndex) {
            return quickSelect(nums, pivotIndex + 1, right, targetIndex);
        } else {
            return quickSelect(nums, left, pivotIndex - 1, targetIndex);
        }
    }

    private static int partition(int[] nums, int left, int right) {
        int pivot = nums[right];
        int i = left;

        for (int j = left; j < right; j++) {
            if (nums[j] <= pivot) {
                swap(nums, i, j);
                i++;
            }
        }

        swap(nums, i, right);
        return i;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
