[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 8. Jump Game II

## The problem in one line

The indexes reachable in one jump form a range, the indexes reachable in two form the union of the ranges those indexes offer, and that union is again a range, so the fewest jumps is the number of ranges, and one walk over the array counts them without a queue.

## The readings

| Reading | What it holds | Work |
| --- | --- | --- |
| the level walk | the end of the level and the furthest reach | the indexes, once |
| a level expansion | the range of the level being expanded | the indexes, once |
| a search | the fewest jumps to every index | the indexes, times the jumps |

The first is the row's reading. It keeps two numbers: where the level it is in ends, and the furthest index anything in that level can reach. When the walk arrives at the end of the level, the level is closed, the count rises, and the next level runs to the furthest reach.

## On the lesson runs

| Case | Jumps |
| --- | --- |
| 2, 3, 1, 1, 4 | 2 |
| 2, 3, 0, 1, 4 | 2 |
| one index | 0 |
| 1, 0, 0 | none, the end is out of reach |
| a thousand indexes | 477 |

| Case | Steps | Levels |
| --- | --- | --- |
| 2, 3, 1, 1, 4 | 3 | 3 |
| a thousand indexes | 999 | 478 |

The lesson's levels are the ranges 0 to 0, then 1 to 2, then 3 to 4. Level zero is the first index; from it the reading can reach 1 and 2, which is level one; from those it can reach up to 4, which is level two and covers the last index. Three levels means two jumps, because level zero costs nothing.

The steps are 3 rather than 5 because the walk stops the moment the reach covers the last index, which happens as soon as level two is closed.

## The count is not the reach

The previous row answers whether the end can be reached with one number, the furthest reach. That number is not the answer here: 2, 3, 1, 1, 4 has a furthest reach of 8 and the fewest jumps is 2. The reach says how far the reading can get, the levels say how many jumps it takes to get there, and the walk keeps both because it needs both.

## The code

```java
    /** Walks the array once, closing a level whenever the walk arrives at the end of the current one. */
    public static Run minJumps(int[] jumps) {
        if (jumps.length <= 1) {
            return new Run(true, 0, 0);
        }
        int last = jumps.length - 1;
        int levels = 0;
        int end = 0;
        int furthest = 0;
        int steps = 0;
        for (int at = 0; at < last; at++) {
            steps++;
            int landing = at + jumps[at];
            if (landing > furthest) {
                furthest = landing;
            }
            if (at == end) {
                levels++;
                end = furthest;
                if (end >= last) {
                    return new Run(true, levels, steps);
                }
                if (end == at) {
                    return new Run(false, -1, steps);
                }
            }
        }
        return new Run(end >= last, end >= last ? levels : -1, steps);
    }
```

## What it costs

One pass and two counters, so the indexes once and no extra space. The level expansion in the same file costs the same and keeps the ranges themselves, and the search costs the indexes times the jumps because every index tries every jump it can make.

![Diagram: Expand one range of indexes at a time and count the levels](../diagrams/08-jump-game-ii.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The indexes reachable in one jump are a range] --> B[So are the indexes reachable in two]
  B[So are the indexes reachable in two] --> C[Each level is one range]
  C[Each level is one range] --> D[Close a level at its end]
  D[Close a level at its end] --> E[The number of levels is the answer]
```

</details>

## Where to read next

- [Why every level is a range](../explanations/rng-levels.md)
- [Why the furthest reach cannot count the jumps](../explanations/rng-count.md)
- [Three readings of the same count](../comparisons/rng-forms.md)
- [The ledger of this row](../worked-examples/rng-ledger.md)
- [Practice route: jumps and clips](../problem-sets/rng-practice.md)
- [Greedy Range Expansion](../../patterns/greedy-range-expansion.md)
