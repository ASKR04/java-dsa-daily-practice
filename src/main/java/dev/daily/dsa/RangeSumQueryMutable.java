package dev.daily.dsa;

import java.util.Objects;

/** Supports point replacement and inclusive range sums using a Fenwick tree. */
public final class RangeSumQueryMutable {
    private final int[] values;
    private final long[] tree;

    public RangeSumQueryMutable(int[] numbers) {
        values = Objects.requireNonNull(numbers, "numbers must not be null").clone();
        tree = new long[Math.addExact(values.length, 1)];
        for (int index = 0; index < values.length; index++) {
            add(index, values[index]);
        }
    }

    public void update(int index, int value) {
        Objects.checkIndex(index, values.length);
        long difference = (long) value - values[index];
        values[index] = value;
        add(index, difference);
    }

    public long sumRange(int left, int right) {
        Objects.checkIndex(left, values.length);
        Objects.checkIndex(right, values.length);
        if (left > right) {
            throw new IllegalArgumentException("left must not exceed right");
        }
        return prefix(right + 1) - prefix(left);
    }

    private void add(int index, long difference) {
        for (long position = (long) index + 1; position < tree.length;
                position += position & -position) {
            tree[(int) position] += difference;
        }
    }

    private long prefix(int length) {
        long sum = 0;
        for (int position = length; position > 0; position -= position & -position) {
            sum += tree[position];
        }
        return sum;
    }
}
