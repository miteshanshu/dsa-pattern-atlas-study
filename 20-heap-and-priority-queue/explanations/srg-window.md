[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why the running maximum is needed

## The heap gives the bottom of the range, not the top

The heap front is the smallest head, which is the bottom of the current range. The top is the largest number that has to be inside the range, and that is the largest head any list has reached, not the largest head in the heap. So the reading carries one more variable than the heap: the largest head it has ever pushed.

The range from the front to that maximum covers every list, because every list has a head between them: the front list holds the front, the maximum list holds the maximum, and every other list head sits between the two. Measuring that range is one subtraction.

## What happens in a round

| Moment | What happens | Cost |
| --- | --- | --- |
| the front comes off | the bottom of the range | one heap read |
| the range is measured | the top is the running maximum | one subtraction |
| the list advances | its next value is pushed | one heap write |
| the maximum updates | the new value may be larger | one comparison |

Advancing the front list is the only move that can improve the range, because the front is the value holding the bottom down. Advancing any other list would only raise the top.

## The lesson run by hand

For the lists 4, 10, 15, 24, 26 and 0, 9, 12, 20 and 5, 18, 22, 30 the first heads are 4, 0 and 5, so the maximum is 5 and the range is 0 to 5. Advancing the second list gives 9, the range 4 to 9, then 10, then 12, then 15, and the range widens. The best is reached at 20 to 24, which is width 4, and the reading stops when a list runs out, because a range that misses a list is no answer at all.

![Diagram: front, maximum, measure, advance](../diagrams/srg-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The front is the bottom] --> B[The running maximum is the top]
  B[The running maximum is the top] --> C[Measure the range they make]
  C[Measure the range they make] --> D[Advance the list of the front]
```

</details>

## Where to read next

- [The reading without a heap](srg-sweep.md)
- [Heap and window or a merge](../comparisons/srg-forms.md)
- [The row that teaches the reading](../notes/19-smallest-range-covering-k-lists.md)
