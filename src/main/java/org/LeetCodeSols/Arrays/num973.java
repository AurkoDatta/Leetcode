package org.LeetCodeSols.Arrays;

import java.util.Arrays;

public class num973 {
    public static int[][] kClosest(int[][] points, int k) {
        Arrays.sort(points, (a, b) -> (a[0] * a[0] + a[1] * a[1]) - (b[0] * b[0] + b[1] * b[1]));

        return Arrays.copyOfRange(points, 0, k);
    }
}
