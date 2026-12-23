package org.LeetCodeSols.HashMaps;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/***
 * a brick edge at some width w only counts as something the line could hit if the line passes through the gap between two bricks, so what actually matters is how many rows share a gap at the same running width
 * gapCounts maps a running width to how many rows have a gap that lands exactly there, built by walking each row left to right and adding up brick widths as the running total, skipping the very last brick in the row since a line down the far edge of the wall doesn't cross anything
 * every row contributes its own running width once per gap, so a width that keeps showing up across many rows is a width where a vertical line crosses the fewest bricks in those rows
 * maxGapCount tracks the highest count seen for any single width, which is the most rows a vertical line could ever pass through for free
 * the rows it doesn't pass through for free are exactly the ones it has to cut straight through a brick in, so the fewest bricks crossed is just the total number of rows minus maxGapCount
 */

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
