package dev.daily.dsa;

/** Raises a double to a signed integer power by repeated squaring. */
public final class FastPower {
    private FastPower() {
    }

    public static double pow(double base, int exponent) {
        long remaining = exponent;
        if (remaining < 0) {
            base = 1.0 / base;
            remaining = -remaining;
        }

        double result = 1.0;
        while (remaining != 0) {
            if ((remaining & 1L) != 0) {
                result *= base;
            }
            base *= base;
            remaining >>>= 1;
        }
        return result;
    }
}
