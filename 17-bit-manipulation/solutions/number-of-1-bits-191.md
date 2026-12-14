[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 191. Number of 1 Bits

## What the problem asks

A positive value is given, and the question is how many of its bits are set.

The official contract is at https://leetcode.com/problems/number-of-1-bits/ and its examples answer `3`, `1` and `30`.

## Three hints, in order

- Read the lowest bit with an and against one.
- Shift the value right so the next bit becomes the lowest one.
- Stop when the value is zero, which is when no bits are left.

## The solution

```java
    public static int hammingWeight(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("negative value " + n);
        }
        int remaining = n;
        int bits = 0;
        while (remaining != 0) {
            bits += remaining & 1;
            remaining >>>= 1;
        }
        return bits;
    }
```

The shift is unsigned, so the sign bit moves in as a zero and the loop always ends. Each pass reads one position, so the cost is the width of the value, and the loop stops early when the value runs out of ones.

## What it costs

- One step per bit position, at most thirty-one for a positive value.
- Two numbers of memory.
- A table is not needed for a single value, which is why this problem is the row's base case.

## What the tests check

- All three official examples, plus zero, one and a word of ones.
- A negative value, refused.
- The agreement with an independent shift loop on five hundred random values.

![Diagram: read, shift, stop](../diagrams/cb-solution-191.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A value] --> B[Add its lowest bit]
  B --> C[Shift it right]
  C --> D[Stop at zero]
  D --> E[Return the count]
```

</details>
