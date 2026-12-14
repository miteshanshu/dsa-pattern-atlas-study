[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 693. Binary Number with Alternating Bits

## What the problem asks

A positive number is given, and the question is whether every pair of adjacent bits in its binary form differs.

The official contract is at https://leetcode.com/problems/binary-number-with-alternating-bits/ and its examples answer `true`, `false` and `false`.

## Three hints, in order

- Read the low bit, then shift right and read the next one.
- Compare each bit with the one before it, and answer false the moment they are equal.
- Answer true when the value is empty, and refuse a number below one.

## The solution

```java
    public static boolean hasAlternatingBits(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("the number is at least one");
        }
        int held = n;
        int previous = held & 1;
        held >>= 1;
        while (held != 0) {
            int bit = held & 1;
            if (bit == previous) {
                return false;
            }
            previous = bit;
            held >>= 1;
        }
        return true;
    }
```

The walk keeps the previous bit and shifts the value down one place per step, so each bit is read once and the answer arrives at the first repeat. A number whose bits alternate empties itself with every pair differing, which is why an empty value is the true answer.

## What it costs

- One pass over the number's own bits, stopping at the first repeat.
- Two numbers of state, the value and the bit before it.
- No table, no mask and no second pass.

## What the tests check

- All three official examples, which answer true, false and false.
- One, two and ten, which alternate, and three, which does not.
- Zero and a negative number, refused.
- The agreement with a written-out bit string on five hundred random numbers.

![Diagram: read, shift, compare](../diagrams/sh-solution-693.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the low bit"]
 A --> B["Shift and compare"]
 B --> C["Any repeat answers no"]
```

</details>
