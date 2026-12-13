package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class SubarraySumEqualsKTest {
    @Test
    void countsOverlappingSubarraysAndHandlesNegativeValues() {
        assertEquals(2L, SubarraySumEqualsK.count(new int[] {1, 1, 1}, 2));
        assertEquals(3L, SubarraySumEqualsK.count(new int[] {1, -1, 1}, 1));
        assertEquals(0L, SubarraySumEqualsK.count(new int[0], 0));
    }

    @Test
    void handlesRepeatedPrefixesAndCountsBeyondTheIntRange() {
        assertEquals(6L, SubarraySumEqualsK.count(new int[] {0, 0, 0}, 0));
        assertEquals(2_147_516_416L, SubarraySumEqualsK.count(new int[65_536], 0));
    }

    @Test
    void doesNotMistakeAnOverflowedSumForTheTarget() {
        assertEquals(0L, SubarraySumEqualsK.count(
                new int[] {Integer.MAX_VALUE, 1}, Integer.MIN_VALUE));
        assertThrows(NullPointerException.class, () -> SubarraySumEqualsK.count(null, 0));
    }

    @Test
    void agreesWithDirectEnumeration() {
        Random random = new Random(138);
        for (int trial = 0; trial < 250; trial++) {
            int[] numbers = random.ints(trial % 16, -5, 6).toArray();
            int target = random.nextInt(21) - 10;
            long expected = 0;
            for (int start = 0; start < numbers.length; start++) {
                long sum = 0;
                for (int end = start; end < numbers.length; end++) {
                    sum += numbers[end];
                    if (sum == target) {
                        expected++;
                    }
                }
            }
            assertEquals(expected, SubarraySumEqualsK.count(numbers, target));
        }
    }
}
