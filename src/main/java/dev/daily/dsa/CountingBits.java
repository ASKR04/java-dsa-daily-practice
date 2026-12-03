package dev.daily.dsa;

/** Counts set bits for every integer in the inclusive range from zero to n. */
public final class CountingBits {
    private CountingBits() {
    }

    public static int[] countUpTo(int n) {
        if (n < 0 || n == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("n must be nonnegative and n + 1 must fit in an int");
        }

        int[] counts = new int[n + 1];
        for (int value = 1; value <= n; value++) {
            counts[value] = counts[value >>> 1] + (value & 1);
        }
        return counts;
    }
}
