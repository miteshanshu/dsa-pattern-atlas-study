[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 231. Power of Two

## What the problem asks

A value is given, and the question is whether it is a power of two.

The official contract is at https://leetcode.com/problems/power-of-two/ and its examples answer `true`, `true` and `false`.

## Three hints, in order

- A power of two has exactly one one in its bits.
- One less than a power turns that one into a zero and everything below it into ones.
- And the value with one less than itself, and guard the answer with a positive check.

## The solution

```java
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
```

The guard comes first because zero passes the and test: zero and-ed with minus one is zero. A negative value has its sign bit set, so it never reaches the and.

## What it costs

- One subtraction and one and, whatever the value.
- One number of memory.
- Constant time, which the shift loop would not be.

## What the tests check

- All three official examples.
- Zero, a negative value, the smallest value and the highest power that fits.
- The agreement with the written-out oracle on five hundred random values.

![Diagram: the guard, then the and](../diagrams/pw-solution-231.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Value n] --> B{Positive}
  B -->|no| C[False]
  B -->|yes| D[n and n minus one]
  D --> E{Zero}
  E -->|yes| F[True]
  E -->|no| C
```

</details>
