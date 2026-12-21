# Range Minimum Query - Mutable

- Date: 2026-12-21
- Difficulty: Medium
- Topic: Segment Tree
- Pattern: Combine disjoint blocks using a minimum operation

## Problem

Maintain an integer array under point replacements and inclusive minimum
queries. For example, the minimum of [7, -2, 5, 1, 8] between indices 2 and
4 is 1. Negative values and repeated minima are allowed.

## Approach

Use a compact iterative segment tree. Store the input values in the second
half of an array of length 2n. Build the internal nodes bottom-up by taking
the minimum of their two children. Replacing a value requires updating only
its leaf and ancestors.

Translate an inclusive query into a half-open interval of leaf positions.
When its left boundary is odd, consume that node before advancing; when
its right boundary is odd, move back one position and consume that node.
The remaining nodes form complete sibling pairs, so divide both boundaries
by two and repeat. Every requested leaf is covered exactly once. Minimum
is associative and commutative, so this layout works even when n is not a
power of two. Unlike prefix sums, prefix minima cannot be subtracted to
recover an arbitrary range minimum.

## Complexity

- Build: O(n).
- Update and query: O(log n).
- Space: O(n).
