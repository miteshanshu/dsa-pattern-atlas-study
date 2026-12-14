# Four ways to price a candidate

## What is being compared

Every row in this chapter halves a range and prices one candidate per probe. This page sets the four prices side by side, because the row's price is the only one that reads a table rather than the input.

| Price | What a probe costs | Row |
| --- | --- | --- |
| Count in order | One sweep over the input | 23.04, 23.10 |
| Build a pairing | A pool operation per item | 23.20 |
| Count a ceiling | One division per item | 23.08 |
| Range from a prefix | Two lookups and a subtraction | 23.21 |

## The count in order

The price is a walk that closes a run when the next item breaks it. It reads every item once, and nothing is precomputed because the count depends on the order the input arrives in.

## The build a pairing

The price is a construction: a pool of workers, a decision per task, and a booster spent only when a worker falls short. It reads every chosen item once and keeps a sorted pool, so a probe costs the items times the logarithm of the pool.

## The count a ceiling

The price is a sum of ceilings, one division per item. It reads every item once, and the division is what makes a rate coverable over several units rather than in one.

## The range from a prefix

The price is a stretch of a sorted array, read from a table built once. A probe costs a binary search for the boundary and a subtraction for the total, so it does not read the array at all beyond the logarithm of the boundary.

## What the comparison is for

The first three prices read the input once per probe, so a probe costs the size of the input. The fourth does not: it reads two tables built before the walk, so the probe costs a logarithm and the walk costs the logarithm of the range times the logarithm of the array. That is the difference the prefix buys, and it is why the prefix rows exist as a family rather than as one problem.

The fourth price also shows the limit of the technique. It needs the question to be about values in sorted order, so the array can be sorted without changing the answer, and it needs the cost to be a sum over a stretch rather than a property of the order.

![Diagram: Four prices under one halving](../diagrams/rf-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One candidate from the halving] --> B[Count in order]
    A --> C[Build a pairing]
    A --> D[Count a ceiling]
    A --> E[Range from a prefix]
    B --> F[One sweep over the input]
    C --> G[A pool and a decision per item]
    D --> H[One division per item]
    E --> I[Two lookups and a subtraction]
```

</details>

## Where to read next

- [The row itself](../notes/21-binary-search-plus-prefix-sum.md)
- [Why the prefix makes the test constant time](../explanations/rf-prefix.md)
- [The practice route](../problem-sets/rf-practice.md)
- [Chapter 23](../README.md)
