# Word Search II

- Date: 2026-11-30
- Difficulty: Hard
- Topic: Trie, Backtracking
- Pattern: Prune grid paths using dictionary prefixes

## Problem

Given a rectangular lowercase letter board and a list of non-empty lowercase
words, return each distinct word that can be traced using horizontal or
vertical steps. A cell cannot appear twice in one path. Return words in
discovery order.

## Approach

Build a trie for the dictionary, then start a depth-first search at each
cell. Stop exploring a path as soon as its next letter has no trie edge.
If a terminal node holds a word, report it and clear its marker to avoid
duplicates. Leave its descendants searchable so longer words sharing that
prefix can still be found. Mark cells as visited only for the current path
and unmark them when backtracking; the board stays unchanged.

## Complexity

Let `B` be the number of cells, `S` the total dictionary length, and `D`
the smaller of the longest word length and `B`. Time is bounded by
`O(S + B * 3^D)`: after the first step, at most three neighbors can extend
a path because the preceding cell is already visited. Trie pruning can
reduce that search substantially. Auxiliary space is `O(S + B + D)`
for the trie, visited grid, and recursion stack, excluding the output.
