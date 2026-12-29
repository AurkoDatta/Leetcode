package org.LeetCodeSols.HashMaps;

/***
 * counts tallies how many times each of the 26 task types shows up in tasks, since what matters for scheduling is only how often a type repeats, not which specific tasks they are
 * maxFreq is the highest count any single task type reaches, and maxCount is how many different types reach that same highest count, since those are the types that end up spaced furthest apart from each other
 * picturing the most frequent task type laid out with n idle slots after every occurrence except its last one gives (maxFreq - 1) * (n + 1) slots, and every other type that also hits maxFreq can slot into that final group alongside it, adding maxCount more
 * intervals is the shortest schedule length forced by those most frequent types, but it only holds up as the real answer when there aren't enough other distinct tasks lying around to fill every gap on their own
 * once there are enough tasks to fill in all the idle slots, no idle time is needed at all and the answer is just the number of tasks, so returning the larger of tasks.length and intervals covers both cases at once
 */

public class num621 {
    public static int leastInterval(char[] tasks, int n) {
        int[] counts = new int[26];
        for (char task : tasks) {
            counts[task - 'A']++;
        }

        int maxFreq = 0;
        for (int count : counts) {
            maxFreq = Math.max(maxFreq, count);
        }

        int maxCount = 0;
        for (int count : counts) {
            if (count == maxFreq) {
                maxCount++;
            }
        }

        int intervals = (maxFreq - 1) * (n + 1) + maxCount;
        return Math.max(tasks.length, intervals);
    }
}
