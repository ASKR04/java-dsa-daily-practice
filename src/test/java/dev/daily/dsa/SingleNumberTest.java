package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SingleNumberTest {
    @Test
    void cancelsNonAdjacentPairsWithoutReorderingTheInput() {
        int[] numbers = {4, 1, 2, 1, 2};
        assertEquals(4, SingleNumber.find(numbers));
        assertArrayEquals(new int[] {4, 1, 2, 1, 2}, numbers);
    }

    @Test
    void supportsZeroAndNegativeValues() {
        assertEquals(0, SingleNumber.find(new int[] {-7, 0, -7}));
        assertEquals(Integer.MIN_VALUE,
                SingleNumber.find(new int[] {9, Integer.MIN_VALUE, 9}));
    }

    @Test
    void returnsTheOnlyElementForSingletonInput() {
        assertEquals(-1, SingleNumber.find(new int[] {-1}));
    }

    @Test
    void rejectsNullAndEvenLengthInputs() {
        assertThrows(NullPointerException.class, () -> SingleNumber.find(null));
        assertThrows(IllegalArgumentException.class, () -> SingleNumber.find(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> SingleNumber.find(new int[] {1, 1}));
    }
}
