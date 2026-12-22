package org.LeetCodeSols.Stacks;

/***
 * instead of tracking every possible count of unmatched open parens that '*' could leave us with, lo and hi just track the smallest and largest that count could possibly be at each step
 * a '(' always opens one more bracket no matter what, so both lo and hi go up by one
 * a ')' always closes one, so both lo and hi go down by one
 * a '*' could be '(', ')', or empty, so the low end assumes it closes a bracket and the high end assumes it opens one, which is why lo goes down and hi goes up at the same time
 * if hi ever dips below 0, even the most generous reading of every '*' so far as an opening bracket isn't enough to cover the close parens seen, so the string can't be valid and we bail out immediately
 * if lo dips below 0, that just means the least generous reading overcounted closes, which is fine as long as some other reading doesn't, so lo gets clamped back to 0 instead of going negative
 * by the end, the string is valid as long as 0 unmatched opens is somewhere in the achievable range, which only holds when lo has come back down to exactly 0
 */

public class num678 {
    public static boolean checkValidString(String s) {
        int lo = 0, hi = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                lo++;
                hi++;
            } else if (c == ')') {
                lo--;
                hi--;
            } else {
                lo--;
                hi++;
            }

            if (hi < 0) {
                return false;
            }
            if (lo < 0) {
                lo = 0;
            }
        }

        return lo == 0;
    }
}
