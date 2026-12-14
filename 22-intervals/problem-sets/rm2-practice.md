# Practice

## The row's own problem is not free

Meeting Rooms II itself is a subscription problem, so the row's own class and demo carry the count and the practice applies the same two structures to free problems.

## 373. Find K Pairs with Smallest Sums

Two arrays sorted in ascending order, and the k pairs with the smallest sums, smallest first.

Hints:

1. The smallest pair is the first element of each array.
2. A pair's neighbours are one step along either array, so the next smallest is next to one already taken.
3. A min heap keyed by the sum holds the candidates, and each pair is pushed once.

[The solution](../solutions/find-k-pairs-with-smallest-sums-373.md)

## 502. IPO

Projects with a profit and a capital requirement, k projects at most, and the largest capital reachable starting from w.

Hints:

1. A project can only be taken when the capital already held covers its requirement.
2. Sort the projects by what they need, so the affordable ones arrive in order as capital grows.
3. A max heap of the affordable profits gives the best project for the round.

[The solution](../solutions/ipo-502.md)

## What the two share with the row

373 is the heap discipline of the row without intervals: the front of the heap is the next best, and what is pushed is what the front makes reachable. 502 is the sort-then-heap shape of the row: sort by the threshold that gates a choice, then heap what the threshold has made available.

## Where to read next

- [The lesson](../notes/07-meeting-rooms-ii.md)
- [The ledger](../worked-examples/rm2-ledger.md)

![Diagram: the practice](../diagrams/rm2-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[373: a heap of the next pairs] --> B[502: sort by capital]
    B[502: sort by capital] --> C[Heap what is affordable]
    C[Heap what is affordable] --> D[Take the best each round]
```

</details>
