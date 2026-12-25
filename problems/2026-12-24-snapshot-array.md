# Snapshot Array

- Date: 2026-12-24
- Difficulty: Medium
- Topic: Design, Binary Search
- Pattern: Versioned point updates with per-index histories

## Problem

Create a fixed-length array initially filled with zeroes. A write changes
the current value at one index. Saving a snapshot returns a sequential ID
starting at zero. Given an index and a saved ID, return the value at that
index when the snapshot was taken. Later writes must not change past reads.

## Approach

Keep a list of changes for each index. Tag writes with the next snapshot
ID. If the last change already has that ID, replace it: only the final
write before a snapshot is visible. Saving a snapshot just advances the ID.

Unlike the Time Based Key-Value Store, the IDs here always increase, so
each history stays sorted without a tree. Binary search finds the first
change after the requested ID. The preceding change supplies the value,
or zero if there is no preceding change. This also handles snapshots
taken without any intervening writes.

## Complexity

For length n and c retained changes, construction takes O(n) time and
storage is O(n + c). A write takes amortized O(1) time and a snapshot
takes O(1). A read takes O(log(k + 2)) time for k changes at that index.
