package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class HappyNumberTest {
    @Test
    void recognizesFixedPointAndMultiStepHappyNumbers() {
        assertTrue(HappyNumber.isHappy(1));
        assertTrue(HappyNumber.isHappy(19));
        assertTrue(HappyNumber.isHappy(100));
    }

    @Test
    void rejectsUnhappyCyclesAndNonpositiveInputs() {
        assertFalse(HappyNumber.isHappy(2));
        assertFalse(HappyNumber.isHappy(4));
        assertFalse(HappyNumber.isHappy(0));
        assertFalse(HappyNumber.isHappy(-19));
        assertFalse(HappyNumber.isHappy(Integer.MIN_VALUE));
    }

    @Test
    void agreesWithAVisitedSetOracle() {
        for (int number = 1; number <= 2_000; number++) {
            assertEquals(byVisitedSet(number), HappyNumber.isHappy(number), "number " + number);
        }
        assertEquals(byVisitedSet(Integer.MAX_VALUE), HappyNumber.isHappy(Integer.MAX_VALUE));
    }

    private static boolean byVisitedSet(int number) {
        Set<Integer> seen = new HashSet<>();
        while (number != 1 && seen.add(number)) {
            number = Integer.toString(number).chars()
                    .map(character -> character - '0')
                    .map(digit -> digit * digit)
                    .sum();
        }
        return number == 1;
    }
}
