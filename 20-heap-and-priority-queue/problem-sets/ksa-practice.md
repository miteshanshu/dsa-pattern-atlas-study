[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Practice route: the window, and the candidates a heap can hold

The k-sorted array itself is a classic exercise rather than a judge problem, so this row practices its reading on two free problems where a heap holds the candidates that could still come next: one produces a sequence in order from a frontier, and one sweeps days while a heap holds the events that are open.

## 264. Ugly Number II

Medium. A number is ugly when its only prime factors are two, three and five, and the nth ugly number is wanted. A min heap holds every number produced but not yet written out, so its front is the next in order, and each number written out produces three candidates.

- Take the tenth ugly number, where the answer is 12.
- Then the first, where the answer is 1.
- Then say why a candidate can be written out only when it reaches the front.

## 1353. Maximum Number of Events That Can Be Attended

Medium. Each event may be attended on any day between its start and its end, one event per day, and the most events possible is wanted. The days are walked in order, every event that has started joins a min heap keyed by its end day, and the event that ends soonest is attended.

- Take the three events 1 to 2, 2 to 3 and 3 to 4, where the answer is 3.
- Then the same three with a fourth event from 1 to 2, where the answer is 4.
- Then say why the event that ends soonest is the one to attend.

## The order to try them

1. Read [why the window is k plus one](../explanations/ksa-window.md) and write the window loop from memory.
2. Solve 264, then say what the heap holds and why the front is safe.
3. Read [the reading without a heap](../explanations/ksa-insertion.md), then solve 1353.
4. Come back to [the row](../notes/18-sort-k-sorted-array.md) and say what the two problems share with the window.

![Diagram: the practice route](../diagrams/ksa-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[264 writes out the heap front] --> B[1353 attends the event that ends soonest]
  B[1353 attends the event that ends soonest] --> C[Both take the safe front of a heap]
```

</details>

## Where to read next

- [Ugly Number II](../solutions/ugly-number-ii-264.md)
- [Maximum Number of Events That Can Be Attended](../solutions/maximum-number-of-events-that-can-be-attended-1353.md)
- [The guide this row writes](../../patterns/min-heap-of-size-k-plus-one.md)
