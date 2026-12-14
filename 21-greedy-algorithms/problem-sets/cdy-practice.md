[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Practice route: a mountain and a wiggle

## The two problems

| Problem | Asks |
| --- | --- |
| 941 Valid Mountain Array | whether the array rises to a peak and falls again |
| 376 Wiggle Subsequence | the longest run of alternating differences |

Both are free, one Easy and one Medium. Neither is a candy problem, and that is deliberate: the row's own problem belongs to an earlier chapter, so the practice here is the same two-sided neighbour rule written on two other arrays.

## The order to try them

1. Read [why one pass cannot do it](../explanations/cdy-left-right.md) and write both passes from memory.
2. Read [why the larger bound is the fewest](../explanations/cdy-bounds.md) and say what the lower bound is on each side.
3. Solve 941, then say why a strictly rising array is not a mountain.
4. Solve 376, then say what happens to a run of equal values.
5. Come back to [the comparison](../comparisons/cdy-forms.md) and say which side each problem reads from.

## On the official examples

941 gives 2, 1, which is too short and falls only, so false; 3, 5, 5, which repeats its peak, so false; and 0, 3, 2, 1, which rises then falls, so true.

376 gives 1, 7, 4, 9, 2, 5, where the whole array alternates and the answer is 6; a longer array of ten values, where the answer is 7; and 1 through 9, where every difference has the same sign and the answer is 2, because any pair of different values is a wiggle.

## What to watch for

The first mistake on the mountain is accepting an array that only rises or only falls. The peak has to be strictly inside, which means the climb must stop before the last index and the descent must start after the first.

The second is accepting a repeated value at the peak or on a slope. The comparisons are strict, so 3, 5, 5 is not a mountain and 1, 2, 2, 1 is not one either.

The third belongs to the wiggle: equal neighbours are not a change of direction and must be skipped rather than counted, which is why 1, 7, 4, 5, 5 fails the definition while 1, 7, 4, 5 is a wiggle of four.

![Diagram: The order to try the practice in](../diagrams/cdy-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Write both passes from memory] --> B[Say why one pass is not enough]
  B[Say why one pass is not enough] --> C[Solve 941]
  C[Solve 941] --> D[Solve 376]
  D[Solve 376] --> E[Say which side each problem reads from]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/10-candy-distribution.md)
- [Valid Mountain Array](../solutions/valid-mountain-array-941.md)
- [Wiggle Subsequence](../solutions/wiggle-subsequence-376.md)
- [The ledger of this row](../worked-examples/cdy-ledger.md)
