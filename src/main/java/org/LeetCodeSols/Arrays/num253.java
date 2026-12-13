package org.LeetCodeSols.Arrays;

import java.util.Arrays;

public class num253 {
    public static int minMeetingRooms(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];

        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }

        Arrays.sort(starts);
        Arrays.sort(ends);

        int rooms = 0;
        int maxRooms = 0;
        int startPtr = 0;
        int endPtr = 0;

        while (startPtr < n) {
            if (starts[startPtr] < ends[endPtr]) {
                rooms++;
                startPtr++;
            } else {
                rooms--;
                endPtr++;
            }

            maxRooms = Math.max(maxRooms, rooms);
        }

        return maxRooms;
    }
}
