[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# One formula, two directions

| Direction | Work | Gives | When to use it |
| --- | --- | --- | --- |
| Encode | One xor | The code of a position | Writing the sequence |
| Decode | Five folds | The position of a code | Reading a code back |

## What separates them

Encoding is a single xor against the value's own half, so it costs one operation and answers immediately. Decoding folds the code down through every power of two below the width, so it costs one fold per power, at most five for a 32-bit value. One direction turns a position into a code, the other turns a code back into its position.

## What they share

Both work on one value at a time with no table and no extra memory, and both are exact inverses: the tests check the round trip in both directions on five hundred random values each. The sequence the encode direction writes is the same sequence the reflection oracle builds at every width up to ten bits.

## Where it goes wrong

- Comparing them by their step count, when encoding is one step and decoding is a handful.
- Using the encode direction to answer a question about positions, which is the other direction.
- Assuming the decode needs a table, when the folds are all it needs.

![Diagram: encode, or decode](../diagrams/gc-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One formula, two directions] --> B[Encode: value xor its half]
  B --> C[Decode: fold down each power]
  C --> D[Each undoes the other]
```

</details>
