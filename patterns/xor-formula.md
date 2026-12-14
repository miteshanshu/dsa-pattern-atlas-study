[Patterns](../README.md) | [Repository root](../README.md)

# XOR Formula

## Central idea and why it works

An xor against a value's own shifted copy compares every bit with its neighbour and keeps the answer only where they differ. That turns a whole row of bits into a row of differences in one operation, and differences are what several bit questions actually ask for: the Gray code of a position is its difference pattern, so writing the codes in order becomes one xor per position instead of a table or a recursion. Read the other way, folding a difference pattern down through every power of two adds the differences back up and returns the original value, so the same formula converts in both directions.

The rules:

- Xor against a shifted copy, and check which way the copy moves: down gives boundaries, up gives the reverse order.
- Shift by exactly one place for a one-bit-at-a-time walk, and by more only when a wider comparison is wanted.
- To undo it, fold through every power of two, not once.
- Expect the round trip to be exact, and test it in both directions.

## Complexity and when to choose it

One xor and one shift per value, and five folds to decode a 32-bit value, with no table. Choose it when a question is about how neighbouring bits differ rather than about the bits themselves, and when a sequence has to change one bit at a time. Prefer a plain shift or mask when the question is about a single position, because the formula answers a different question.

## Template implementation

The row's engine: the code of a position.

```java
    /** The code of a position: the position xored with itself shifted one place down. */
    public static int encode(int position) {
        require(position);
        return position ^ (position >>> 1);
    }
```

## Where it goes wrong

- Shifting up instead of down, which reverses the order of the sequence.
- Shifting by more than one place, which makes neighbours differ by more than one bit.
- Decoding with a single fold, which leaves the higher bits uncorrected.
- Assuming the formula counts something, when it converts between two ways of writing the same bits.

![Diagram: one xor, and the fold that undoes it](diagrams/xor-formula.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One xor with a shifted copy] --> B[The copy is the same bits moved]
  B --> C[So each bit meets its neighbour]
  C --> D[Folding the powers undoes it]
  D --> E[Positions and codes convert both ways]
```

</details>
