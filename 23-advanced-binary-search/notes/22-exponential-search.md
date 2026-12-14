# Exponential Search

## What the row asks

Every row in this chapter has been given a range to halve. The floor and the ceiling were known before the walk started: a budget, a capacity, a value, an index. This row takes the range away. The array may be sorted but its length may not be known, or the answer may sit somewhere far past the first probe, and there is no sensible ceiling to start from.

Doubling finds the ceiling. A probe starts at one and doubles while it still fails, so the bracket grows to hold the answer in a logarithmic number of steps, and the halving then works inside that bracket only. The walk costs the logarithm of the answer's position rather than the position itself.

## Why doubling is the right probe

A linear scan pays for every position it passes. Doubling pays for the logarithm of the distance, because the probe jumps one, two, four, eight and so on, and the bracket doubles with it. The last failing probe and the first passing one then stand one doubling apart, and the halving starts with that bracket rather than with the whole domain.

The price is that the array must be indexed and ordered: the probe reads position i directly, so the input has to answer for an index it has not reached yet. A stream that can only be read forward cannot be searched this way, and a linked list cannot either.

## The bracket invariant

Two indices are carried: the last one known to fail, and the first one known to pass. The expansion keeps the first fixed at half the probe, because the probe doubled from there and failed, and moves the second to the probe that passed, or to the last index when the probe runs past the end.

When the probe runs past the end the bracket closes at the last index, and if that index still fails then nothing passes and the answer is minus one. That case is not an error; it is the answer for a target above every value.

## The two directions

A first index at or above a target is the shape this row uses, and it is a lower bound inside the bracket. A last index at or below a target is the same walk with the comparison turned around, and it is what a query on a table wants: the largest price a customer can afford, the newest snapshot at or before an id.

![Diagram: doubling finds the bracket, the halving works inside it](../diagrams/22-exponential-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sorted indexed source, no ceiling given] --> B[Probe at one, then double]
    B --> C{Probe passes or runs past the end?}
    C -->|no| B
    C -->|yes| D[Bracket: half the probe to the probe]
    D --> E[Halve inside the bracket]
    E --> F[First index at or above the target]
    F --> G{Value equals the target?}
    G -->|yes| H[Index found]
    G -->|no| I[Minus one]
```

</details>

## What it costs

The expansion costs the logarithm of the answer's position and the halving costs the logarithm of the bracket, so the whole walk is the logarithm of the position. The constant is small: a target at index five hundred of a thousand is found in about twenty probes where a scan would need five hundred.

## The two practice problems

2563 counts pairs whose sum falls inside a window. The array is sorted once and each element is paired against a bound in the part after it, so the count for one element is the difference of two boundary searches, and the walk costs the logarithm of the array per element.

2070 answers a price query with the best beauty affordable. The items are sorted by price once and a running maximum is kept, so a query is one last-at-most search on that table and the answer is the table entry it lands on.

Neither problem repeats a pick already in the atlas, and neither is claimed with an online verdict.

## Where to read next

- [Why doubling finds the bound](../explanations/ex-bracket.md)
- [Two bounds inside the bracket](../explanations/ex-bounds.md)
- [Four ways to find a bound](../comparisons/ex-forms.md)
- [The walk ledger](../worked-examples/ex-ledger.md)
- [The practice route](../problem-sets/ex-practice.md)
- [The guide](../../patterns/exponential-bracketing-then-lower-bound.md)
- [Chapter 23](../README.md)
