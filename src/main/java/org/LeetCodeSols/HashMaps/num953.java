package org.LeetCodeSols.HashMaps;

public class num953 {
    public static boolean isAlienSorted(String[] words, String order) {
        int[] index = new int[26];
        for (int i = 0; i < order.length(); i++) {
            index[order.charAt(i) - 'a'] = i;
        }

        for (int i = 0; i < words.length - 1; i++) {
            if (!inOrder(words[i], words[i + 1], index)) {
                return false;
            }
        }

        return true;
    }

    private static boolean inOrder(String a, String b, int[] index) {
        int len = Math.min(a.length(), b.length());

        for (int i = 0; i < len; i++) {
            char ca = a.charAt(i);
            char cb = b.charAt(i);

            if (ca != cb) {
                return index[ca - 'a'] < index[cb - 'a'];
            }
        }

        return a.length() <= b.length();
    }
}
