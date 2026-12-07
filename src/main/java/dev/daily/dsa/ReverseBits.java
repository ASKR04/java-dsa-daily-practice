package dev.daily.dsa;

/** Reverses all 32 bits of an int, including leading zeros. */
public final class ReverseBits {
    private ReverseBits() {
    }

    public static int reverse(int value) {
        int reversed = 0;
        for (int bit = 0; bit < Integer.SIZE; bit++) {
            reversed = (reversed << 1) | (value & 1);
            value >>>= 1;
        }
        return reversed;
    }
}
