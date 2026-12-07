package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class ReverseBitsTest {
    @Test
    void reversesAllBitsIncludingLeadingZeros() {
        assertEquals(0xE0000000, ReverseBits.reverse(7));
        assertEquals(Integer.MIN_VALUE, ReverseBits.reverse(1));
        assertEquals(1, ReverseBits.reverse(Integer.MIN_VALUE));
    }

    @Test
    void handlesUniformAndAlternatingPatterns() {
        assertEquals(0, ReverseBits.reverse(0));
        assertEquals(-1, ReverseBits.reverse(-1));
        assertEquals(0x55555555, ReverseBits.reverse(0xAAAAAAAA));
    }

    @Test
    void matchesTheStandardLibraryAndReversesBackToTheInput() {
        Random random = new Random(130);
        for (int trial = 0; trial < 1_000; trial++) {
            int value = random.nextInt();
            int reversed = ReverseBits.reverse(value);
            assertEquals(Integer.reverse(value), reversed);
            assertEquals(value, ReverseBits.reverse(reversed));
        }
    }
}
