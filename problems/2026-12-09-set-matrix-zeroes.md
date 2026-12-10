# Set Matrix Zeroes

- Date: 2026-12-09
- Difficulty: Medium
- Topic: Matrix
- Pattern: Reuse the first row and column as markers

## Problem

Given a rectangular integer matrix with distinct row arrays, zero every
row and column containing an original zero. Modify the matrix in place
using constant auxiliary space. Do not let newly written zeroes trigger
additional changes. A matrix with no rows or no columns is unchanged.

## Approach

First record whether the first row and first column originally contained
any zero. For each zero in the remaining cells, write a marker at the start
of its row and at the top of its column. Revisit only the interior cells
and zero each one whose row or column is marked. Finally use the saved
flags to update the two borders. The flags keep the original states of
the borders separate even though both share the upper-left cell.

## Complexity

For an `m x n` matrix, time is `O(m + m*n)` including row validation,
and auxiliary space is `O(1)`.
