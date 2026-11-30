# Map Sum Pairs

- Date: 2026-11-30
- Difficulty: Medium
- Topic: Trie
- Pattern: Prefix aggregates with delta updates

## Problem

Store integer values under lowercase English keys. Inserting an existing key
replaces its value. Given a prefix, return the sum of values for all keys
starting with that prefix, including a key equal to the prefix. The empty
key is allowed, and the empty prefix sums all keys.

## Approach

Each trie node stores the exact value for its key (zero by default) and the
total for its subtree. First walk the insertion path, creating missing nodes
and reading the old value at the final node. Then walk the path again,
adding the difference between the new and old values to every node on the
path, including the root. These are precisely the prefixes whose totals
change. A query walks to its prefix and returns its cached total, or zero
if the path is missing. The difference and totals use `long` to avoid
32-bit overflow.

## Complexity

- Time: `O(L)` per insertion or query, for input length `L`.
- Extra space: `O(1)` per operation apart from new trie nodes, with up to
  `O(L)` new nodes per insertion for the fixed alphabet.
