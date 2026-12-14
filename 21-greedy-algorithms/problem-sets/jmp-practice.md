[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Practice route: a jump game and a window

## The two problems

| Problem | Asks |
| --- | --- |
| 55 Jump Game | whether the last index is reachable |
| 1871 Jump Game VII | the same, with jumps between two limits |

Both are free on LeetCode and both are Medium. The first is the row's reading with nothing added. The second is the row's reading after the assumption underneath it is taken away, and that is why they are paired.

## The order to try them

1. Read [why one number is enough](../explanations/jmp-reach.md) and write the walk from memory.
2. Solve 55 and say, in one sentence, why the walk never needs to choose a jump.
3. Read [when the reachable set is not a stretch](../explanations/jmp-window.md) and say what the smallest jump length breaks.
4. Solve 1871 and say what it carries instead of a single number.
5. Come back to [the comparison](../comparisons/jmp-forms.md) and say which summary each problem needs and why.

## On the official examples

55 gives 2, 3, 1, 1, 4, which reaches the end, and 3, 2, 1, 0, 4, which does not: the first index promises three places, the walk reaches the zero at index 3, and nothing can carry it to index 4.

1871 gives the row 011010 with jumps of two to three, which reaches the end by jumping from 0 to 3 and from 3 to 5, and the row 01101110 with the same jumps, which does not. A third case, 0000 with jumps of exactly one, reaches the end and shows that the window has to be exactly right: with a smallest jump of one the window is one position wide, and every position in it has to be reachable for the next one to be.

## What to watch for

The first mistake is reading the array to the end instead of stopping. Once the reach covers the last index the answer is settled, and once the walk passes the reach it is settled the other way.

The second is treating the furthest reach as the answer. It is not: 2, 3, 1, 1, 4 has a furthest reach of 8 and the answer is yes, but a reach past the end does not by itself say the end was reached, and the walk and the reach are two different readings of the same array.

The third is carrying the single number into the window problem. With a smallest jump length the reachable set has holes, and a number that describes a stretch will report a reachable index that is not reachable.

![Diagram: The order to try the practice in](../diagrams/jmp-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Write the walk from memory] --> B[Say why one number is enough]
  B[Say why one number is enough] --> C[Solve 55]
  C[Solve 55] --> D[Solve 1871]
  D[Solve 1871] --> E[Say what breaks the single number]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/07-jump-game-i.md)
- [Jump Game](../solutions/jump-game-55.md)
- [Jump Game VII](../solutions/jump-game-vii-1871.md)
- [The ledger of this row](../worked-examples/jmp-ledger.md)
