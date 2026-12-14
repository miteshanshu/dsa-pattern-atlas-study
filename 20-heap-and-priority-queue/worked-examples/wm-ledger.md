[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the fourteenth row

## What this page records

Every number here comes from running the row's code. The runs are small on purpose, and the thousand-value run uses the same code on random values with a window of fifty.

## The lesson runs

| Run | Medians |
| --- | --- |
| the lesson window | 1, -1, -1, 3, 5, 6 |
| the single window | 1.5 |
| the window of one | 4, 2, 9 |
| four twos | 2, 2, 2 |

| Run | Adds | Removes | Pushes | Moves | Skipped |
| --- | --- | --- | --- | --- | --- |
| the lesson window | 8 | 5 | 12 | 4 | 4 |
| the single window | 2 | 0 | 2 | 0 | 0 |
| the window of one | 3 | 2 | 5 | 2 | 2 |
| four twos | 4 | 2 | 5 | 1 | 2 |

The lesson window is 1, 3, -1, -3, 5, 3, 6, 7 with a window of three, the single window is 1, 2, the window of one is 4, 2, 9 and the four twos are 2, 2, 2, 2 with a window of two.

A skip is a marked value that reached a front and was thrown away there. The window of one skips on every removal, because the leaving value is always the only value in the window and therefore always at a front.

## The thousand values

A thousand random values with a window of fifty made 1976 pushes, 976 moves and 279 skips, and every one of the 951 medians matched the sorted slice of the same window.

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 480 | 1, 3, -1, -3, 5, 3, 6, 7 with a window of three | 1, -1, -1, 3, 5, 6 |
| 480 | the pair 1, 2 with a window of two | 1.5 |
| 480 | 4, 2, 9 with a window of one | 4, 2, 9 |
| 1172 | five plates on stacks of two, then two stacks emptied by index | 2, 5, 4, 3, 1, then nothing |
| 1172 | two plates on stacks of one | 2, then 1, then nothing |

Both are checked on random input: the sliding medians against every sorted slice, and the plates against a list of stacks that is scanned directly.

![Diagram: the ledger of the sliding window](../diagrams/wm-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The lesson window answers 1, -1, -1, 3, 5, 6] --> B[Twelve pushes, four moves and four skips]
  B --> C[A thousand values cost 1976 pushes and 976 moves]
  C --> D[279 values were thrown away as delayed]
  D --> E[Every median matched the sorted slice]
```

</details>

## Where to read next

- [Why a value is marked instead of removed](../explanations/wm-delayed.md)
- [Counting the halves without the marks](../explanations/wm-counts.md)
- [Practice route](../problem-sets/wm-practice.md)
