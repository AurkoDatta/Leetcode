package org.LeetCodeSols.BinarySearch;

import java.util.Random;

public class num528 {
    private final int[] prefixSums;
    private final int total;
    private final Random random;

    public num528(int[] w) {
        prefixSums = new int[w.length];
        int sum = 0;

        for (int i = 0; i < w.length; i++) {
            sum += w[i];
            prefixSums[i] = sum;
        }

        total = sum;
        random = new Random();
    }

    public int pickIndex() {
        int target = random.nextInt(total) + 1;
        int left = 0;
        int right = prefixSums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (prefixSums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }
}
