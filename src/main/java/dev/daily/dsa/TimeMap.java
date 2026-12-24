package dev.daily.dsa;

import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.TreeMap;

/** Stores a separate timestamped history for each key. */
public final class TimeMap {
    private final Map<String, NavigableMap<Integer, String>> histories = new HashMap<>();

    public void set(String key, String value, int timestamp) {
        Objects.requireNonNull(key, "key must not be null");
        Objects.requireNonNull(value, "value must not be null");
        histories.computeIfAbsent(key, ignored -> new TreeMap<>()).put(timestamp, value);
    }

    public String get(String key, int timestamp) {
        Objects.requireNonNull(key, "key must not be null");
        NavigableMap<Integer, String> history = histories.get(key);
        if (history == null) {
            return "";
        }
        Map.Entry<Integer, String> version = history.floorEntry(timestamp);
        return version == null ? "" : version.getValue();
    }
}
