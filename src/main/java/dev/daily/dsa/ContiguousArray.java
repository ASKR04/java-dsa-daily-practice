package dev.daily.dsa;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Finds the longest contiguous run containing equally many zeroes and ones. */
public final class ContiguousArray {
    private ContiguousArray() {
    }

    public static int longestBalancedLength(int[] bits) {
        Objects.requireNonNull(bits, "bits must not be null");
        Map<Integer, Integer> earliest = new HashMap<>();
        earliest.put(0, -1);

        int balance = 0;
        int longest = 0;
        for (int index = 0; index < bits.length; index++) {
            int bit = bits[index];
            if (bit != 0 && bit != 1) {
                throw new IllegalArgumentException("bits must contain only zeroes and ones");
            }
            balance += bit == 0 ? -1 : 1;
            Integer previous = earliest.putIfAbsent(balance, index);
            if (previous != null) {
                longest = Math.max(longest, index - previous);
            }
        }
        return longest;
    }
}
