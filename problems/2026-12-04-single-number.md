# Single Number

- Date: 2026-12-04
- Difficulty: Easy
- Topic: Bit Manipulation
- Pattern: Cancel pairs with XOR

## Problem

Given a non-empty integer array in which exactly one value occurs once
and all other values occur twice, return the value that occurs once.
For example, `[4, 1, 2, 1, 2]` returns `4`. The multiplicity rule is
an input precondition; the implementation only checks that the array
is non-null and has odd length.

## Approach

XOR all elements into an accumulator initialized to zero. XOR is
associative and commutative, so equal values cancel regardless of their
positions: `x ^ x = 0`. Since `0 ^ x = x`, the accumulator ends with
the unpaired value. The method works for negative values too and never
modifies the input.

## Complexity

- Time: `O(n)`.
- Auxiliary space: `O(1)`.
