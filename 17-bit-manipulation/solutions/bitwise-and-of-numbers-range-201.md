[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 201. Bitwise AND of Numbers Range

## What the problem asks

Two ends of a range are given, and the question is the AND of every value between them, inclusive.

The official contract is at https://leetcode.com/problems/bitwise-and-of-numbers-range/ and its examples answer `4`, `0` and `0`.

## Three hints, in order

- The AND keeps a bit only when every value in the range has it.
- A bit that changes anywhere in the range is cleared.
- Shift both ends right until they are equal, then shift the shared part back.

## The solution

```java
    public static int rangeBitwiseAnd(int left, int right) {
        if (left < 0 || right < 0 || left > right) {
            throw new IllegalArgumentException("bad range " + left + " " + right);
        }
        int a = left;
        int b = right;
        int shifts = 0;
        while (a != b) {
            a >>>= 1;
            b >>>= 1;
            shifts++;
        }
        return a << shifts;
    }
```

The loop stops as soon as the two ends agree, which is exactly when only the shared high bits are left. The count of shifts is the number of low bits to restore, and shifting the shared part back by that count gives the answer.

## What it costs

- One shift per differing bit, so at most thirty-one steps.
- Two numbers of memory.
- Nothing that depends on the length of the range.

## What the tests check

- All three official examples, including the range that spans every 32-bit value.
- One value, a power with its successor, and a range across a zero bit.
- The agreement with AND-ing the whole range on five hundred random ranges.

![Diagram: shift both, shift back](../diagrams/cp-solution-201.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Left and right] --> B[Shift both until equal]
  B --> C[Count the shifts]
  C --> D[Shift the common part back]
  D --> E[Return it]
```

</details>
