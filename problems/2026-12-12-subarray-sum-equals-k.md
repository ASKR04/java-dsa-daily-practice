# Subarray Sum Equals K

- Date: 2026-12-12
- Difficulty: Medium
- Topic: Prefix Sum, Hash Map
- Pattern: Count earlier prefixes with a given difference

## Problem

Given an integer array and a target, count the nonempty contiguous
subarrays that sum to the target. Values may be negative, zero, or
positive. For example, `[1, -1, 1]` contains three subarrays that sum
to `1`.

## Approach

If the current prefix sum is `p`, an earlier prefix with sum `p - target`
starts a subarray that ends here and sums to the target. Store the
frequency of each earlier prefix, starting with the empty prefix at
sum zero. For each new prefix, add the matching frequency before
recording the new prefix. This ordering excludes empty subarrays.
Repeated prefix sums represent distinct starting positions and must
all be counted. Use `long` for running sums and the answer.

## Complexity

- Time: `O(n)` expected with a hash map.
- Auxiliary space: `O(n)`.
