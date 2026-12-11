package dev.daily.dsa;

import java.util.Objects;

/** Multiplies nonnegative decimal strings without parsing them as integers. */
public final class MultiplyStrings {
    private MultiplyStrings() {
    }

    public static String multiply(String first, String second) {
        validate(first);
        validate(second);

        int[] digits = new int[first.length() + second.length()];
        for (int left = first.length() - 1; left >= 0; left--) {
            int factor = first.charAt(left) - '0';
            int carry = 0;
            for (int right = second.length() - 1; right >= 0; right--) {
                int position = left + right + 1;
                int total = factor * (second.charAt(right) - '0') + digits[position] + carry;
                digits[position] = total % 10;
                carry = total / 10;
            }
            digits[left] = carry;
        }

        int start = 0;
        while (start < digits.length - 1 && digits[start] == 0) {
            start++;
        }
        StringBuilder product = new StringBuilder(digits.length - start);
        for (int index = start; index < digits.length; index++) {
            product.append((char) ('0' + digits[index]));
        }
        return product.toString();
    }

    private static void validate(String number) {
        Objects.requireNonNull(number, "number must not be null");
        if (number.isEmpty()) {
            throw new IllegalArgumentException("number must not be empty");
        }
        for (int index = 0; index < number.length(); index++) {
            char digit = number.charAt(index);
            if (digit < '0' || digit > '9') {
                throw new IllegalArgumentException("number must contain only decimal digits");
            }
        }
    }
}
