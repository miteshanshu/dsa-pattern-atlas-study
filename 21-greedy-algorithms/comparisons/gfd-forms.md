[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Greedy or a search

## Two readings of the same amount

| Reading | Keeps | Work |
| --- | --- | --- |
| the local choice loop | the coins still usable | steps times the coins |
| the search over amounts | the best count for every amount | amount times the coins |

Both answer the coin question, and the search is the one that is always right. What differs is what they cost and what they claim.

## When each one wins

The loop is the one to reach for when the system is known to be canonical or when the exchange argument holds, because it is one pass and it needs no table. It is also the reading that generalises to the problems of this chapter, where the state is a queue or a set of intervals rather than an amount.

The search is the one to reach for when the rule is unproven, when the input is small enough for a table, or when the point is to check the rule. It is the honest answer where no exchange argument holds, and it is what turns a belief about the rule into a fact.

## What they cost on the lesson runs

On the canonical system the two readings agreed on every amount from 1 to 1000, with 4000 steps in the loop and a table filled once per amount in the search. On the three-coin system they disagreed at 6, which is the case the lesson turns on: 3 coins against 2. The disagreement is not a bug in either reading; it is the rule being wrong on that system.

![Diagram: the loop and the search](../diagrams/gfd-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The loop takes the largest coin] --> B[The search fills every amount]
  B[The search fills every amount] --> C[The loop is one pass]
  C[The loop is one pass] --> D[The search is always right]
```

</details>

## Where to read next

- [The local choice and where it fails](../explanations/gfd-local.md)
- [The exchange argument](../explanations/gfd-exchange.md)
- [The row that teaches the reading](../notes/01-greedy-fundamentals.md)
