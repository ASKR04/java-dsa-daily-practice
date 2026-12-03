package dev.daily.dsa;

/** Counts set bits in the 32-bit representation of an int. */
public final class NumberOfOneBits {
    private NumberOfOneBits() {
    }

    public static int count(int value) {
        int count = 0;
        while (value != 0) {
            value &= value - 1;
            count++;
        }
        return count;
    }
}
