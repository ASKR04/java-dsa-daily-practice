# Counting Bits

- Date: 2026-12-03
- Difficulty: Easy
- Topic: Bit Manipulation, Dynamic Programming
- Pattern: Reuse the count after discarding the lowest bit

## Problem

Given a nonnegative integer `n`, return an array of length `n + 1` whose
entry at index `i` is the number of ones in the binary representation of
`i`. For example, `n = 5` yields `[0, 1, 1, 2, 1, 2]`. The output must fit
in a Java array.

## Approach

Zero has no set bits. For every positive value, shifting right discards its
lowest bit and gives a smaller index whose count is already known. Add that
count to `value & 1`, which is one exactly when the discarded bit was set.
For example, binary `101` reuses the count for `10` and adds one. This gives
constant work per value instead of recounting its bits from scratch.

## Complexity

- Time: `O(n + 1)`.
- Space: `O(n + 1)` for the result and `O(1)` auxiliary space.
