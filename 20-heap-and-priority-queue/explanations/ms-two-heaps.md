[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why two heaps face each other

## The median is a place between the halves

The median of a set of values is the middle one when the count is odd and the mean of the two middle ones when it is even. So the question is never about the whole order, only about the values immediately either side of the middle.

Split the values into the smaller half and the larger half. The largest of the smaller half and the smallest of the larger half are exactly the two values beside the middle, and both are fronts of heaps that are ordered the right way round: a max heap for the smaller half, a min heap for the larger half.

## What happens to each value

| Moment | What happens | What it costs |
| --- | --- | --- |
| a value arrives | it is pushed into the max heap | a walk up |
| it beats the other front | it crosses into the min heap | a walk up each way |
| the counts drift | one front crosses back | a walk up |
| the median is asked | the front is read | nothing |

The counts are kept so that the max heap holds the same number of values as the min heap or one more, which is what leaves the median at the max heap's front when the count is odd.

## The lesson run by hand

The values 1, 2, 3, 4 and 5 arrive in order. After the first the max heap holds 1 and the median is 1. After the second the halves are 1 and 2 and the median is their mean, 1.5. Each later value crosses over once and the balance moves one value back, so five adds cost eleven pushes and six moves and every median is read from a front.

![Diagram: a value arrives and the halves are balanced](../diagrams/ms-two-heaps.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A value arrives] --> B[It goes into the max heap of the smaller half]
  B --> C[If it is larger than the other front it crosses over]
  C --> D[The counts are balanced to differ by one at most]
  D --> E[The median is the max heap front, or the mean of both]
```

</details>

## Where to read next

- [The sorted array beside them](ms-sorted-array.md)
- [Two heaps, a sorted array or a tree](../comparisons/ms-forms.md)
- [The row that teaches the reading](../notes/13-find-median-from-data-stream.md)
