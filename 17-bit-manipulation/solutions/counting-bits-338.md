[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 338. Counting Bits

## What the problem asks

A length is given, and the question is the number of ones in every value from zero up to that length.

The official contract is at https://leetcode.com/problems/counting-bits/ and its examples answer `[0,1,1]` and `[0,1,1,2,1,2]`.

## Three hints, in order

- Zero has no ones, which is the base of the table.
- A value without its lowest one is smaller than the value, so its count is already in the table.
- The count of a value is one more than the count of the value without its lowest one.

## The solution

```java
    public static int[] countBits(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("negative length " + n);
        }
        int[] ones = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            ones[i] = ones[i & (i - 1)] + 1;
        }
        return ones;
    }
```

The table is filled from the bottom because the value without its lowest one is always smaller, so its count is already known. That is the clearing step used as an index instead of a loop.

## What it costs

- One step per value, so linear in the length.
- One array of the length, which is the answer itself.
- No counting loop per value, which the obvious solution would need.

## What the tests check

- Both official examples, and the length zero and one.
- The agreement with the built-in count on every value up to two thousand for five hundred random lengths.
- A negative length, refused.

![Diagram: each value reads the value without its lowest one](../diagrams/pw-solution-338.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Zero is zero ones] --> B[For each value up to n]
  B --> C[Take the value without its lowest one]
  C --> D[Add one to that value's count]
  D --> B
```

</details>
