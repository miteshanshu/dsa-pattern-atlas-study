# Why the ceiling count is exact

## The claim

At a fixed rate, the hours the piles need are the sum of the ceilings of each pile over that rate, and that sum decides the candidate. This page is the argument, because the rest of the row depends on the sum being a computation and not an estimate.

## The argument

The eater works one pile at a time and does not move on until the pile is gone, so a pile of size s at a rate of r costs the smallest number of whole hours whose product with r reaches s. That number is the ceiling of s over r. The piles do not interact: the hours spent on one are spent whatever the others are, so the total is the sum. There is no order to choose and no cut to place, which is why this row needs no exchange argument, unlike the packing rows before it.

## The two details that move the answer

The division has to round up. Rounding down would under-count every pile that does not divide exactly, and the search would then return a rate that finishes late. Doing it in whole numbers as the pile plus the rate minus one over the rate keeps the count away from floating point, which would misjudge the boundary at large piles.

A rate below the largest pile is still a candidate. A pile of twelve at a rate of five costs three hours, which is allowed, so the floor of the range is one and not the largest pile. Starting the range at the largest pile would answer a question nobody asked.

## What the argument buys

Because the count is exact, one comparison decides a candidate, and because a larger rate can only need fewer hours, the rates that pass form a suffix. A suffix is what makes the halving walk valid, and it is the same shape the fourth, sixth and seventh rows all rely on, reached here without any packing at all.

![Diagram: the ceiling count](../diagrams/ke-hours.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[A candidate rate] --> B[Take one pile]
    B --> C[Ceiling of pile over rate]
    C --> D[Add the hours]
    D --> E{More piles?}
    E -->|yes| B
    E -->|no| F[Compare with the hours]
    F --> G[A decision, not an estimate]
```

</details>

## Where to read next

- [Koko eating bananas](../notes/08-koko-eating-bananas.md)
- [Where the two ends of the range come from](ke-bounds.md)
- [The ledger of cases](../worked-examples/ke-ledger.md)
- [Chapter 23](../README.md)
