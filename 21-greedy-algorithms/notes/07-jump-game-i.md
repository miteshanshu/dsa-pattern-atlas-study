[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 7. Jump Game I

## The problem in one line

From an index you may land anywhere up to that index plus its jump, so the reachable indexes are always a stretch that starts at the first, and one number, the furthest index reachable, is enough to answer whether the end can be reached.

## The readings

| Reading | What it holds | Work |
| --- | --- | --- |
| the frontier walk | one number | the indexes, once |
| a search | one flag per index | the indexes, times the jumps |
| a window count | one flag and a count | the indexes, once |

The first is the row's reading. The walk goes from the first index to the last, raising the furthest reach whenever an index promises more, and stopping as soon as the walk reaches an index past the reach, because nothing beyond that point can be reached at all.

The third is the reading the practice needs, and it exists because a smallest jump length breaks the stretch: with jumps between a minimum and a maximum, an index can be unreachable while the index beyond it is not.

## On the lesson runs

| Case | Reaches the end |
| --- | --- |
| 2, 3, 1, 1, 4 | yes |
| 3, 2, 1, 0, 4 | no |
| one index | yes |
| 0, 1 | no |
| 1, 1, 1, 1, 1 | yes |

| Case | Furthest reach | Steps |
| --- | --- | --- |
| 2, 3, 1, 1, 4 | 4 | 2 |
| 3, 2, 1, 0, 4 | 3 | 4 |
| one index | 0 | 0 |
| 1, 1, 1, 1, 1 | 4 | 4 |
| a thousand indexes | 1000 | 998 |

The lesson is the pair the statement itself uses. In 2, 3, 1, 1, 4 the first index promises three places, the second promises four, and the walk is done in two steps because the reach already covers the last index. In 3, 2, 1, 0, 4 the first index promises three, the walk reaches index 3, and its jump is zero, so the reach stays at 3 while the walk wants to move to 4 and finds it outside.

The zero is the whole difficulty. Nothing about the array says the walk is finished; the walk discovers it by arriving at an index the reach does not cover, and that is the only way the answer can be no.

## The code

```java
    /** Walks the array once, keeping the furthest index reachable and stopping when the walk passes it. */
    public static Run canReach(int[] jumps) {
        if (jumps.length <= 1) {
            return new Run(true, 0, 0);
        }
        int last = jumps.length - 1;
        int reach = 0;
        int steps = 0;
        for (int at = 0; at < jumps.length; at++) {
            if (at > reach) {
                return new Run(false, reach, steps);
            }
            steps++;
            int landing = at + jumps[at];
            if (landing > reach) {
                reach = landing;
            }
            if (reach >= last) {
                return new Run(true, reach, steps);
            }
        }
        return new Run(reach >= last, reach, steps);
    }
```

## What it costs

One pass and one number, so the indexes once and no extra space beyond the walk's own counters. The search in the practice file costs the indexes times the jumps in the worst case, and it is there to check the walk rather than to replace it.

![Diagram: Walk from the first index and keep the furthest reach](../diagrams/07-jump-game-i.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk from the first index] --> B[Keep the furthest reachable index]
  B[Keep the furthest reachable index] --> C[Stop when the walk passes it]
  C[Stop when the walk passes it] --> D[A zero can end the walk]
  D[A zero can end the walk] --> E[The last index is reachable or not]
```

</details>

## Where to read next

- [Why one number is enough](../explanations/jmp-reach.md)
- [When the reachable set is not a stretch](../explanations/jmp-window.md)
- [Three readings of the same question](../comparisons/jmp-forms.md)
- [The ledger of this row](../worked-examples/jmp-ledger.md)
- [Practice route: a jump game and a window](../problem-sets/jmp-practice.md)
- [Maximum Reach Tracking](../../patterns/maximum-reach-tracking.md)
