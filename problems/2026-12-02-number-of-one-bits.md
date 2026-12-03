# Number of 1 Bits

- Date: 2026-12-02
- Difficulty: Easy
- Topic: Bit Manipulation
- Pattern: Clear the least significant set bit

## Problem

Given a Java `int`, count the ones in its 32-bit representation.
For example, `0b1011` has three set bits, `0` has none, and `-1`
has all 32 bits set.

## Approach

For a nonzero value, subtracting one clears its rightmost set bit and
sets every bit below it. ANDing the original value with that result
keeps all higher bits and clears the rightmost set bit. Repeat until
the value is zero, counting the iterations. Java's fixed-width integer
arithmetic makes this work even when the sign bit is the only one set.

## Complexity

- Time: `O(k)` for `k` set bits, with at most 32 iterations.
- Auxiliary space: `O(1)`.
