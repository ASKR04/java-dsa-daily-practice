package dev.daily.dsa;

import java.util.Objects;

/** Supports point replacements and inclusive range minimum queries. */
public final class RangeMinimumQuery {
    private final int size;
    private final int[] tree;

    public RangeMinimumQuery(int[] numbers) {
        Objects.requireNonNull(numbers, "numbers must not be null");
        size = numbers.length;
        tree = new int[Math.multiplyExact(size, 2)];
        System.arraycopy(numbers, 0, tree, size, size);
        for (int node = size - 1; node > 0; node--) {
            tree[node] = Math.min(tree[node * 2], tree[node * 2 + 1]);
        }
    }

    public void update(int index, int value) {
        Objects.checkIndex(index, size);
        int node = size + index;
        tree[node] = value;
        while (node > 1) {
            node /= 2;
            tree[node] = Math.min(tree[node * 2], tree[node * 2 + 1]);
        }
    }

    public int minimum(int left, int right) {
        Objects.checkIndex(left, size);
        Objects.checkIndex(right, size);
        if (left > right) {
            throw new IllegalArgumentException("left must not exceed right");
        }

        int start = size + left;
        int end = size + right + 1;
        int result = Integer.MAX_VALUE;
        while (start < end) {
            if ((start & 1) != 0) {
                result = Math.min(result, tree[start++]);
            }
            if ((end & 1) != 0) {
                result = Math.min(result, tree[--end]);
            }
            start /= 2;
            end /= 2;
        }
        return result;
    }
}
