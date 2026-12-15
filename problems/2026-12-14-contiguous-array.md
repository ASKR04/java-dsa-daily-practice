# Contiguous Array

- Date: 2026-12-14
- Difficulty: Medium
- Topic: Prefix Sum, Hash Map
- Pattern: Keep the earliest index for each prefix balance

## Problem

Given an array containing only zeroes and ones, return the length of its
longest contiguous subarray with equal counts of both values. Return zero
if no such nonempty subarray exists. For example, `[1, 1, 1, 0, 0]` gives
`4` because its last four entries are balanced.

## Approach

Treat zero as -1 and one as +1. A subarray is balanced exactly when its
ending prefix has the same balance as the prefix before its start. For
each ending index, pair it with the earliest index that had the same
balance, since that gives the longest possible subarray ending there.
Unlike Subarray Sum Equals K, where every matching prefix contributes
to the count, here only the earliest occurrence matters.

Seed balance zero at index -1 so a balanced subarray can start at
index zero. Keep the largest distance found during the scan.

## Complexity

- Time: `O(n)` expected with a hash map.
- Auxiliary space: `O(n)`.
