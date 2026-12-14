# The practice route

## What the pair is for

The row's test is a construction, and a construction can be built for two different purposes: to cover as many items as possible, or to cost as few coins as possible. The pair takes one of each, so the same halving is seen with a matching on one page and a bill on the other.

## 2071. Maximum Number of Tasks You Can Assign

The row's own question under the judge's signature. Tasks have strength requirements, workers have strengths, each worker takes one task, and a limited number of pills raise a worker by a fixed amount once. The answer is the largest count of tasks that can be finished.

The test is the row's pool: the k easiest tasks, the k strongest workers, hardest task first, the strongest free worker bare, otherwise the weakest worker a pill can rescue. The only difference from the row's lesson is the name of the booster.

## 2861. Maximum Number of Alloys

One machine makes every alloy, each machine needs a fixed amount of each metal per alloy, some stock is already held, and the rest is bought at a price per unit. The answer is the largest number of alloys that fits the budget.

The test costs every machine for a candidate count and keeps the cheapest: the stock covers part of each metal and the shortfall is bought. A candidate is feasible when the cheapest machine fits the budget, and the machines are independent, so the test is a minimum over rows rather than an assignment.

## Why these two and not the obvious pair

The obvious pair for this row is two packing problems, because the chapter is full of them and they are easy to find. That pair would teach the row's halving and repeat the test rows 23.04, 23.06, 23.07 and 23.10 already carry, and the second problem would add nothing the first did not.

2071 and 2861 are the two free problems whose test is genuinely a construction: one builds a pairing with a budget of boosters, the other builds a bill with a budget of coins. 2790, which counts groups of increasing length, and 2333, which thresholds a sum of squared differences, were both read and both free, and both were held back because their tests are a sort with a greedy increment and a count of operations, which are shapes later rows in this chapter can use without repeating this one.

![Diagram: One halving, two constructions](../diagrams/ag-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The row's halving over a count] --> B[2071: build a pairing]
    A --> C[2861: build a bill]
    B --> D[Pool of workers, boosters rescue]
    C --> E[Cost every machine, keep the cheapest]
    D --> F[A count of tasks]
    E --> G[A count of alloys]
```

</details>

## Where to read next

- [The row itself](../notes/20-binary-search-plus-greedy.md)
- [2071. Maximum Number of Tasks You Can Assign](../solutions/maximum-number-of-tasks-you-can-assign-2071.md)
- [2861. Maximum Number of Alloys](../solutions/maximum-number-of-alloys-2861.md)
- [Four forms of a feasibility test](../comparisons/ag-forms.md)
- [Chapter 23](../README.md)
