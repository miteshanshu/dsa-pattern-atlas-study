[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: the sliding median, and the stacks with room

The first problem is this row's reading with an array around it, and the second is the same laziness over a different structure: stacks that may have room, marked as available without being searched for.

## 480. Sliding Window Median

Hard. A window of k values slides one place at a time, and the median of every window is wanted. Two heaps hold the halves of the window, and the value that leaves is marked as delayed rather than removed.

- Answer the seven values 1, 3, -1, -3, 5, 3, 6, 7 with a window of three, where the medians are 1, -1, -1, 3, 5 and 6.
- Then the pair 1, 2 with a window of two, where the answer is 1.5, and 4, 2, 9 with a window of one, where the answer is the values themselves.
- Then say what goes wrong if the marked values are counted in the sizes of the two halves.

## 1172. Dinner Plate Stacks

Hard. Plates go onto the leftmost stack that has room, come off the rightmost stack that holds one, and can also come off a named stack. A heap holds the stacks that have room and another holds the stacks that hold plates, and both are skipped lazily when they no longer qualify.

- Push 1, 2, 3, 4 and 5 on stacks of two, then empty stacks 0 and 2, then pop twice, where the answers are 2, 5, 4 and 3.
- Then push 1 and 2 on stacks of one, and take from stack 1, then pop, then take from stack 0, where the answers are 2, 1 and nothing.
- Then say why a stack that fills up can stay in the heap of stacks with room, and what skips it later.

## The order to try them

1. Read [why a value is marked instead of removed](../explanations/wm-delayed.md) and write the mark from memory.
2. Solve 480, then say which front answers an odd window.
3. Solve 1172, then say what each of the two heaps holds.
4. Come back to [the row](../notes/14-sliding-window-median.md) and say what the two problems share.

![Diagram: the practice route](../diagrams/wm-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[480 slides a window over values] --> B[Two heaps with delayed removals answer it]
  B --> C[1172 pushes plates onto the leftmost stack with room]
  C --> D[A heap of stacks with room, skipped lazily]
  D --> E[A heap of non-empty stacks, skipped lazily]
```

</details>

## Where to read next

- [Sliding Window Median](../solutions/sliding-window-median-480.md)
- [Dinner Plate Stacks](../solutions/dinner-plate-stacks-1172.md)
- [The guide this row reuses](../../patterns/two-heaps-lazy-deletion.md)
