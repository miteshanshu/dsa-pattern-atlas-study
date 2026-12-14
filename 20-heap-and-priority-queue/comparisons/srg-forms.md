[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Heap and window or a merge

## Two readings of the same range

| Reading | Keeps | Work |
| --- | --- | --- |
| a heap of heads | one head per list, and the largest seen | values times log of lists |
| a merge and a window | every number with its list | values times log of values |

Both find the narrowest range, and both were checked against a brute force that tries every low value and takes the smallest covering high. What differs is what they need and what they charge.

## When each one wins

The heap is the one to reach for when the lists are streams, when only the heads are worth holding, or when the answer has to be produced while the values arrive.

The merge is the one to reach for when every number is in hand and the sort is cheap relative to the heap operations, because the window is one pass and each number is counted once. It is also the easier reading to convince someone of, since the window is visibly the smallest slice that covers every list.

## What they cost on the lesson runs

On the three lesson lists the heap made 9 pops and 11 pushes and measured 9 ranges, and the merge reading measured 9 windows for the same width of 4. On five lists of two hundred the heap made 931 pops and the merge measured 200 windows, both giving a width of 2.

![Diagram: two readings, one range](../diagrams/srg-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The heap holds the heads] --> B[The merge holds every number]
  B[The merge holds every number] --> C[Both measure covering ranges]
  C[Both measure covering ranges] --> D[Both keep the narrowest]
```

</details>

## Where to read next

- [Why the running maximum is needed](../explanations/srg-window.md)
- [The reading without a heap](../explanations/srg-sweep.md)
- [The row that teaches the reading](../notes/19-smallest-range-covering-k-lists.md)
