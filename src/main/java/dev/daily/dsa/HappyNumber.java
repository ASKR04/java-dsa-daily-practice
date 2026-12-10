package dev.daily.dsa;

/** Detects whether repeated sums of squared decimal digits reach one. */
public final class HappyNumber {
    private HappyNumber() {
    }

    public static boolean isHappy(int number) {
        if (number <= 0) {
            return false;
        }

        int slow = number;
        int fast = number;
        do {
            slow = digitSquareSum(slow);
            fast = digitSquareSum(digitSquareSum(fast));
        } while (slow != fast);
        return slow == 1;
    }

    private static int digitSquareSum(int number) {
        int sum = 0;
        while (number != 0) {
            int digit = number % 10;
            sum += digit * digit;
            number /= 10;
        }
        return sum;
    }
}
