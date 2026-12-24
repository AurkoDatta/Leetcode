package org.LeetCodeSols.HashMaps;

import java.util.HashMap;
import java.util.Map;

/***
 * a palindrome can be built by pairing characters up around a center, so counts first tallies how many times each character shows up across the whole string
 * for any character with an even count, every single one of them can be used since they split evenly into matching pairs on either side of the center
 * for a character with an odd count, one copy of it is left over once the pairs are taken out, so count / 2 * 2 keeps the even part of the count and drops that leftover copy
 * length adds up all of those even parts across every character, giving the longest palindrome achievable using only symmetric pairs
 * hasOdd just remembers whether any character had a leftover copy at all, since if even one did, that single character can be dropped into the very middle of the palindrome for free
 * so the final answer is length plus one if there was ever a leftover to use as a center, otherwise just length on its own
 */

public class num409 {
    public static int longestPalindrome(String s) {
        Map<Character, Integer> counts = new HashMap<>();
        for (char c : s.toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        int length = 0;
        boolean hasOdd = false;
        for (int count : counts.values()) {
            length += count / 2 * 2;
            if (count % 2 == 1) {
                hasOdd = true;
            }
        }

        return hasOdd ? length + 1 : length;
    }
}
