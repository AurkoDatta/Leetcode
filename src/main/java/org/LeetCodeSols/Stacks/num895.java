package org.LeetCodeSols.Stacks;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class num895 {
    private final Map<Integer, Integer> freq;
    private final Map<Integer, Stack<Integer>> group;
    private int maxFreq;

    public num895() {
        freq = new HashMap<>();
        group = new HashMap<>();
        maxFreq = 0;
    }

    public void push(int val) {
        int f = freq.getOrDefault(val, 0) + 1;
        freq.put(val, f);
        maxFreq = Math.max(maxFreq, f);

        group.computeIfAbsent(f, k -> new Stack<>()).push(val);
    }

    public int pop() {
        int val = group.get(maxFreq).pop();
        freq.put(val, freq.get(val) - 1);

        if (group.get(maxFreq).isEmpty()) {
            maxFreq--;
        }

        return val;
    }
}
