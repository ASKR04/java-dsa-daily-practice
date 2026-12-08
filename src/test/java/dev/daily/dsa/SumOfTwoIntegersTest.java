package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class SumOfTwoIntegersTest {
    @Test
    void propagatesCarriesAndHandlesZero() {
        assertEquals(16, SumOfTwoIntegers.add(15, 1));
        assertEquals(42, SumOfTwoIntegers.add(0, 42));
        assertEquals(42, SumOfTwoIntegers.add(42, 0));
    }

    @Test
    void addsSignedValuesAndWrapsAtIntegerBoundaries() {
        assertEquals(0, SumOfTwoIntegers.add(-1, 1));
        assertEquals(-11, SumOfTwoIntegers.add(-5, -6));
        assertEquals(Integer.MIN_VALUE, SumOfTwoIntegers.add(Integer.MAX_VALUE, 1));
        assertEquals(Integer.MAX_VALUE, SumOfTwoIntegers.add(Integer.MIN_VALUE, -1));
    }

    @Test
    void agreesWithJavaAdditionForSeededInputs() {
        Random random = new Random(131);
        for (int trial = 0; trial < 1_000; trial++) {
            int left = random.nextInt();
            int right = random.nextInt();
            assertEquals(left + right, SumOfTwoIntegers.add(left, right));
        }
    }
}
