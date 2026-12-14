[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Practice route: a chain of pairs, and jobs worth their profit

The activity problem itself has a free problem in its unweighted form and another in its weighted form, and the two are the two halves of this row.

## 646. Maximum Length of Pair Chain

Medium. A pair may follow another only when its left end is strictly past the other's right end. Sorting by the right end and taking every pair whose left end is past the last taken gives the longest chain.

- Take the pairs 1 to 2, 2 to 3 and 3 to 4, where the longest chain is 2, because 2 to 3 cannot follow 1 to 2.
- Then the pairs 1 to 2, 7 to 8 and 4 to 5, where the chain is 3.
- Then say why the strict comparison makes this row's pair rule different from its activity rule.

## 1235. Maximum Profit in Job Scheduling

Hard. Every job has a start, an end and a profit, and a job that ends at a time may be followed by one that starts at that time. Sorting by the end and keeping the best total up to every end answers it, with a binary search for the last job that finishes by the start.

- Take the jobs 1 to 3, 2 to 4, 3 to 5 and 3 to 6 with profits 50, 10, 40 and 70, where the best is 120.
- Then the five jobs of the second example, where the best is 150.
- Then say why the table is needed here and the count is not enough.

## The order to try them

1. Read [why the earliest end is safe](../explanations/asl-end.md) and write the sort and take loop from memory.
2. Solve 646, then say which comparison is strict and why.
3. Read [when a weight changes the reading](../explanations/asl-weights.md), then solve 1235.
4. Come back to [the row](../notes/02-activity-selection.md) and say what all three problems have in common.

![Diagram: the practice route](../diagrams/asl-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[646 chains pairs by their right end] --> B[1235 weighs jobs by their end]
  B[1235 weighs jobs by their end] --> C[Both sort by the end and decide]
```

</details>

## Where to read next

- [Maximum Length of Pair Chain](../solutions/maximum-length-of-pair-chain-646.md)
- [Maximum Profit in Job Scheduling](../solutions/maximum-profit-in-job-scheduling-1235.md)
- [The guide this row writes](../../patterns/sort-by-ending-time.md)
