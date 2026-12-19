package org.LeetCodeSols.HashMaps;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
