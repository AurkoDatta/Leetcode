package org.LeetCodeSols.Stacks;

import java.util.Stack;

/***
 * the stack holds indices of characters that haven't been matched yet, seeded with -1 so there's always a base index to measure a valid run against even before anything unmatched has shown up
 * every '(' just pushes its own index, since it might end up opening a run that gets closed later on
 * every ')' pops the stack first, on the assumption that it closes whatever index is currently sitting on top
 * if that pop leaves the stack empty, the ')' had nothing valid to close, so its own index gets pushed instead to act as the new base for whatever valid run starts right after it
 * when the stack still has something left after the pop, everything from the new top's index up to i is one unbroken valid run, so maxLen gets compared against i minus whatever index is now on top
 * maxLen only ever grows across the scan, so once the string runs out it's left holding the length of the longest valid run found anywhere in it
 */

public class num32 {
    public static int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLen = Math.max(maxLen, i - stack.peek());
                }
            }
        }

        return maxLen;
    }
}
