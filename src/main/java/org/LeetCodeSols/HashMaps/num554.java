package org.LeetCodeSols.HashMaps;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class num554 {
    public static int leastBricks(List<List<Integer>> wall) {
        Map<Integer, Integer> gapCounts = new HashMap<>();
        int maxGapCount = 0;

        for (List<Integer> row : wall) {
            int width = 0;
            for (int i = 0; i < row.size() - 1; i++) {
                width += row.get(i);
                int count = gapCounts.getOrDefault(width, 0) + 1;
                gapCounts.put(width, count);
                maxGapCount = Math.max(maxGapCount, count);
            }
        }

        return wall.size() - maxGapCount;
    }
}
