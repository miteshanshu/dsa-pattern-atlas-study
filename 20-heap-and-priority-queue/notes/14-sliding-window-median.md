[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 14. Sliding Window Median

## The problem in one line

The window slides one place at a time, so one value enters and one leaves, and the two heaps of the row before this one answer the median if a value that leaves is marked rather than pulled out of the middle of a heap.

## The two readings

| Reading | What it keeps | Work |
| --- | --- | --- |
| two heaps with delayed removals | the two halves and a count of the values that left | the logarithm of the window per slide |
| a fresh sort of every window | the window sorted from nothing | the window times its logarithm per slide |

A heap can only give its front away, so a value that leaves the window from the middle of a heap cannot be taken out. It is recorded as delayed instead, and the record is only acted on when that value reaches a front, which is the lazy deletion the guide of the tenth chapter describes.

## On the lesson runs

| Run | Medians | Pushes | Moves | Skipped |
| --- | --- | --- | --- | --- |
| 1, 3, -1, -3, 5, 3, 6, 7 with a window of three | 1, -1, -1, 3, 5, 6 | 12 | 4 | 4 |
| the single window 1, 2 | 1.5 | 2 | 0 | 0 |
| the window of one over 4, 2, 9 | 4, 2, 9 | 5 | 2 | 2 |
| four twos with a window of two | 2, 2, 2 | 5 | 1 | 2 |

A skip is a delayed value that reached a front and was thrown away there. The lesson run adds eight values and removes five, and four of those five were thrown away when they surfaced.

## The code

```java
    public void remove(int value) {
        removes++;
        prune();
        if (!lower.isEmpty() && value <= lower.peek()) {
            delayedLower++;
        } else {
            delayedUpper++;
        }
        delayed.merge(value, 1, Integer::sum);
        balance();
    }
```

The mark is recorded against the heap that holds the value, because the two halves are counted without their delayed values. That count is what decides which front is the median, so a delayed value must not be counted as if it were still in the window.

## What it costs

A slide is one add and one removal, and each of those is a constant number of heap steps, so a slide costs the logarithm of the window rather than the window itself. On a thousand values with a window of fifty the heaps made 1976 pushes, 976 moves and 279 skips, and every median matched the sorted slice of the same window.

![Diagram: a value leaves and is marked](../diagrams/14-sliding-window-median.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The window slides one place at a time] --> B[Two heaps hold its two halves]
  B --> C[A value leaves the window]
  C --> D[It is recorded as delayed, not pulled out]
  D --> E[The delay is acted on when it reaches a front]
```

</details>

## Where to read next

- [Why a value is marked instead of removed](../explanations/wm-delayed.md)
- [Counting the halves without the marks](../explanations/wm-counts.md)
- [Two heaps, a tree or a fresh sort](../comparisons/wm-forms.md)
- [The ledger of this row](../worked-examples/wm-ledger.md)
- [Practice route](../problem-sets/wm-practice.md)
- [The guide this row reuses](../../patterns/two-heaps-lazy-deletion.md)
