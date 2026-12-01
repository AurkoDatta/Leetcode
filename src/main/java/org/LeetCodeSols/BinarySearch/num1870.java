package org.LeetCodeSols.BinarySearch;

public class num1870 {
    public static int minSpeedOnTime(int[] dist, double hour) {
        int n = dist.length;
        if (hour <= n - 1) return -1;

        int left = 1;
        int right = 10_000_000;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (timeNeeded(dist, mid) <= hour) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    private static double timeNeeded(int[] dist, int speed) {
        double time = 0;
        for (int i = 0; i < dist.length - 1; i++) {
            time += Math.ceil((double) dist[i] / speed);
        }
        time += (double) dist[dist.length - 1] / speed;
        return time;
    }
}
