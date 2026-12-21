package org.LeetCodeSols.Arrays;

/***
 * adding one only ever disturbs the trailing run of 9s, since the first digit from the right that isn't a 9 just absorbs the carry and nothing past it needs to change
 * walking from the last digit backward, a digit under 9 gets incremented and the array is returned right away since the carry stops there
 * a digit that's already a 9 rolls over to 0 and the carry keeps moving one position further left
 * if the loop runs all the way past index 0, every digit in the original number was a 9, so the result needs one more digit than digits had
 * that case is handled by allocating a fresh array of size n + 1 with a leading 1 and every other slot left at its default 0, which is exactly what adding one to an all-9s number produces
 */

public class num66 {
    public static int[] plusOne(int[] digits) {
        int n = digits.length;

        for (int i = n - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }

        int[] result = new int[n + 1];
        result[0] = 1;
        return result;
    }
}
