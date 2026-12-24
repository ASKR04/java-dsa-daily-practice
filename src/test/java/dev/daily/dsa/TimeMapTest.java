package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TimeMapTest {
    @Test
    void returnsTheLatestVersionAtOrBeforeTheQuery() {
        TimeMap map = new TimeMap();
        map.set("color", "blue", 10);
        map.set("color", "red", 3);
        assertEquals("", map.get("color", 2));
        assertEquals("red", map.get("color", 3));
        assertEquals("red", map.get("color", 9));
        assertEquals("blue", map.get("color", 10));
        assertEquals("blue", map.get("color", 11));
    }

    @Test
    void replacesOnlyTheMatchingTimestampAndKeepsKeysIndependent() {
        TimeMap map = new TimeMap();
        map.set("a", "old", 1);
        map.set("a", "later", 2);
        map.set("b", "other", 1);
        map.set("a", "new", 1);
        assertEquals("new", map.get("a", 1));
        assertEquals("later", map.get("a", 2));
        assertEquals("other", map.get("b", 2));
        assertEquals("", map.get("missing", 2));
    }

    @Test
    void supportsExtremeTimestampsWithoutArithmetic() {
        TimeMap map = new TimeMap();
        map.set("k", "first", Integer.MIN_VALUE);
        map.set("k", "last", Integer.MAX_VALUE);
        assertEquals("first", map.get("k", Integer.MIN_VALUE));
        assertEquals("first", map.get("k", Integer.MAX_VALUE - 1));
        assertEquals("last", map.get("k", Integer.MAX_VALUE));
    }

    @Test
    void rejectsNullKeysAndValues() {
        TimeMap map = new TimeMap();
        assertThrows(NullPointerException.class, () -> map.set(null, "v", 0));
        assertThrows(NullPointerException.class, () -> map.set("k", null, 0));
        assertThrows(NullPointerException.class, () -> map.get(null, 0));
    }
}
