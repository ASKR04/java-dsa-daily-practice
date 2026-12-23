# Insert Delete GetRandom O(1)

- Date: 2026-12-23
- Difficulty: Medium
- Topic: Design, Hash Map, Array
- Pattern: Swap with the last element before removal

## Problem

Design a set of integers supporting insertion, removal, and uniformly
random selection. Insert and remove return whether membership changed.
Random selection from an empty set throws an exception.

## Approach

Combine a dense array list of values with a hash map from each value
to its index. Insert new values at the end. To remove a value, move
the last element into its position, update that element's mapped
index, and delete the last slot. If the removed element is already
last, no move is needed. This avoids shifting all subsequent elements.

Every stored value occupies exactly one slot, so choosing a uniformly
random index selects each member with equal probability.

## Complexity

- Insert: expected amortized O(1) due to dynamic array and hash map growth.
- Remove: expected O(1).
- Random selection: O(1).
- Space: O(n) for the stored members.
