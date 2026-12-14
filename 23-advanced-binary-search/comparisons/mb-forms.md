# Three readings of one monotone test

## One walk, three tests

Three rows of this chapter run the same halving walk over a number and differ only in what one candidate costs to check. Read side by side, they show that the technique is the walk plus a test, and that the test is where a problem is actually recognised.

| Row | Test | Answer |
| --- | --- | --- |
| 23.09 | fill a day | smallest limit |
| 23.10 | cut a piece | smallest limit |
| 23.11 | count a run | smallest day |

## What stays the same

In all three the candidate is a number between a floor and a ceiling, the test answers yes or no about one candidate, and the answer is the first candidate the test accepts. All three keep the smallest passing candidate with a sentinel below the range, all three halve with a midpoint taken as the floor plus half the difference, and all three refuse an impossible instance before the search instead of after it.

## What changes

The fill of a day and the cut of a piece are the same pass with different names: both walk the items in the given order and close a group when the next item would overflow. The run count is a different pass, because a bouquet is not a group that fills up but a fixed number of adjacent open positions, so the pass counts runs and divides each one.

That difference is visible in the refusal. A day cannot be refused by an item being too large, because flowers are not packed; the garden is refused when it does not hold enough flowers at all.

## What the reader should carry forward

Recognise the walk from the shape of the question, then read the test from the objects the question names: a capacity that fills, a piece that sums, a run that divides. The test is the part that must be re-derived for every problem, and it is the part a copied loop gets wrong.

![Diagram: three readings of one test](../diagrams/mb-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One halving walk] --> B[Fill a day: 23.09]
    B --> C[Cut a piece: 23.10]
    C --> D[Count a run: 23.11]
    D --> E[A monotone test each]
```

</details>

## Where to read next

- [Minimum days to make bouquets](../notes/11-minimum-days-to-make-bouquets.md)
- [Why the run count is exact](../explanations/mb-runs.md)
- [Binary search with a greedy feasibility test](../../patterns/binary-search-greedy-feasibility.md)
- [Chapter 23](../README.md)
