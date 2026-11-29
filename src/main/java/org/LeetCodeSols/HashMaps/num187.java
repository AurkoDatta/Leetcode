package org.LeetCodeSols.HashMaps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class num187 {
    public static List<String> findRepeatedDnaSequences(String s) {
        List<String> result = new ArrayList<>();
        Map<String, Integer> counts = new HashMap<>();

        for (int i = 0; i + 10 <= s.length(); i++) {
            String sequence = s.substring(i, i + 10);
            int count = counts.getOrDefault(sequence, 0) + 1;
            counts.put(sequence, count);
            if (count == 2) {
                result.add(sequence);
            }
        }

        return result;
    }
}
