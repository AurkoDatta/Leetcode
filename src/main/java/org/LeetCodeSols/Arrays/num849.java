package org.LeetCodeSols.Arrays;

/***
 * prev tracks the index of the last seat that had someone in it, starting at -1 to mark that no seated neighbor has been seen yet
 * the first occupied seat found sets maxDist using just its own index i, since sitting there means the only distance that matters is the empty stretch before the row's first occupied seat
 * every seat found after the first compares (i - prev) / 2 against maxDist, since the best open spot between two occupied seats is the midpoint, which sits half the gap away from either one
 * prev gets updated to i every time an occupied seat shows up, so the next gap is always measured from the closest seat to its left
 * once the loop ends, maxDist is compared one more time against n - 1 - prev, which covers the case where the empty stretch after the last occupied seat ends up being the largest gap in the row
 */

public class num849 {
    public static int maxDistToClosest(int[] seats) {
        int n = seats.length;
        int prev = -1;
        int maxDist = 0;

        for (int i = 0; i < n; i++) {
            if (seats[i] == 1) {
                if (prev == -1) {
                    maxDist = Math.max(maxDist, i);
                } else {
                    maxDist = Math.max(maxDist, (i - prev) / 2);
                }
                prev = i;
            }
        }

        maxDist = Math.max(maxDist, n - 1 - prev);

        return maxDist;
    }
}
