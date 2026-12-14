[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Decoding a code

## The walk

Take the code seven, `111`. Fold it down one place: seven xor three is four, `100`. Fold that down two places: four xor one is five, `101`. The folds continue for four, eight and sixteen, which change nothing here, and the answer is five. Five is indeed the position whose code is seven.

## Why the fold adds the differences back

Each bit of a code records whether that bit differs from the bit above it. Folding the code down by one place makes every bit the difference of two differences, which is the difference two places up, and each further fold doubles the reach until every bit has been added back from the top. What is left is the position itself, and the number of folds is the number of powers of two below the width.

## What the counters say

Decoding seven gives five, and the round trip holds: decoding an encoded position returns the position for five hundred random values, and encoding a decoded code returns the code for five hundred more. On the second problem the same fold answers the count of operations, and it agrees with a search over the allowed moves for every value from zero to sixty-three.

## Where it goes wrong

- Folding once and stopping, which leaves the higher bits uncorrected.
- Folding upward instead of down, which reads the differences in the wrong direction.
- Treating the fold as an average of the bits, when it is a running sum of differences.

![Diagram: seven folds down to five](../diagrams/gc-decode.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Seven is one one one] --> B[Fold down one: four]
  B --> C[Fold down two: five]
  C --> D[Five is the position]
```

</details>
