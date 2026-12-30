package org.LeetCodeSols.Arrays;

/***
 * count tracks how many new flowers actually get planted while scanning the bed, since that count is the only thing the answer depends on
 * a spot at i can only take a flower if it's empty and both neighbors are empty too, so leftEmpty and rightEmpty check that directly, treating either end of the array as if it bordered an empty spot
 * planting right away by setting flowerbed[i] to 1 the moment a spot qualifies matters because that update is what makes rightEmpty read correctly once the loop reaches i + 1
 * going left to right and greedily planting as soon as a spot qualifies never plants fewer flowers than possible, since skipping a valid spot could only push a later flower further away or cost a planting entirely, never free one up
 * count >= n at the end is enough to answer the question, since the greedy pass already plants the maximum number of flowers the bed can hold
 */

public class num605 {
    public static boolean canPlaceFlowers(int[] flowerbed, int n) {
        int count = 0;
        int len = flowerbed.length;

        for (int i = 0; i < len; i++) {
            if (flowerbed[i] == 0) {
                boolean leftEmpty = i == 0 || flowerbed[i - 1] == 0;
                boolean rightEmpty = i == len - 1 || flowerbed[i + 1] == 0;

                if (leftEmpty && rightEmpty) {
                    flowerbed[i] = 1;
                    count++;
                }
            }
        }

        return count >= n;
    }
}
