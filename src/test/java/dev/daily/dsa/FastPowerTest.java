package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FastPowerTest {
    @Test
    void handlesPositiveNegativeAndZeroExponents() {
        assertEquals(1024.0, FastPower.pow(2.0, 10));
        assertEquals(0.125, FastPower.pow(2.0, -3));
        assertEquals(1.0, FastPower.pow(0.0, 0));
    }

    @Test
    void preservesTheParityOfNegativeBases() {
        assertEquals(-27.0, FastPower.pow(-3.0, 3));
        assertEquals(81.0, FastPower.pow(-3.0, 4));
        assertEquals(-0.125, FastPower.pow(-2.0, -3));
    }

    @Test
    void handlesTheFullExponentRange() {
        assertEquals(1.0, FastPower.pow(-1.0, Integer.MIN_VALUE));
        assertEquals(-1.0, FastPower.pow(-1.0, Integer.MAX_VALUE));
        assertEquals(0.0, FastPower.pow(2.0, Integer.MIN_VALUE));
        assertEquals(Double.POSITIVE_INFINITY, FastPower.pow(0.5, Integer.MIN_VALUE));
    }

    @Test
    void agreesWithMathPowWithinFloatingPointTolerance() {
        for (double base : new double[] {-1.3, -0.75, 0.8, 1.1, 2.0}) {
            for (int exponent = -50; exponent <= 50; exponent++) {
                double expected = Math.pow(base, exponent);
                assertEquals(expected, FastPower.pow(base, exponent),
                        Math.abs(expected) * 1e-12);
            }
        }
    }
}
