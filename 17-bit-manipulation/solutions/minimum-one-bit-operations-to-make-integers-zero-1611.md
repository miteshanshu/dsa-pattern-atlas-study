[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 1611. Minimum One Bit Operations to Make Integers Zero

## What the problem asks

A value has to be turned into zero. The lowest bit can always be flipped, and a higher bit can be flipped only when the bit below it is set and every bit under that is clear. The question is the fewest moves.

The official contract is at https://leetcode.com/problems/minimum-one-bit-operations-to-make-integers-zero/ and its examples answer `2` for three and `4` for six.

## Three hints, in order

- The allowed moves are exactly the moves that walk the code sequence, so the count is a position in that walk.
- A value is therefore a code, and the answer is the position that code names.
- The position is the code folded down through every power of two.

## The solution

```java
    public static int minimumOneBitOperations(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("negative value " + n);
        }
        int operations = n;
        for (int shift = 1; shift < 32; shift <<= 1) {
            operations ^= operations >>> shift;
        }
        return operations;
    }
```

The fold is the row's decode direction. Five folds reach every bit of a 32-bit value, so the answer costs five xors and no search, and the loop is the same shape as the decode the chapter teaches.

## What it costs

- Five xors for any 32-bit value, whatever its size.
- One number of memory.
- No table and no search, against a breadth-first search that would need every value below the input.

## What the tests check

- Both official examples, and zero.
- The agreement with a breadth-first search over the allowed moves for every value from zero to sixty-three, which is the only honest check of the count.
- The agreement with the decode direction on every value to four thousand and ninety-six.
- A negative input, refused.

![Diagram: the value folded down](../diagrams/gc-solution-1611.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The value] --> B[Fold down one place]
  B --> C[Fold down each power of two]
  C --> D[The count of operations]
```

</details>
