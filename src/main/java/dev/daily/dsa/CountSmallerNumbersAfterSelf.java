package dev.daily.dsa;

import java.util.Arrays;
import java.util.Objects;

/** Counts strictly smaller elements to the right of each input position. */
public final class CountSmallerNumbersAfterSelf {
    private CountSmallerNumbersAfterSelf() {
    }

    public static int[] count(int[] numbers) {
        Objects.requireNonNull(numbers, "numbers must not be null");
        int[] ranks = numbers.clone();
        Arrays.sort(ranks);
        int distinct = 0;
        for (int value : ranks) {
            if (distinct == 0 || ranks[distinct - 1] != value) {
                ranks[distinct++] = value;
            }
        }

        int[] tree = new int[Math.addExact(distinct, 1)];
        int[] result = new int[numbers.length];
        for (int index = numbers.length - 1; index >= 0; index--) {
            int rank = Arrays.binarySearch(ranks, 0, distinct, numbers[index]) + 1;
            for (int position = rank - 1; position > 0; position -= position & -position) {
                result[index] += tree[position];
            }
            for (long position = rank; position < tree.length; position += position & -position) {
                tree[(int) position]++;
            }
        }
        return result;
    }
}
