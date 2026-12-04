package dev.daily.dsa;

import java.util.Objects;

/** Finds the unpaired value when every other value appears exactly twice. */
public final class SingleNumber {
    private SingleNumber() {
    }

    public static int find(int[] numbers) {
        Objects.requireNonNull(numbers, "numbers must not be null");
        if ((numbers.length & 1) == 0) {
            throw new IllegalArgumentException("numbers must have odd length");
        }

        int unpaired = 0;
        for (int number : numbers) {
            unpaired ^= number;
        }
        return unpaired;
    }
}
