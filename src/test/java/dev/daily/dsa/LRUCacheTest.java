package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import org.junit.jupiter.api.Test;

class LRUCacheTest {
    @Test
    void readsAndUpdatesRefreshRecency() {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        assertEquals(10, cache.get(1));
        cache.put(3, 30);
        assertEquals(-1, cache.get(2));
        cache.put(1, 11);
        cache.put(4, 40);
        assertEquals(-1, cache.get(3));
        assertEquals(11, cache.get(1));
        assertEquals(40, cache.get(4));
    }

    @Test
    void handlesZeroAndSingleEntryCapacity() {
        LRUCache empty = new LRUCache(0);
        empty.put(1, 1);
        assertEquals(-1, empty.get(1));
        LRUCache single = new LRUCache(1);
        single.put(1, 1);
        single.put(2, 2);
        assertEquals(-1, single.get(1));
        assertEquals(2, single.get(2));
        assertThrows(IllegalArgumentException.class, () -> new LRUCache(-1));
    }

    @Test
    void matchesAnAccessOrderedMapOnMixedOperations() {
        Random random = new Random(143);
        for (int capacity = 0; capacity <= 8; capacity++) {
            LRUCache cache = new LRUCache(capacity);
            Map<Integer, Integer> expected = new LinkedHashMap<>(16, 0.75f, true);
            for (int trial = 0; trial < 500; trial++) {
                int key = random.nextInt(12);
                if (random.nextBoolean()) {
                    int value = random.nextInt(100);
                    cache.put(key, value);
                    expected.put(key, value);
                    if (expected.size() > capacity) {
                        expected.remove(expected.keySet().iterator().next());
                    }
                } else {
                    assertEquals(expected.getOrDefault(key, -1).intValue(), cache.get(key));
                }
            }
        }
    }
}
