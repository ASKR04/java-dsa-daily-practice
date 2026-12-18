# Range Sum Query - Mutable

- Date: 2026-12-18
- Difficulty: Medium
- Topic: Fenwick Tree, Prefix Sum
- Pattern: Maintain partial sums under point updates

## Problem

Maintain an integer array supporting replacement of one element and the sum
of an inclusive index range. For example, the sum of [1, 3, 5] is 9;
replacing the middle element with 2 changes it to 8. Use long sums to avoid
32-bit overflow.

## Approach

A Fenwick tree stores sums over blocks of different sizes. At one-based
position p, the block length is p & -p, the lowest set bit. A prefix query
adds the block at p and removes that block by subtracting its length until
p becomes zero. The difference of two prefixes gives any range sum.

To replace an element, compute its change from the old value and add that
delta to every enclosing block, advancing by the lowest set bit each time.
The original array is copied so callers cannot invalidate the tree.

## Complexity

- Construction: O(n log n) by inserting each initial value.
- Update and query: O(log n) each.
- Space: O(n).
