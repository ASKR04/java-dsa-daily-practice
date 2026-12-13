package dev.daily.dsa;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Counts nonempty contiguous subarrays whose sum is the target. */
public final class SubarraySumEqualsK {
    private SubarraySumEqualsK() {
    }

    public static long count(int[] numbers, int target) {
        Objects.requireNonNull(numbers, "numbers must not be null");

        Map<Long, Long> frequencies = new HashMap<>();
        frequencies.put(0L, 1L);
        long prefix = 0;
        long matches = 0;
        for (int number : numbers) {
            prefix += number;
            matches += frequencies.getOrDefault(prefix - target, 0L);
            frequencies.merge(prefix, 1L, Long::sum);
        }
        return matches;
    }
}
