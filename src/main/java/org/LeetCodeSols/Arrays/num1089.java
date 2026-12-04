package org.LeetCodeSols.Arrays;

public class num1089 {
    public static void duplicateZeros(int[] arr) {
        int n = arr.length;
        int zerosCount = 0;
        int possibleDupes = n;

        for (int left = 0; left < possibleDupes; left++) {
            if (arr[left] == 0) {
                if (left == possibleDupes - 1) {
                    zerosCount++;
                    break;
                }
                zerosCount++;
                possibleDupes--;
            }
        }

        int last = n - 1 - zerosCount;

        for (int i = last; i >= 0; i--) {
            if (arr[i] == 0) {
                arr[i + zerosCount] = 0;
                zerosCount--;
                arr[i + zerosCount] = 0;
            } else {
                arr[i + zerosCount] = arr[i];
            }
        }
    }
}
