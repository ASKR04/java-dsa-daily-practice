package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class RangeSumQueryMutableTest {
    @Test
    void updatesValuesAndQueriesInclusiveRanges() {
        RangeSumQueryMutable sums = new RangeSumQueryMutable(new int[] {1, 3, 5});
        assertEquals(9L, sums.sumRange(0, 2));
        sums.update(1, 2);
        assertEquals(8L, sums.sumRange(0, 2));
        assertEquals(7L, sums.sumRange(1, 2));
        assertEquals(2L, sums.sumRange(1, 1));
    }

    @Test
    void isolatesInputAndHandlesWideSumsAndDeltas() {
        int[] numbers = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        RangeSumQueryMutable sums = new RangeSumQueryMutable(numbers);
        numbers[0] = 0;
        assertEquals(-1L, sums.sumRange(0, 1));
        sums.update(0, Integer.MAX_VALUE);
        assertEquals(4_294_967_294L, sums.sumRange(0, 1));
        assertEquals(0, numbers[0]);
    }

    @Test
    void agreesWithDirectSummationAfterMixedOperations() {
        Random random = new Random(140);
        int[] numbers = new int[37];
        RangeSumQueryMutable sums = new RangeSumQueryMutable(numbers);
        for (int trial = 0; trial < 1_000; trial++) {
            int index = random.nextInt(numbers.length);
            int value = random.nextInt();
            numbers[index] = value;
            sums.update(index, value);

            int left = random.nextInt(numbers.length);
            int right = left + random.nextInt(numbers.length - left);
            long expected = 0;
            for (int i = left; i <= right; i++) {
                expected += numbers[i];
            }
            assertEquals(expected, sums.sumRange(left, right));
        }
    }

    @Test
    void rejectsInvalidIndicesAndRanges() {
        RangeSumQueryMutable sums = new RangeSumQueryMutable(new int[] {1, 2});
        assertThrows(IndexOutOfBoundsException.class, () -> sums.update(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> sums.sumRange(0, 2));
        assertThrows(IllegalArgumentException.class, () -> sums.sumRange(1, 0));
        assertThrows(IndexOutOfBoundsException.class,
                () -> new RangeSumQueryMutable(new int[0]).sumRange(0, 0));
    }
}
