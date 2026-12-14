[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 89. Gray Code

## What the problem asks

A width is given, and the question is a sequence of every value from zero to two to the width minus one where each neighbour, including the last and the first, differs in exactly one bit.

The official contract is at https://leetcode.com/problems/gray-code/ and its examples answer `[0,1,3,2]` for two bits and `[0,1]` for one bit. Any valid sequence is accepted.

## Three hints, in order

- The code of a position is the position xored with itself shifted one place down.
- Writing that for every position in order gives the sequence.
- Because the problem accepts any valid sequence, check the property, not one fixed list.

## The solution

```java
    public static int[] grayCode(int bits) {
        if (bits < 1 || bits > 16) {
            throw new IllegalArgumentException("bit count out of range " + bits);
        }
        int[] codes = new int[1 << bits];
        for (int position = 0; position < codes.length; position++) {
            codes[position] = position ^ (position >>> 1);
        }
        return codes;
    }
```

Each position is turned into its code with one xor and one shift, so the whole sequence is one pass with no table and no recursion. The list ends at the code of the highest position, which differs from zero in its top bit, so the sequence closes into a cycle.

## What it costs

- One pass over the two-to-the-width positions.
- One array of that length for the answer.
- One xor and one shift per position, and nothing that depends on the width inside the loop.

## What the tests check

- Both official examples.
- The property, not one list: every width from one to twelve gives the right length, starts at zero, repeats nothing and has every neighbour one bit apart, the wrap included.
- A width of zero and a width of seventeen, both refused.

![Diagram: every position, one xor](../diagrams/gc-solution-89.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Every position] --> B[Position xor its half]
  B --> C[Collect them in order]
  C --> D[Every neighbour flips one bit]
```

</details>
