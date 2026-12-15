package org.LeetCodeSols.HashMaps;

import java.util.HashMap;
import java.util.Map;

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
