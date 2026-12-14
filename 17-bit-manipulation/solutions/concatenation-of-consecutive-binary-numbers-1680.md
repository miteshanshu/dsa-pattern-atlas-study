[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 1680. Concatenation of Consecutive Binary Numbers

## What the problem asks

A value n is given, and the question is the number whose binary form is one, two, up to n written one after another, modulo one billion and seven.

The official contract is at https://leetcode.com/problems/concatenation-of-consecutive-binary-numbers/ and its examples answer `1`, `27` and `505379714`.

## Three hints, in order

- Appending a binary value shifts the answer left by that value's width.
- The width grows by one exactly when the value is a power of two.
- Take the remainder after every step, so the number never has to fit.

## The solution

```java
    public static int concatenatedBinary(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("value below one: " + n);
        }
        long value = 0;
        int width = 0;
        for (int number = 1; number <= n; number++) {
            if ((number & (number - 1)) == 0) {
                width++;
            }
            value = ((value << width) | number) % MOD;
        }
        return (int) value;
    }
```

The width is tracked with the power-of-two test the eighth row taught, so the shift is right at every step. The remainder is taken after each value, which is what keeps a long concatenation inside a `long`.

## What it costs

- One pass over the values from one to n.
- Two numbers of memory.
- Linear time, with the width test costing one and.

## What the tests check

- All three official examples, and the value two.
- The agreement with building the whole binary string and reading it back on five hundred random values.
- A value below one, refused.

![Diagram: widen, shift, or, take the remainder](../diagrams/cp-solution-1680.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Each number from one to n] --> B[Widen when the number is a power of two]
  B --> C[Shift the answer left by the width]
  C --> D[Or the number in]
  D --> E[Take the remainder]
```

</details>
