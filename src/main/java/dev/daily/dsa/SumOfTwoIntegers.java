package dev.daily.dsa;

/** Adds two ints using bitwise operations with Java's normal wraparound. */
public final class SumOfTwoIntegers {
    private SumOfTwoIntegers() {
    }

    public static int add(int left, int right) {
        while (right != 0) {
            int carry = (left & right) << 1;
            left ^= right;
            right = carry;
        }
        return left;
    }
}
