package org.LeetCodeSols.HashMaps;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/***
 * freq counts how many times each word appears, which is the only piece of information the ranking actually depends on
 * candidates collects every distinct word with no particular order yet, since the counting pass doesn't need the list sorted to work
 * sorting candidates with countB - countA pushes the words with the highest counts to the front, and whenever two words tie on count the comparator falls back to a.compareTo(b) so ties land in alphabetical order the way the problem requires
 * once the whole list is sorted by that rule, the most frequent word sits at index 0 and frequency only drops moving further into the list, with ties among equal counts kept alphabetical
 * subList(0, k) just reads off the first k entries of that sorted list, which ends up being exactly the k most frequent words with ties already in the right order
 */

public class num692 {
    public static List<String> topKFrequent(String[] words, int k) {
        Map<String, Integer> freq = new HashMap<>();
        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        List<String> candidates = new ArrayList<>(freq.keySet());
        Collections.sort(candidates, (a, b) -> {
            int countA = freq.get(a);
            int countB = freq.get(b);
            if (countA != countB) {
                return countB - countA;
            }
            return a.compareTo(b);
        });

        return candidates.subList(0, k);
    }
}
