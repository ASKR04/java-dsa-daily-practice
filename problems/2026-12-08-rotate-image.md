# Rotate Image

- Date: 2026-12-08
- Difficulty: Medium
- Topic: Matrix
- Pattern: Transpose and reverse rows

## Problem

Rotate an `n x n` integer matrix 90 degrees clockwise in place. Do not
allocate another matrix or replace its rows. The rows must be distinct
arrays of length `n`. An empty matrix is unchanged.

## Approach

Transpose the matrix by swapping each entry above the main diagonal with
its reflected entry below the diagonal. Then reverse each row. Transposition
moves `(row, column)` to `(column, row)`; row reversal moves it the rest of
the way to `(column, n - 1 - row)`, the clockwise rotation.

For example, `[[1, 2], [3, 4]]` transposes to `[[1, 3], [2, 4]]` and
then becomes `[[3, 1], [4, 2]]`.

## Complexity

- Time: `O(n^2)`.
- Auxiliary space: `O(1)`.
