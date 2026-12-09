# Spiral Matrix

- Date: 2026-12-09
- Difficulty: Medium
- Topic: Matrix
- Pattern: Shrinking traversal boundaries

## Problem

Given a rectangular integer matrix, return its values in clockwise spiral
order, starting in the upper-left corner. Visit each cell once without
modifying the input. An empty matrix or a matrix with no columns yields an
empty result.

## Approach

Keep four bounds around the unvisited rectangle. Traverse its top edge
left to right, its right edge top to bottom, its bottom edge right to
left, then its left edge bottom to top. Shrink the corresponding bound
after each pass so corners are not revisited. Before traversing the bottom
or left edge, check that the opposite bounds have not crossed: the last
layer may contain only one row or one column.

## Complexity

For an `m x n` matrix, time is `O(m + m*n)` including row validation.
The result uses `O(m*n)` space; the traversal uses `O(1)` auxiliary space.
