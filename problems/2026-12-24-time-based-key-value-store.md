# Time Based Key-Value Store

- Date: 2026-12-24
- Difficulty: Medium
- Topic: Design, Hash Map, Balanced Tree
- Pattern: Predecessor lookup

## Problem

Store string values by key and integer timestamp. A write replaces any
previous value for the same key and timestamp. A read returns the value
at the greatest timestamp no later than the requested time, or an empty
string if none exists. Writes may arrive out of order.

For example, if a key is set to "blue" at 10 and then to "red" at 3,
a query at 9 returns "red" and a query at 10 returns "blue".

## Approach

Use a hash map to isolate each key's history. Within a history, a TreeMap
orders versions by timestamp. Its floorEntry operation finds the latest
eligible timestamp, including an exact match. A missing history or a
missing floor entry means no eligible version exists. Unlike appending
to a sorted list, the tree supports out-of-order writes without shifting
later versions.

## Complexity

For a key with k versions, a read or write takes expected O(log(k + 2))
time, treating key hashing as constant time. Storage is O(n) for n
distinct key and timestamp pairs.
