package dev.daily.dsa;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ThreadLocalRandom;

/** A set supporting expected constant-time insertion, removal and random selection. */
public final class RandomizedSet {
    private final List<Integer> values = new ArrayList<>();
    private final Map<Integer, Integer> indices = new HashMap<>();

    public boolean insert(int value) {
        if (indices.containsKey(value)) {
            return false;
        }
        indices.put(value, values.size());
        values.add(value);
        return true;
    }

    public boolean remove(int value) {
        Integer index = indices.remove(value);
        if (index == null) {
            return false;
        }

        int lastIndex = values.size() - 1;
        if (index != lastIndex) {
            int lastValue = values.get(lastIndex);
            values.set(index, lastValue);
            indices.put(lastValue, index);
        }
        values.remove(lastIndex);
        return true;
    }

    public int getRandom() {
        if (values.isEmpty()) {
            throw new NoSuchElementException("set is empty");
        }
        return values.get(ThreadLocalRandom.current().nextInt(values.size()));
    }
}
