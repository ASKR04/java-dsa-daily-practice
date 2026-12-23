package dev.daily.dsa;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/** Evicts the least frequently used key, breaking ties by recency. */
public final class LFUCache {
    private final int capacity;
    private final Map<Integer, Entry> entries = new HashMap<>();
    private final Map<Long, LinkedHashSet<Integer>> buckets = new HashMap<>();
    private long minimumFrequency;

    public LFUCache(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("capacity must be nonnegative");
        }
        this.capacity = capacity;
    }

    public int get(int key) {
        Entry entry = entries.get(key);
        if (entry == null) {
            return -1;
        }
        touch(key, entry);
        return entry.value;
    }

    public void put(int key, int value) {
        Entry entry = entries.get(key);
        if (entry != null) {
            touch(key, entry);
            entry.value = value;
            return;
        }
        if (capacity == 0) {
            return;
        }
        if (entries.size() == capacity) {
            LinkedHashSet<Integer> oldest = buckets.get(minimumFrequency);
            int victim = oldest.iterator().next();
            oldest.remove(victim);
            entries.remove(victim);
            if (oldest.isEmpty()) {
                buckets.remove(minimumFrequency);
            }
        }
        entries.put(key, new Entry(value));
        buckets.computeIfAbsent(1L, ignored -> new LinkedHashSet<>()).add(key);
        minimumFrequency = 1;
    }

    private void touch(int key, Entry entry) {
        long oldFrequency = entry.frequency;
        long newFrequency = Math.incrementExact(oldFrequency);
        LinkedHashSet<Integer> oldBucket = buckets.get(oldFrequency);
        oldBucket.remove(key);
        if (oldBucket.isEmpty()) {
            buckets.remove(oldFrequency);
            if (minimumFrequency == oldFrequency) {
                minimumFrequency = newFrequency;
            }
        }
        entry.frequency = newFrequency;
        buckets.computeIfAbsent(newFrequency, ignored -> new LinkedHashSet<>()).add(key);
    }

    private static final class Entry {
        private int value;
        private long frequency = 1;

        private Entry(int value) {
            this.value = value;
        }
    }
}
