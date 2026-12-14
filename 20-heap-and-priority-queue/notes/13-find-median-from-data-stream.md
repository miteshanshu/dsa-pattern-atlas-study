[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 13. Find Median From Data Stream

## The problem in one line

The median of a stream is the value between its two halves, so two heaps facing each other hold the halves and the median is read from their fronts.

## The two readings

| Reading | What it keeps | Work |
| --- | --- | --- |
| two heaps | the smaller half and the larger half | the logarithm of the count to add, constant to read |
| one sorted array | every value in order | the count to add, constant to read |

The max heap holds the smaller half and the min heap the larger half, so the two fronts are the values either side of the middle. The sorted array answers the same question with one structure, but every add has to find a place and shift everything larger than it.

## On the lesson runs

| Run | Medians | Pushes | Moves | Shifts |
| --- | --- | --- | --- | --- |
| 1, 2, 3, 4, 5 | 1, 1.5, 2, 2.5, 3 | 11 | 6 | 0 |
| 5, 4, 3, 2, 1 | 5, 4.5, 4, 3.5, 3 | 7 | 2 | 10 |
| the single value 7 | 7 | 1 | 0 | 0 |
| 2, 2, 2 | 2, 2, 2 | 4 | 1 | 0 |

A push is one value entering one of the heaps and a move is a value crossing from one heap to the other, so the counts stay near two pushes and one move per add however many values arrive. Ascending values need no shift at all in the sorted array, because each one belongs at the end, and descending values shift every one of them.

## The code

```java
        lower.add(value);
        pushes++;
        if (!upper.isEmpty() && lower.peek() > upper.peek()) {
            upper.add(lower.poll());
            pushes++;
            moves++;
```

The max heap holds the smaller half, so its front is the largest of that half and the min heap's front is the smallest of the other. A value that arrives larger than the other front crosses over, and the counts are then balanced until they differ by at most one.

## What it costs

An add is a constant number of heap steps, each of which is the logarithm of the count, so an add is the logarithm and the median is constant. The sorted array makes the median a read and the add the count itself: on a thousand random values the heaps made 2002 pushes and 1002 moves where the sorted array shifted 247703 places.

![Diagram: two heaps facing each other](../diagrams/13-find-median-from-data-stream.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The median sits between the two halves] --> B[A max heap holds the smaller half]
  B --> C[A min heap holds the larger half]
  C --> D[A new value goes in and the halves are balanced]
  D --> E[The two fronts are the values beside the middle]
```

</details>

## Where to read next

- [Why two heaps face each other](../explanations/ms-two-heaps.md)
- [The sorted array beside them](../explanations/ms-sorted-array.md)
- [Two heaps, a sorted array or a tree](../comparisons/ms-forms.md)
- [The ledger of this row](../worked-examples/ms-ledger.md)
- [Practice route](../problem-sets/ms-practice.md)
- [The guide this row writes](../../patterns/two-heaps-facing.md)
