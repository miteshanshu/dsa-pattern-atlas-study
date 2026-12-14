[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The tournament of pairs

## Halve the arrays every round

An array can be merged with another array by walking both, one comparison per value taken. If the arrays are paired off, each pair merges into one array, so eight arrays become four, then two, then one, and the number of rounds is the logarithm of the number of arrays.

A value that survives every round is compared once per round, so the whole merge costs the values times the logarithm of the arrays, the same bound as the heap reading with a smaller constant because there is no repair to maintain.

## The rounds of the tournament

| Arrays | Rounds | Arrays after each round |
| --- | --- | --- |
| 2 | 1 | 1 |
| 4 | 2 | 2, then 1 |
| 8 | 3 | 4, then 2, then 1 |

An odd count is handled by carrying the last array into the next round unchanged, which costs nothing because it has no partner.

## What the lesson run shows

A thousand values in eight arrays of 125 cost the tournament 2985 comparisons and the heap 3948, and both produced the same sorted thousand. The tournament is ahead here because every array is in memory and copying is allowed; the heap is the reading that survives when the arrays arrive one at a time and cannot be copied.

The other difference is memory. The tournament needs a new array for every round, up to the size of the whole input, while the heap needs one entry per array and writes straight into the answer.

![Diagram: half as many arrays per round](../diagrams/ma-tournament.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Merge the arrays in pairs] --> B[Half as many arrays after one round]
  B --> C[Half again on the next round]
  C --> D[One array after the logarithm of rounds]
  D --> E[A value is compared once per round]
```

</details>

## Where to read next

- [One cursor per array](ma-heap.md)
- [Heap, tournament or a sort](../comparisons/ma-forms.md)
- [The ledger of this row](../worked-examples/ma-ledger.md)
