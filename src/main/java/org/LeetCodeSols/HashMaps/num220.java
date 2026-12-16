package org.LeetCodeSols.HashMaps;

import java.util.HashMap;
import java.util.Map;

/***
 * every value gets dropped into a bucket of width valueDiff + 1, so if two values land in the same bucket, they're automatically within valueDiff of each other and the answer is true right away
 * floorDiv is used instead of plain division because negative numbers need to be rounded toward negative infinity to land in the right bucket, not truncated toward zero
 * even when two values aren't in the same bucket, they could still be close enough if one sits near the bottom of its bucket and the other near the top of the one right next to it, so the buckets immediately above and below also get checked
 * only values that are actually within valueDiff of nums[i] should count as a match, which is exactly what the abs(...) < width check on those neighbouring buckets confirms before returning true
 * once i moves indexDiff past a value's original index, that value's bucket gets removed so the map only ever holds values from the current indexDiff-wide window, keeping every match found within the index constraint as well
 * if the loop finishes without any of the three lookups succeeding, no pair satisfying both constraints exists and false is returned
 */

public class num220 {
    public static boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        Map<Long, Long> buckets = new HashMap<>();
        long width = (long) valueDiff + 1;

        for (int i = 0; i < nums.length; i++) {
            long bucketId = Math.floorDiv((long) nums[i], width);

            if (buckets.containsKey(bucketId)) {
                return true;
            }
            if (buckets.containsKey(bucketId - 1) && Math.abs(nums[i] - buckets.get(bucketId - 1)) < width) {
                return true;
            }
            if (buckets.containsKey(bucketId + 1) && Math.abs(nums[i] - buckets.get(bucketId + 1)) < width) {
                return true;
            }

            buckets.put(bucketId, (long) nums[i]);

            if (i >= indexDiff) {
                buckets.remove(Math.floorDiv((long) nums[i - indexDiff], width));
            }
        }

        return false;
    }
}
