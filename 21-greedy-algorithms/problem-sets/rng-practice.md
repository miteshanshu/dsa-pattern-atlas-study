[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Practice route: jumps and clips

## The two problems

| Problem | Asks |
| --- | --- |
| 45 Jump Game II | the fewest jumps to the last index |
| 1024 Video Stitching | the fewest clips that cover the whole event |

Both are free and both are Medium. The first is the row's reading with nothing added. The second is the same expansion written over intervals, and it is the reason the reading generalises: a clip that starts before the covered end extends it, exactly as an index inside the level extends the reach.

## The order to try them

1. Read [why every level is a range](../explanations/rng-levels.md) and write the level walk from memory.
2. Read [why the furthest reach cannot count the jumps](../explanations/rng-count.md) and say what the second number is for.
3. Solve 45, then say what the two numbers are at the moment the last index is covered.
4. Solve 1024, then say what plays the part of the level end when the objects are intervals.
5. Come back to [the comparison](../comparisons/rng-forms.md) and say which of the three readings each problem needs.

## On the official examples

45 gives 2, 3, 1, 1, 4, where two jumps reach the end, and 2, 3, 0, 1, 4, where the zero in the middle does not change the answer because the first index already reaches past it.

1024 gives six clips and ten seconds, covered by three of them; a pair of clips that covers one to two seconds and nothing after, which cannot cover five and answers minus one; and two clips that meet end to start, which take two.

## What to watch for

The first mistake is counting the times the reach grows. That is not the number of jumps, and 1, 2, 3, 4, 5 shows the two counts apart.

The second is reading the last index as part of the last level without closing it. The walk has to close the level and count it before it can stop, which is why the count rises at the level's end rather than when the reach first covers the target.

The third belongs to the clips. A clip that starts before the covered end and ends before it does nothing, and a gap that no clip spans is the case that answers minus one; a reading that extends the end with any clip that starts before it will walk over the gap and report a smaller number than exists.

![Diagram: The order to try the practice in](../diagrams/rng-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Write the level walk] --> B[Say why a level is a range]
  B[Say why a level is a range] --> C[Solve 45]
  C[Solve 45] --> D[Solve 1024]
  D[Solve 1024] --> E[Say what the clips change]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/08-jump-game-ii.md)
- [Jump Game II](../solutions/jump-game-ii-45.md)
- [Video Stitching](../solutions/video-stitching-1024.md)
- [The ledger of this row](../worked-examples/rng-ledger.md)
