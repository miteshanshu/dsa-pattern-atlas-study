# Why the run count is exact

## The test in one pass

Given a day, the garden becomes a row of open and closed positions. Walking it once, a run of open positions is counted up to the first closed one, then divided by the bouquet size, and the quotients are added. A run that is still open at the end of the row is counted the same way.

Nothing else is needed. The day is the only input the test reads besides the garden and the bouquet size, so a candidate can be checked without building any of the days before it.

## Why no arrangement beats it

A bouquet is k adjacent open flowers, so every bouquet lies inside one run, and two bouquets cannot share a flower. A run of length r therefore holds at most r / k bouquets, rounded down, because r flowers cannot be split into more than that many groups of k.

Packing from the left of each run reaches the bound exactly: take the first k flowers, then the next k, and so on until fewer than k remain. So the pass returns the maximum for that day, and a day is feasible precisely when that maximum reaches the number asked for.

## The remainder is the trap

Dividing the whole row of open flowers by k gives a different and larger number, because it lets a bouquet span a closed position or borrow from the next run. The garden one, ten, three, ten and two on day three is the small example: three open flowers in three separate runs give three single-flower bouquets, while a run of five in one piece with bouquets of three gives one bouquet and two flowers left over.

The same arithmetic explains the refusal. If the bouquets asked for need more flowers than the garden has, no day can ever pass, and the row answers minus one before it searches, because a search over days has no day to offer.

## Why the count never falls as the day rises

Every flower open on one day is still open on any later day, so the set of open positions only grows. A run can lengthen or merge with its neighbour, and a longer run never holds fewer bouquets than the pieces it replaced: splitting a run of r into two runs of a and b with a + b = r can only lose the remainders. So the count is monotone in the day, which is the promise the halving walk needs.

![Diagram: the run count](../diagrams/mb-runs.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[A fixed day] --> B[Mark the open flowers]
    B --> C[Split into runs]
    C --> D[Divide each run by k]
    D --> E[Add the quotients]
    E --> F[Compare with the bouquets asked]
```

</details>

## Where to read next

- [Minimum days to make bouquets](../notes/11-minimum-days-to-make-bouquets.md)
- [Where the two ends of the range come from](mb-bounds.md)
- [The ledger of days](../worked-examples/mb-ledger.md)
- [Chapter 23](../README.md)
