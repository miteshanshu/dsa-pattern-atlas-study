[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 2683. Neighboring Bitwise XOR

## What the problem asks

A derived array of bits is given, where each value is the XOR of two neighbours in a binary original that wraps around, and the question is whether any original could produce it.

The official contract is at https://leetcode.com/problems/neighboring-bitwise-xor/ and its examples answer `true`, `true` and `false`.

## Three hints, in order

- Walking the ring and XOR-ing every derived value, each original bit appears twice.
- Two appearances cancel, so the XOR of the derived array must be zero.
- A zero XOR is also enough, because an original can then be built by walking the ring.

## The solution

```java
    public static boolean doesValidArrayExist(int[] derived) {
        if (derived == null) {
            throw new IllegalArgumentException("missing values");
        }
        if (derived.length == 0) {
            throw new IllegalArgumentException("empty values");
        }
        int parity = 0;
        for (int value : derived) {
            if (value != 0 && value != 1) {
                throw new IllegalArgumentException("not a bit: " + value);
            }
            parity ^= value;
        }
        return parity == 0;
    }
```

The parity is the whole answer: an even number of ones closes the ring, an odd number leaves one bit disagreeing with itself. The check refuses a missing array, an empty array and a value that is not a bit, so the parity is never computed on something that is not binary.

## What it costs

- One pass over the array.
- One number of memory.
- Linear time, which building an original would also need.

## What the tests check

- All three official examples, and the single-value arrays zero and one.
- An original built for five hundred random lengths, whose derived array must be accepted.
- The refusals of a missing array, an empty array and a value that is not a bit.

![Diagram: even ones, an original exists](../diagrams/pr-solution-2683.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Derived array] --> B[XOR every value]
  B --> C[Even ones: an original exists]
  C --> D[Odd ones: none exists]
```

</details>
