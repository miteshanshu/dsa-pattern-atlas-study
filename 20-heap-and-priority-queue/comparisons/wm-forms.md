[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Two heaps, a tree or a fresh sort

## The three ways to a sliding median

| Way | A slide | Extra space |
| --- | --- | --- |
| sort the window from nothing | the window times its logarithm | the window |
| two heaps with marks | the logarithm of the window | the window |
| a balanced tree with counts | the logarithm of the window | the window |

The fresh sort is the reading that ignores everything the previous window knew. The two heaps keep the halves and mark what leaves. A balanced tree with counts keeps the whole window in order, which answers any rank of the window and not only the middle.

## When each reading is the right one

A fresh sort is right when the window is tiny, or when the answer is wanted once. Two heaps with marks are right when only the median is wanted and the window moves steadily. A tree is right when the question moves as well, for example the kth value of the window, or when the window changes size.

| Question | Reading |
| --- | --- |
| the median of every window of k | two heaps with marks |
| the median of one window | a sort |
| the kth value of every window | a tree with counts |
| a window that grows and shrinks at both ends | a tree with counts |

## Marks are cheaper than a rebuild

The mark costs nothing at the moment of removal, and it is paid for when the value surfaces, which happens at most once per value. The fresh sort pays for the whole window on every slide, so the gap grows with the window: on a thousand values with a window of fifty the heaps made 1976 pushes and 976 moves, and a fresh sort would have sorted fifty values for each of 951 windows.

![Diagram: three ways to a sliding median](../diagrams/wm-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Rebuild the window on every slide] --> B[Keep two heaps and mark what leaves]
  B --> C[Keep a balanced tree of the window]
  C --> D[Two heaps with marks are the cheapest in practice]
  D --> E[A tree answers any rank of the window]
```

</details>

## Where to read next

- [Why a value is marked instead of removed](../explanations/wm-delayed.md)
- [Counting the halves without the marks](../explanations/wm-counts.md)
- [The row that teaches the reading](../notes/14-sliding-window-median.md)
