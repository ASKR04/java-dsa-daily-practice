package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.junit.jupiter.api.Test;

class LFUCacheTest {
    @Test
    void evictsByFrequencyBeforeRecency() {
        LFUCache cache = new LFUCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        cache.get(1);
        cache.get(1);
        cache.get(2);
        cache.put(3, 30);
        assertEquals(-1, cache.get(2));
        assertEquals(10, cache.get(1));
        assertEquals(30, cache.get(3));
    }

    @Test
    void updatesPromoteEntriesAndTiesEvictTheOldest() {
        LFUCache cache = new LFUCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(1, 11);
        cache.get(2);
        cache.put(3, 30);
        assertEquals(-1, cache.get(1));
        assertEquals(20, cache.get(2));
    }

    @Test
    void handlesZeroCapacity() {
        LFUCache cache = new LFUCache(0);
        cache.put(1, 10);
        assertEquals(-1, cache.get(1));
        assertThrows(IllegalArgumentException.class, () -> new LFUCache(-1));
    }

    @Test
    void matchesAnIndependentScanningOracle() {
        Random random = new Random(144);
        for (int capacity = 0; capacity <= 6; capacity++) {
            LFUCache cache = new LFUCache(capacity);
            // Each oracle entry holds value, frequency, and last access time.
            Map<Integer, int[]> oracle = new HashMap<>();
            for (int time = 0; time < 500; time++) {
                int key = random.nextInt(10);
                int[] entry = oracle.get(key);
                if (random.nextBoolean()) {
                    int value = random.nextInt(100);
                    cache.put(key, value);
                    if (capacity == 0) {
                        continue;
                    }
                    if (entry != null) {
                        entry[0] = value;
                        entry[1]++;
                        entry[2] = time;
                    } else {
                        if (oracle.size() == capacity) {
                            int oldest = oracle.entrySet().stream().min((a, b) -> {
                                int frequency = Integer.compare(a.getValue()[1], b.getValue()[1]);
                                return frequency != 0 ? frequency
                                        : Integer.compare(a.getValue()[2], b.getValue()[2]);
                            }).orElseThrow().getKey();
                            oracle.remove(oldest);
                        }
                        oracle.put(key, new int[] {value, 1, time});
                    }
                } else {
                    assertEquals(entry == null ? -1 : entry[0], cache.get(key));
                    if (entry != null) {
                        entry[1]++;
                        entry[2] = time;
                    }
                }
            }
        }
    }
}
