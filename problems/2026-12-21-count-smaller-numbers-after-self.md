# Count of Smaller Numbers After Self

- Date: 2026-12-21
- Difficulty: Hard
- Topic: Fenwick Tree, Sorting
- Pattern: Coordinate compression and suffix frequencies

## Problem

For each element of an integer array, count the elements strictly smaller
than it that occur at later indices. For example, [5, 2, 6, 1] produces
[2, 1, 1, 0]. Equal elements do not count.

## Approach

Sort a copy and compact its distinct values into ascending order.
Binary search gives each input value a one-based rank without allocating
space across the entire integer range.

Scan the input from right to left. A Fenwick tree stores frequencies of
ranks already encountered. Query the prefix ending at rank minus one
to count strictly smaller elements, then increment the current rank.
At each step the tree represents exactly the suffix to the right.
The original array is unchanged.

## Complexity

- Time: O(n log n) for sorting, rank lookup, and Fenwick operations.
- Auxiliary space: O(n) for the sorted copy and frequency tree, excluding the result.
