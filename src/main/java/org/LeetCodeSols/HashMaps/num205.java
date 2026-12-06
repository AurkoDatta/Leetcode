package org.LeetCodeSols.HashMaps;

import java.util.HashMap;
import java.util.Map;

/***
 * mapST remembers which character of t a given character of s has already been paired with, and mapTS remembers the reverse pairing from t back to s
 * walking both strings at the same index i, c1 is the character of s at that position and c2 is the character of t at that position
 * if c1 was already mapped to something in mapST, that mapping has to still point at c2, otherwise the same source character is being asked to map to two different targets, which breaks isomorphism
 * the same check runs in the other direction against mapTS, since two different characters of s both mapping onto the same c2 would break isomorphism just as badly
 * once both checks pass for this pair, mapST and mapTS both get the pairing recorded, so later occurrences of c1 or c2 get checked against it going forward
 * reaching the end of the loop without either check ever failing means every character lines up consistently in both directions, so the strings are isomorphic
 */

public class num205 {
    public static boolean isIsomorphic(String s, String t) {
        Map<Character, Character> mapST = new HashMap<>();
        Map<Character, Character> mapTS = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            if (mapST.containsKey(c1) && mapST.get(c1) != c2) {
                return false;
            }
            if (mapTS.containsKey(c2) && mapTS.get(c2) != c1) {
                return false;
            }

            mapST.put(c1, c2);
            mapTS.put(c2, c1);
        }

        return true;
    }
}
