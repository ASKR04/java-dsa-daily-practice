# Reverse Bits

- Date: 2026-12-07
- Difficulty: Easy
- Topic: Bit Manipulation
- Pattern: Extract and append one bit at a time

## Problem

Given a Java `int`, reverse its entire 32-bit pattern and return the result
as an `int`. For example, `0x00000007` becomes `0xE0000000`. Leading zeros
matter, and the result may be negative because its high bit can be set.

## Approach

Read the input from its least significant bit using `value & 1`. Shift the
result left by one and append that bit with OR. Then advance through the input
using the zero-filling right shift `>>>`. Process exactly 32 positions, even
if the remaining input becomes zero, so leading zeros become trailing zeros.

## Complexity

- Time: `O(w)` for a word of width `w`, fixed at 32 in Java.
- Auxiliary space: `O(1)`.
