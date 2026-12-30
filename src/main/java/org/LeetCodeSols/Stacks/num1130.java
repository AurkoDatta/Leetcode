package org.LeetCodeSols.Stacks;

import java.util.Stack;

public class num1130 {
    public static int mctFromLeafValues(int[] arr) {
        Stack<Integer> stack = new Stack<>();
        stack.push(Integer.MAX_VALUE);
        int result = 0;

        for (int num : arr) {
            while (stack.peek() <= num) {
                int mid = stack.pop();
                result += mid * Math.min(stack.peek(), num);
            }
            stack.push(num);
        }

        while (stack.size() > 2) {
            result += stack.pop() * stack.peek();
        }

        return result;
    }
}
