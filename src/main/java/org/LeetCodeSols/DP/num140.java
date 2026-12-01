package org.LeetCodeSols.DP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/***
 * words holds every dictionary word in a set for fast lookups, and memo caches the list of valid breakdowns starting at each index so the same suffix of s never gets reprocessed
 * helper is first called with start at 0 and builds up every way to break the part of s beginning at that index into dictionary words
 * if memo already holds an entry for start, that cached list is returned right away instead of being rebuilt
 * once start reaches the end of s, there's nothing left to break, so a single empty string gets added to result to mark that this path completed cleanly, letting the caller that reaches this point know a full match was found
 * end walks forward from start + 1 to the end of s, and whenever the substring from start to end turns out to be a real dictionary word, the recursive breakdowns of everything after end get pulled in through helper
 * each suffix that comes back from that recursive call gets the current word attached to the front of it, with a space inserted unless the suffix is empty, so full sentences get rebuilt from the end of the string back toward the front
 * once every possible split starting at this index has been tried, the completed result list is stored in memo before being returned, so any other call that lands on this same start index can reuse it instantly instead of redoing the work
 * the original call with start at 0 ends up holding every valid way to break the whole string into dictionary words
 */

public class num140 {
    public static List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> words = new HashSet<>(wordDict);
        Map<Integer, List<String>> memo = new HashMap<>();
        return helper(s, 0, words, memo);
    }

    private static List<String> helper(String s, int start, Set<String> words, Map<Integer, List<String>> memo) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> result = new ArrayList<>();
        if (start == s.length()) {
            result.add("");
            return result;
        }

        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);
            if (words.contains(word)) {
                for (String suffix : helper(s, end, words, memo)) {
                    result.add(suffix.isEmpty() ? word : word + " " + suffix);
                }
            }
        }

        memo.put(start, result);
        return result;
    }
}
