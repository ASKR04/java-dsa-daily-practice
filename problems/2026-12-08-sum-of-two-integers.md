# Sum of Two Integers

- Date: 2026-12-08
- Difficulty: Medium
- Topic: Bit Manipulation
- Pattern: Add without carry, then propagate carries

## Problem

Given two signed 32-bit integers, return their sum without using arithmetic
addition or subtraction. Match Java's `int` behavior when a result overflows.
For example, `15` and `1` produce `16`.

## Approach

XOR gives the sum of each pair of bits without carries. AND identifies the
positions where both bits are set; shift that mask left once to place the
carries in the columns where they belong. Replace the operands with the
carry-free sum and the carry mask, which together preserve the original sum
modulo `2^32`.

Repeat until the carry mask is zero. The lowest possible carry moves left
each round, so the process terminates even for negative values. Bits shifted
past the high end are discarded, just as in ordinary Java integer addition.

## Complexity

- Time: `O(w)` for a word of width `w`, at most 32 rounds in Java.
- Auxiliary space: `O(1)`.
