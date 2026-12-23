package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.Test;

class RandomizedSetTest {
    @Test
    void handlesDuplicatesAndMissingRemovals() {
        RandomizedSet set = new RandomizedSet();
        assertTrue(set.insert(5));
        assertFalse(set.insert(5));
        assertFalse(set.remove(6));
        assertEquals(5, set.getRandom());
        assertTrue(set.remove(5));
        assertFalse(set.remove(5));
        assertThrows(NoSuchElementException.class, set::getRandom);
    }

    @Test
    void updatesTheMovedElementsIndexAfterRemoval() {
        RandomizedSet set = new RandomizedSet();
        set.insert(10);
        set.insert(20);
        set.insert(30);
        assertTrue(set.remove(10));
        assertTrue(set.remove(30));
        assertEquals(20, set.getRandom());
        assertTrue(set.insert(Integer.MIN_VALUE));
        assertTrue(set.remove(20));
        assertEquals(Integer.MIN_VALUE, set.getRandom());
    }

    @Test
    void agreesWithSetMembershipAcrossMixedOperations() {
        RandomizedSet set = new RandomizedSet();
        Set<Integer> expected = new HashSet<>();
        Random random = new Random(145);
        for (int trial = 0; trial < 2_000; trial++) {
            int value = random.nextInt(30) - 15;
            if (random.nextBoolean()) {
                assertEquals(expected.add(value), set.insert(value));
            } else {
                assertEquals(expected.remove(value), set.remove(value));
            }
            if (expected.isEmpty()) {
                assertThrows(NoSuchElementException.class, set::getRandom);
            } else {
                assertTrue(expected.contains(set.getRandom()));
            }
        }
        for (int value : expected) {
            assertTrue(set.remove(value));
        }
        assertThrows(NoSuchElementException.class, set::getRandom);
    }
}
