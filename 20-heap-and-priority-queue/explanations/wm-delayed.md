[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why a value is marked instead of removed

## A heap only gives its front away

A heap can tell you its smallest or largest value, and it can give that value away. It cannot give away a value from the middle, because the array that holds it has no way to find that value without a search. A sliding window needs exactly that: the value that leaves is usually somewhere in the middle of one of the two halves.

So the value is not removed. It is recorded as delayed, and the record says that when this value next reaches a front, it is thrown away rather than counted. That is lazy deletion: the work of removing it is postponed until the removal is free.

## What happens on a slide

| Moment | What happens | What it costs |
| --- | --- | --- |
| a value enters | it is pushed into one half | a walk up |
| a value leaves | a mark is recorded against its half | nothing |
| a mark reaches a front | the value is thrown away there | one read and a poll |
| the halves drift | one front crosses over | a walk up |

Every mark is eventually acted on, because a value that is marked will reach the front of its heap once the smaller values ahead of it are taken or thrown away.

## The lesson run by hand

The window of three over 1, 3, -1, -3, 5, 3, 6, 7 answers 1, -1, -1, 3, 5 and 6. The first value to leave is the 1, which is at a front, so it is thrown away at once; the second to leave is the 3, which sits behind the front of the larger half, so its mark waits until that 3 surfaces. Four of the five removals in the run ended in a skip.

![Diagram: the mark waits at the front](../diagrams/wm-delayed.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A value leaves the window] --> B[A heap cannot lose its middle]
  B --> C[The value is marked as delayed]
  C --> D[The mark waits at the front of its heap]
  D --> E[Only then is the value thrown away]
```

</details>

## Where to read next

- [Counting the halves without the marks](wm-counts.md)
- [Two heaps, a tree or a fresh sort](../comparisons/wm-forms.md)
- [The row that teaches the reading](../notes/14-sliding-window-median.md)
