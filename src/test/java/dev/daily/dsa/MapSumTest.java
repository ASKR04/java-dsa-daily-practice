package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MapSumTest {
    @Test
    void aggregatesKeysWithSharedPrefixes() {
        MapSum map = new MapSum();
        map.insert("apple", 3);
        map.insert("app", 2);
        map.insert("banana", 7);

        assertEquals(5L, map.sum("app"));
        assertEquals(3L, map.sum("apple"));
        assertEquals(7L, map.sum("b"));
        assertEquals(0L, map.sum("apps"));
    }

    @Test
    void appliesOnlyTheDifferenceWhenReplacingValues() {
        MapSum map = new MapSum();
        map.insert("apple", Integer.MAX_VALUE);
        map.insert("app", Integer.MAX_VALUE);
        assertEquals(4_294_967_294L, map.sum("app"));

        map.insert("apple", Integer.MIN_VALUE);
        map.insert("apple", Integer.MIN_VALUE);
        assertEquals(-1L, map.sum("app"));
        map.insert("apple", 0);
        assertEquals(Integer.MAX_VALUE, map.sum("app"));
    }

    @Test
    void treatsTheEmptyPrefixAsTheSumOfAllKeys() {
        MapSum map = new MapSum();
        assertEquals(0L, map.sum(""));
        map.insert("", 5);
        map.insert("a", 2);
        map.insert("", -1);
        assertEquals(1L, map.sum(""));
        assertEquals(2L, map.sum("a"));
    }

    @Test
    void rejectsInvalidKeysAndPrefixes() {
        MapSum map = new MapSum();
        map.insert("a", 3);
        assertThrows(IllegalArgumentException.class, () -> map.insert("ab!", 7));
        assertEquals(3L, map.sum("a"));
        assertThrows(IllegalArgumentException.class, () -> map.sum("z!"));
        assertThrows(NullPointerException.class, () -> map.sum(null));
    }
}
