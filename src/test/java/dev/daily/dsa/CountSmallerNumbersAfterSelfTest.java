package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class CountSmallerNumbersAfterSelfTest {
    @Test
    void countsStrictlySmallerValuesWithoutChangingInput() {
        int[] numbers = {5, 2, 6, 1};
        assertArrayEquals(new int[] {2, 1, 1, 0}, CountSmallerNumbersAfterSelf.count(numbers));
        assertArrayEquals(new int[] {5, 2, 6, 1}, numbers);
    }

    @Test
    void handlesDuplicatesNegativeValuesAndExtremeIntegers() {
        assertArrayEquals(new int[] {1, 1, 0, 0},
                CountSmallerNumbersAfterSelf.count(new int[] {2, 2, -1, 2}));
        assertArrayEquals(new int[] {2, 0, 0},
                CountSmallerNumbersAfterSelf.count(
                        new int[] {Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE}));
    }

    @Test
    void handlesEmptyAndSingletonInputs() {
        assertArrayEquals(new int[0], CountSmallerNumbersAfterSelf.count(new int[0]));
        assertArrayEquals(new int[] {0}, CountSmallerNumbersAfterSelf.count(new int[] {7}));
        assertThrows(NullPointerException.class, () -> CountSmallerNumbersAfterSelf.count(null));
    }

    @Test
    void agreesWithDirectCounting() {
        Random random = new Random(142);
        for (int trial = 0; trial < 500; trial++) {
            int[] numbers = random.ints(trial % 40, -10, 11).toArray();
            int[] expected = new int[numbers.length];
            for (int i = 0; i < numbers.length; i++) {
                for (int j = i + 1; j < numbers.length; j++) {
                    if (numbers[j] < numbers[i]) {
                        expected[i]++;
                    }
                }
            }
            assertArrayEquals(expected, CountSmallerNumbersAfterSelf.count(numbers));
        }
    }
}
