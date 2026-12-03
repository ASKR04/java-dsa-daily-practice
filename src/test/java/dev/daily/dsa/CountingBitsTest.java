package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CountingBitsTest {
    @Test
    void includesZeroEvenWhenItIsTheOnlyValue() {
        assertArrayEquals(new int[] {0}, CountingBits.countUpTo(0));
    }

    @Test
    void countsAcrossAPowerOfTwoBoundary() {
        assertArrayEquals(new int[] {0, 1, 1, 2, 1, 2, 2, 3, 1},
                CountingBits.countUpTo(8));
    }

    @Test
    void matchesIndependentBitCounts() {
        int[] counts = CountingBits.countUpTo(4_097);
        for (int value = 0; value <= 4_097; value++) {
            assertEquals(Integer.bitCount(value), counts[value], "value " + value);
        }
    }

    @Test
    void rejectsBoundsThatCannotProduceAnArrayLength() {
        assertThrows(IllegalArgumentException.class, () -> CountingBits.countUpTo(-1));
        assertThrows(IllegalArgumentException.class,
                () -> CountingBits.countUpTo(Integer.MAX_VALUE));
    }
}
