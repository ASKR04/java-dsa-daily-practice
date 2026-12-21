package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class RangeMinimumQueryTest {
    @Test
    void queriesAndUpdatesNonPowerOfTwoLengths() {
        RangeMinimumQuery query = new RangeMinimumQuery(new int[] {7, -2, 5, 1, 8});
        assertEquals(-2, query.minimum(0, 4));
        assertEquals(1, query.minimum(2, 4));
        query.update(1, 9);
        assertEquals(1, query.minimum(0, 4));
        query.update(4, -10);
        assertEquals(-10, query.minimum(3, 4));
    }

    @Test
    void handlesExtremeValuesAndCopiesTheInput() {
        int[] numbers = {Integer.MAX_VALUE};
        RangeMinimumQuery query = new RangeMinimumQuery(numbers);
        numbers[0] = Integer.MIN_VALUE;
        assertEquals(Integer.MAX_VALUE, query.minimum(0, 0));
        query.update(0, Integer.MIN_VALUE);
        assertEquals(Integer.MIN_VALUE, query.minimum(0, 0));
    }

    @Test
    void rejectsInvalidIndicesAndRanges() {
        RangeMinimumQuery query = new RangeMinimumQuery(new int[] {1, 2});
        assertThrows(IndexOutOfBoundsException.class, () -> query.update(-1, 0));
        assertThrows(IndexOutOfBoundsException.class, () -> query.minimum(0, 2));
        assertThrows(IllegalArgumentException.class, () -> query.minimum(1, 0));
        assertThrows(IndexOutOfBoundsException.class,
                () -> new RangeMinimumQuery(new int[0]).minimum(0, 0));
        assertThrows(NullPointerException.class, () -> new RangeMinimumQuery(null));
    }

    @Test
    void agreesWithLinearScansAfterRandomUpdates() {
        Random random = new Random(141);
        for (int size = 1; size <= 30; size++) {
            int[] values = random.ints(size).toArray();
            RangeMinimumQuery query = new RangeMinimumQuery(values);
            for (int trial = 0; trial < 100; trial++) {
                int index = random.nextInt(size);
                values[index] = random.nextInt();
                query.update(index, values[index]);
                int left = random.nextInt(size);
                int right = left + random.nextInt(size - left);
                int expected = Integer.MAX_VALUE;
                for (int i = left; i <= right; i++) {
                    expected = Math.min(expected, values[i]);
                }
                assertEquals(expected, query.minimum(left, right));
            }
        }
    }
}
