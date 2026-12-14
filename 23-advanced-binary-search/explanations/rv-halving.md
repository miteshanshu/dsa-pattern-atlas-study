# Halving a width, not an index

## The invariant

The interval holds the answer at its passing end and a rejected width at its failing end. Every test keeps that, because a midpoint that fails becomes the new failing end and a midpoint that passes becomes the new passing end. The interval shrinks by half at every step, so the two ends meet at the boundary.

There is no match to find. The loop ends because the interval is narrow, not because a candidate equals the answer.

## The walk with a budget of nine

Take stations one to ten, so every gap is one, and a budget of nine stations. The range is zero to nine. The midpoint is four and a half, and at that width each gap of one needs no new station at all, so the total is zero, which is within the budget. The passing end moves down to four and a half.

The next midpoint is two and a quarter, still no station needed, and the passing end moves again. The interval keeps halving with the failing end at zero, because zero width would need an unbounded number of stations and never passes.

Halfway down the halvings the candidate is about a sixth, which needs more than nine stations, so the failing end moves up. The answer settles at one half: each of the nine gaps gets one station, ten pieces of a half each, and the budget is exactly spent.

## The walk with a budget of one

Take stations zero and four with one station. The range is zero to four, the midpoint is two, and one gap of four split at width two needs one station, which is within budget. The passing end becomes two.

The next midpoint is one, which needs three stations, so the failing end becomes one. The interval is now one to two, and halving keeps the passing end at two while the failing end approaches it. The answer is two: one station in the middle of a gap of four leaves two pieces of two.

## Why the passing end is reported

The two ends mean different things. The failing end is a width the budget could not reach, so reporting it would report a gap the stations cannot deliver. The passing end is the narrowest width the budget can still reach at the end of the halving, and the difference between the two ends after a hundred halvings is far below any tolerance the answer needs.

## What the halving does not do

It does not decide where the stations go. The count is the only thing the test needs, and any arrangement that splits each gap into equal pieces of the candidate width achieves the count. That is why the search can ignore the arrangement entirely and still be exact.

![Diagram: the two ends of the interval](../diagrams/rv-halving.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Failing end at zero, passing end at the span] --> B[Midpoint tested]
    B --> C{Budget covers it?}
    C -->|no, too tight| D[Failing end moves to the midpoint]
    C -->|yes| E[Passing end moves to the midpoint]
    D --> F[Interval halves]
    E --> F
    F --> G{Enough halvings?}
    G -->|no| B
    G -->|yes| H[Report the passing end]
```

</details>

## Where to read next

- [The row itself](../notes/19-minimise-maximum-distance.md)
- [Stopping on precision](rv-precision.md)
- [The walk ledger](../worked-examples/rv-ledger.md)
- [Chapter 23](../README.md)
