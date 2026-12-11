# Multiply Strings

- Date: 2026-12-11
- Difficulty: Medium
- Topic: Math, Strings
- Pattern: Grade-school multiplication with positional carries

## Problem

Multiply two nonempty strings of decimal digits without parsing either
operand into a built-in numeric type. Return the product as a decimal
string with no leading zeroes, except for the result `0`. For example,
`"123"` times `"456"` gives `"56088"`.

## Approach

Allocate one output buffer with room for at most `m + n` digits. Process
the first operand from right to left. For its digit at index `i`,
multiply by the digits of the second operand from right to left. The
product for index `j` contributes to position `i + j + 1` in the
buffer. Add the existing digit and carry, write the remainder modulo
10, and carry the quotient into the next column. Store the final carry
in slot `i`, which no earlier partial product has reached.

After all partial products have been added, skip leading zeroes while
keeping at least one digit. Only single digits and carries are processed
as numbers, so operands can exceed the range of primitive types.

## Complexity

- Time: `O(m*n)` for operand lengths `m` and `n`.
- Auxiliary space: `O(m+n)` for the digit buffer.
