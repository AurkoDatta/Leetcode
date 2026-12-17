package org.LeetCodeSols.Stacks;

import java.util.Stack;

/***
 * scanning right to left, the stack holds candidate "2" values that haven't found a smaller "1" to their left yet, so it only ever shrinks as bigger numbers come in and grows as new ones get pushed
 * third tracks the largest value that's ever been popped off the stack, which matters because getting popped means some number further right was bigger than it, so third already has a valid "3" partner sitting somewhere ahead of it
 * whenever nums[i] turns up smaller than third, nums[i] becomes the "1" of the pattern, third is the "3", and whatever bigger number originally popped it off the stack is the "2", so the match is found right there
 * before nums[i] gets pushed, every stack value smaller than it is popped and handed off to third, since nums[i] is a valid "2" for all of them and the biggest one popped makes the strongest "3" candidate going forward
 * pushing nums[i] afterward leaves the stack holding only values nums[i] hasn't beaten yet, keeping it available as a "2" candidate for whatever still lies further left
 * if the scan ends without third ever beating the current number, no 132 pattern exists anywhere in the array and false is returned
 */

public class num456 {
    public static boolean find132pattern(int[] nums) {
        Stack<Integer> stack = new Stack<>();
        int third = Integer.MIN_VALUE;

        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] < third) {
                return true;
            }

            while (!stack.isEmpty() && stack.peek() < nums[i]) {
                third = stack.pop();
            }

            stack.push(nums[i]);
        }

        return false;
    }
}
