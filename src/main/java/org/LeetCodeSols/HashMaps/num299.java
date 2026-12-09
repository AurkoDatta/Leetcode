package org.LeetCodeSols.HashMaps;

import java.util.HashMap;
import java.util.Map;

public class num299 {
    public static String getHint(String secret, String guess) {
        int bulls = 0;
        Map<Character, Integer> secretCount = new HashMap<>();
        Map<Character, Integer> guessCount = new HashMap<>();

        for (int i = 0; i < secret.length(); i++) {
            char s = secret.charAt(i);
            char g = guess.charAt(i);

            if (s == g) {
                bulls++;
            } else {
                secretCount.put(s, secretCount.getOrDefault(s, 0) + 1);
                guessCount.put(g, guessCount.getOrDefault(g, 0) + 1);
            }
        }

        int cows = 0;
        for (Map.Entry<Character, Integer> entry : secretCount.entrySet()) {
            cows += Math.min(entry.getValue(), guessCount.getOrDefault(entry.getKey(), 0));
        }

        return bulls + "A" + cows + "B";
    }
}
