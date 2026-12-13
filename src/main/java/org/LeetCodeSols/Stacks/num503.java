package org.LeetCodeSols.Stacks;

import java.util.Arrays;
import java.util.Stack;

/***
 * the stack holds indices into nums whose next greater value hasn't turned up yet, kept so the values those indices point to only ever increase from bottom to top
 * looping i from 0 up to 2*n and reading nums[i % n] walks the array around a second time, which lets any index still stuck on the stack after the first lap get a second chance at the wraparound values that come after it
 * whenever the current num is bigger than the value at whatever index sits on top of the stack, that index just found its answer, so it gets popped and result at that index is set to num, repeating for every index on top whose value is still smaller
 * once nothing left on the stack is smaller than num, the current index only gets pushed when i is still inside the first lap, since the second lap's indices are just revisits and shouldn't be tracked as new entries
 * result starts filled with -1, so any index still sitting on the stack once the double pass ends never found anything bigger even after wrapping all the way around, and keeps that default
 */

public class num503 {
    public static int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        Arrays.fill(result, -1);
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < 2 * n; i++) {
            int num = nums[i % n];
            while (!stack.isEmpty() && nums[stack.peek()] < num) {
                result[stack.pop()] = num;
            }
            if (i < n) {
                stack.push(i);
            }
        }

        return result;
    }
}
