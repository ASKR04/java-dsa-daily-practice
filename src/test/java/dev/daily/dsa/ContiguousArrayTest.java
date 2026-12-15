package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ContiguousArrayTest {
    @Test
    void usesTheEarliestOccurrenceOfEachBalance() {
        assertEquals(6, ContiguousArray.longestBalancedLength(new int[] {0, 1, 0, 1, 0, 1}));
        assertEquals(4, ContiguousArray.longestBalancedLength(new int[] {1, 1, 1, 0, 0}));
    }

    @Test
    void handlesEmptyAndUniformInputsAndDoesNotMutate() {
        assertEquals(0, ContiguousArray.longestBalancedLength(new int[0]));
        int[] bits = {0, 0, 0};
        assertEquals(0, ContiguousArray.longestBalancedLength(bits));
        assertArrayEquals(new int[] {0, 0, 0}, bits);
    }

    @Test
    void rejectsInvalidInput() {
        assertThrows(NullPointerException.class, () -> ContiguousArray.longestBalancedLength(null));
        assertThrows(IllegalArgumentException.class,
                () -> ContiguousArray.longestBalancedLength(new int[] {0, 1, 2}));
    }

    @Test
    void agreesWithDirectEnumerationForAllShortBinaryArrays() {
        for (int length = 0; length <= 8; length++) {
            for (int mask = 0; mask < (1 << length); mask++) {
                int[] bits = new int[length];
                for (int index = 0; index < length; index++) {
                    bits[index] = (mask >>> index) & 1;
                }
                assertEquals(bruteForce(bits), ContiguousArray.longestBalancedLength(bits));
            }
        }
    }

    private static int bruteForce(int[] bits) {
        int longest = 0;
        for (int start = 0; start < bits.length; start++) {
            int ones = 0;
            for (int end = start; end < bits.length; end++) {
                ones += bits[end];
                int length = end - start + 1;
                if (ones * 2 == length) {
                    longest = Math.max(longest, length);
                }
            }
        }
        return longest;
    }
}
