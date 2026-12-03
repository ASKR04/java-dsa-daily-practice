package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class NumberOfOneBitsTest {
    @Test
    void countsSparseAndEmptyBitPatterns() {
        assertEquals(3, NumberOfOneBits.count(0b1011));
        assertEquals(0, NumberOfOneBits.count(0));
        assertEquals(16, NumberOfOneBits.count(0xAAAAAAAA));
    }

    @Test
    void treatsTheSignBitLikeAnyOtherBit() {
        assertEquals(1, NumberOfOneBits.count(Integer.MIN_VALUE));
        assertEquals(31, NumberOfOneBits.count(Integer.MAX_VALUE));
        assertEquals(32, NumberOfOneBits.count(-1));
    }

    @Test
    void agreesWithJavaBitCountAcrossReproducibleInputs() {
        Random random = new Random(127);
        for (int trial = 0; trial < 1_000; trial++) {
            int value = random.nextInt();
            assertEquals(Integer.bitCount(value), NumberOfOneBits.count(value));
        }
    }
}
