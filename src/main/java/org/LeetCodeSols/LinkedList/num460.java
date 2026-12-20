package org.LeetCodeSols.LinkedList;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/***
 * keyToVal holds the current value for every key still in the cache, while keyToFreq holds how many times each key has been accessed since it was inserted
 * freqToKeys maps a frequency to the set of keys currently sitting at that frequency, using a LinkedHashSet so within a single frequency the keys stay ordered from least recently touched to most recently touched
 * minFreq always points at the smallest frequency with at least one key still in it, so eviction never has to search for the right frequency to pull from
 * get returns -1 for a key that was never inserted, and otherwise bumps that key's frequency before handing back its value, since reading it counts as a use
 * put on an existing key just overwrites its value and bumps its frequency the same way a get would, while put on a new key at full capacity first evicts the oldest entry at minFreq by pulling the first key out of that frequency's LinkedHashSet
 * a freshly inserted key always starts at frequency 1, which is why minFreq gets reset to 1 every time put adds a brand new key, since frequency 1 is guaranteed to be the lowest frequency again
 * bumpFreq removes a key from its current frequency's set and drops it into the next frequency's set, and whenever that removal empties the set sitting at minFreq, minFreq moves up by one since nothing is left at the old minimum
 */

public class num460 {
    private final int capacity;
    private int minFreq;
    private final Map<Integer, Integer> keyToVal;
    private final Map<Integer, Integer> keyToFreq;
    private final Map<Integer, LinkedHashSet<Integer>> freqToKeys;

    public num460(int capacity) {
        this.capacity = capacity;
        this.minFreq = 0;
        this.keyToVal = new HashMap<>();
        this.keyToFreq = new HashMap<>();
        this.freqToKeys = new HashMap<>();
    }

    public int get(int key) {
        if (!keyToVal.containsKey(key)) {
            return -1;
        }

        bumpFreq(key);
        return keyToVal.get(key);
    }

    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }

        if (keyToVal.containsKey(key)) {
            keyToVal.put(key, value);
            bumpFreq(key);
            return;
        }

        if (keyToVal.size() == capacity) {
            LinkedHashSet<Integer> keys = freqToKeys.get(minFreq);
            int evict = keys.iterator().next();
            keys.remove(evict);
            keyToVal.remove(evict);
            keyToFreq.remove(evict);
        }

        keyToVal.put(key, value);
        keyToFreq.put(key, 1);
        freqToKeys.computeIfAbsent(1, f -> new LinkedHashSet<>()).add(key);
        minFreq = 1;
    }

    private void bumpFreq(int key) {
        int freq = keyToFreq.get(key);
        freqToKeys.get(freq).remove(key);

        if (freqToKeys.get(freq).isEmpty() && minFreq == freq) {
            minFreq++;
        }

        keyToFreq.put(key, freq + 1);
        freqToKeys.computeIfAbsent(freq + 1, f -> new LinkedHashSet<>()).add(key);
    }
}
