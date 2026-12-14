[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# When the reachable set is not a stretch

## The question

The row's reading rests on the reachable indexes forming a stretch from the first. Add a smallest jump length and the argument falls apart, and the practice's second problem is the case that shows it.

## What a smallest jump length does

If every jump is at least two, the index next to the one you stand on cannot be landed on at all. It may still be reachable from somewhere else, and the index beyond it may be reachable directly, so the reachable set is no longer all the indexes up to a point. A single number cannot describe it: the set has holes, and the holes matter because a hole cannot be used as a place to jump from.

## What replaces the single number

One flag per index, saying whether that index can be reached, and one count that makes the flags cheap to read. For the index being decided, the places it could come from are the indexes between a minimum and a maximum distance behind it, which is a window that slides forward by one as the walk advances.

So the walk keeps a count of reachable indexes inside that window. When it moves to the next index, one index enters the window at the near end and one leaves at the far end, and the count changes by whether each of them was reachable. The index itself is reachable when the count is positive and the position is one that may be landed on.

## Why the count is enough

The count answers exactly the question the flag needs: is there at least one reachable index inside the window. It does not matter which one, because every index in the window can reach the one being decided, and the reading only needs one. That is the same idea as the row's single number, narrowed from the whole prefix to a window.

## What the two problems have in common

Both are reachability questions answered by carrying a summary of the reachable set instead of the set itself. The row's problem carries the end of a stretch, because the set is a stretch. The window problem carries a count, because the set is not. Choosing the summary is the whole design, and the choice follows from the shape of the set rather than from the problem's story.

![Diagram: A smallest jump length breaks the stretch](../diagrams/jmp-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A smallest jump length skips indexes] --> B[So the reachable set is not a stretch]
  B[So the reachable set is not a stretch] --> C[Count reachable positions in the window]
  C[Count reachable positions in the window] --> D[A landing needs a zero]
  D[A landing needs a zero] --> E[The count decides]
```

</details>

## Where to read next

- [Why one number is enough](jmp-reach.md)
- [Jump Game VII](../solutions/jump-game-vii-1871.md)
- [The row that teaches the reading](../notes/07-jump-game-i.md)
- [Maximum Reach Tracking](../../patterns/maximum-reach-tracking.md)
