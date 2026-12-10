# Happy Number

- Date: 2026-12-10
- Difficulty: Easy
- Topic: Math, Cycle Detection
- Pattern: Floyd's slow and fast pointers

## Problem

Starting with a positive integer, repeatedly replace it with the sum of
the squares of its decimal digits. Return whether the sequence reaches
one. For example, 19 becomes 82, then 68, then 100, then 1. Nonpositive
inputs return false.

## Approach

A positive Java int has at most ten decimal digits, so one transformation
produces a positive value at most 810. From then on, the deterministic
sequence stays in this finite range and eventually repeats.

Move one pointer one transformation at a time and the other two at a time.
Once both are in the cycle, the faster pointer gains one position per
iteration and must catch the slower one. The meeting point is one exactly
when the cycle is the fixed point at one. This avoids storing visited values.

## Complexity

The first transformation takes O(d) time for d input digits. Subsequent
work is bounded independently of the input by the fixed range of 810
states for Java ints. The algorithm uses O(1) auxiliary space.
