# Koko Eating Bananas

## The idea

A row of piles has to be cleared by one eater working one pile at a time. The eater picks a fixed rate, in units per hour, and a pile of a given size costs the ceiling of that size over the rate: a pile of nine at a rate of six takes two hours, because the second hour is spent on what is left. The question asks for the smallest rate that clears every pile within the hours available.

Nothing is eaten to find that rate. A candidate rate is tested by adding up the hours the piles need at it, and the rate is what gets searched. A bigger rate never needs more hours, so the rates that finish in time form a suffix of the range, and the answer is its first element.

## Why the count is exact

The hours a pile takes at a rate are decided by the pile and the rate alone, with no choice to make and no order to respect: the pile is one pile and the eater works it until it is gone. So the total is a sum of ceilings, which is a computation rather than a bound, and comparing it with the hours available is a decision.

The ceiling is the one place this row differs from a packing. A pile of size nine at a rate of four needs three hours, not two and a quarter, because a partly eaten pile still costs a whole hour. Doing the division in whole numbers and rounding up is the same as the ceiling, and it keeps the count away from floating point.

## The two ends of the range

The floor is one unit per hour, not the largest pile. A rate below the largest pile is still a real candidate here, because a pile can be eaten over several hours; the only rate that cannot work is zero or less. The ceiling is the largest pile, because at that rate every pile takes exactly one hour, which clears everything in as many hours as there are piles.

That makes the impossible case a comparison rather than a search: fewer hours than piles cannot be done at any rate, since each pile costs at least one hour. The row refuses that case before the search starts.

## The lesson

The demo clears the piles four, nine, five and twelve. At a rate of six the hours are one, two, one and two, which the demo prints as the per-pile hours, and the total is six, which is also the answer for six hours. For five hours the answer rises to nine. The two practice problems keep the search and change the test: one counts whole trips made by buses in a fixed time, the other counts cars repaired by mechanics with different ranks.

## What it costs

One count costs the number of piles, and the search runs a logarithmic number of counts over the rate range, so the whole answer costs the number of piles times the logarithm of the largest pile. The running total is kept in a long, because many large piles at a small rate exceed what an int holds.

![Diagram: koko eating bananas](../diagrams/08-koko-eating-bananas.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Piles, hours] --> B[Floor: rate one]
    B --> C[Ceiling: largest pile]
    C --> D[Test the middle rate]
    D --> E[Add the ceilings]
    E --> F{Hours within budget?}
    F -->|yes| G[Keep it, search below]
    F -->|no| H[Search above]
    G --> I[Smallest rate that fits]
    H --> I
```

</details>

## Where to read next

- [Why the ceiling count is exact](../explanations/ke-hours.md)
- [Where the two ends of the range come from](../explanations/ke-bounds.md)
- [Three readings of one monotone test](../comparisons/ke-forms.md)
- [The ledger of cases](../worked-examples/ke-ledger.md)
- [The practice route](../problem-sets/ke-practice.md)
- [Binary search with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
