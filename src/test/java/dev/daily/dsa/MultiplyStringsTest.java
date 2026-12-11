package dev.daily.dsa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigInteger;
import java.util.Random;
import org.junit.jupiter.api.Test;

class MultiplyStringsTest {
    @Test
    void combinesPartialProductsAndCarries() {
        assertEquals("56088", MultiplyStrings.multiply("123", "456"));
        assertEquals("99980001", MultiplyStrings.multiply("9999", "9999"));
        assertEquals("630", MultiplyStrings.multiply("7", "90"));
    }

    @Test
    void normalizesLeadingZeroesAndZeroProducts() {
        assertEquals("36", MultiplyStrings.multiply("00012", "003"));
        assertEquals("0", MultiplyStrings.multiply("987654321", "000"));
    }

    @Test
    void matchesBigIntegerForLongUnequalOperands() {
        Random random = new Random(137);
        for (int trial = 0; trial < 100; trial++) {
            BigInteger first = new BigInteger(250, random);
            BigInteger second = new BigInteger(1 + random.nextInt(350), random);
            assertEquals(first.multiply(second).toString(),
                    MultiplyStrings.multiply(first.toString(), second.toString()));
        }
    }

    @Test
    void rejectsInvalidOperandsEvenWhenTheOtherOperandIsZero() {
        assertThrows(IllegalArgumentException.class, () -> MultiplyStrings.multiply("0", ""));
        assertThrows(IllegalArgumentException.class, () -> MultiplyStrings.multiply("-3", "0"));
        assertThrows(IllegalArgumentException.class, () -> MultiplyStrings.multiply("1", "2a"));
        assertThrows(NullPointerException.class, () -> MultiplyStrings.multiply("1", null));
    }
}
