[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The reading without a heap

## Merge, sort, then slide a window

If every number is paired with the list it came from and the pairs are sorted by value, then any range is a slice of that order. A window over the slice covers all lists exactly when every list has at least one number inside it, which a count per list answers in constant time as the window grows and shrinks.

The reading slides the right end forward, and whenever the window covers every list it records the range and moves the left end forward. That is the same range the heap reading measures, found from the other direction: the heap advances one list head, and the window advances one number.

## What happens in a round

| Moment | What happens | Cost |
| --- | --- | --- |
| the right end moves | one number joins the window | one count |
| the window covers all | the range is recorded | one subtraction |
| the left end moves | one number leaves the window | one count |

The window is correct because the count per list tells it exactly when a list is missing, and the recorded range is the smallest because the left end only moves when a covering window already exists.

## When it is worth it

The merge reading needs every number in hand and pays a sort, but then the window is one pass and no heap operations. The heap reading needs only the heads and can run on lists that arrive as streams. On five lists of two hundred both readings gave the same width, and the merge reading measured 200 windows while the heap reading measured 931.

![Diagram: a window that covers every list](../diagrams/srg-sweep.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Pair every number with its list] --> B[Sort the merged pairs]
  B[Sort the merged pairs] --> C[Slide a window that covers all lists]
  C[Slide a window that covers all lists] --> D[Keep the narrowest window seen]
```

</details>

## Where to read next

- [Why the running maximum is needed](srg-window.md)
- [Heap and window or a merge](../comparisons/srg-forms.md)
- [The row that teaches the reading](../notes/19-smallest-range-covering-k-lists.md)
