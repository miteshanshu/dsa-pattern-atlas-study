[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 2220. Minimum Bit Flips to Convert Number

## What the problem asks

Two numbers are given, and the question is the fewest single-bit flips that turn the first into the second.

The official contract is at https://leetcode.com/problems/minimum-bit-flips-to-convert-number/ and its examples answer `3` and `3`.

## Three hints, in order

- XOR the two numbers, which leaves a one in every position that differs.
- Shift the result right one place at a time and add its low bit to a count.
- Stop when the value is empty, and refuse a negative number on either side.

## The solution

```java
    public static int minBitFlips(int start, int goal) {
        if (start < 0 || goal < 0) {
            throw new IllegalArgumentException("both numbers are zero or more");
        }
        int differing = start ^ goal;
        int flips = 0;
        while (differing != 0) {
            flips += differing & 1;
            differing >>= 1;
        }
        return flips;
    }
```

The XOR turns the question into a count of ones, and the loop reads those ones with a shift and a mask rather than by clearing them. Either way the count is the answer, and the shift form is the one this row teaches.

## What it costs

- One XOR and one pass over the wider number's bits.
- No table and no extra memory.
- At most thirty steps, because the row never reads past the width it allows.

## What the tests check

- Both official examples, which answer 3 and 3.
- Equal numbers, which answer 0, a zero against a one, which answers 1, and a zero against five ones, which answers 5.
- A negative number on either side, refused.
- The agreement with a shift and compare count on five hundred random pairs.

![Diagram: xor, shift, count](../diagrams/sh-solution-2220.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Xor the two numbers"]
 A --> B["Shift and count"]
 B --> C["That count is the flips"]
```

</details>
