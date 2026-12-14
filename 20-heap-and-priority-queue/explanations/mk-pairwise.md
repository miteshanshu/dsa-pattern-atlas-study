[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why merging two at a time costs more

## Two lists are cheap, many lists are not

Two sorted lists merge by walking both, one comparison per value taken, which needs no heap at all because there is only ever one candidate per list. That is the reading the twenty first problem of this row uses.

Merging many lists by doing that repeatedly means merging the first two, then merging the result with the third list, and so on. A value that survives every round is compared again in every round, so its cost grows with the number of lists rather than with the logarithm of that number.

## The rounds of the pair reading

| Lists | Rounds | Values touched |
| --- | --- | --- |
| 2 | 1 | the count |
| 4 | 3 | about twice the count |
| 8 | 7 | about three times the count |

The heap reading touches each value once, because a value enters the heap once and leaves it once.

## What the lesson run shows

A thousand values in eight lists of 125 cost the heap 4005 comparisons, and the pair reading merged 4375 values in all, at most one comparison each. The gap is small here because the lists are few and short; it widens as the number of lists grows, which is the reason the heap reading exists.

The other difference is memory. The pair reading needs an intermediate list for every round, while the heap reading needs one entry per list and writes straight into the answer.

![Diagram: the rounds of the pair reading](../diagrams/mk-pairwise.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Merge two lists at a time] --> B[Every value is merged once per round]
  B --> C[Eight lists need three rounds]
  C --> D[One heap of cursors takes each value once]
  D --> E[The gap grows with the number of lists]
```

</details>

## Where to read next

- [One cursor per list](mk-cursors.md)
- [Heap, pair merge or a sort](../comparisons/mk-forms.md)
- [The ledger of this row](../worked-examples/mk-ledger.md)
