# 2861. Maximum Number of Alloys

## The statement

A company has several machines and several metals. Machine i needs a fixed amount of each metal per alloy. Some stock of each metal is held, and more can be bought at a price per unit. One machine makes every alloy, and the budget is fixed. The question asks for the largest number of alloys that fits the budget.

The official examples answer two for three metals, two machines, budget 15, compositions 1, 1, 1 and 1, 1, 10, empty stock and prices 1, 2, 3; five for the same with a hundred units of the third metal in stock; and two for two metals, three machines, budget 10, compositions 2, 1 and 1, 2 and 1, 1, stock 1 and 1, prices 5 and 5.

## Hints

One more alloy is never cheaper than one fewer, so the count can be halved.

The machines are independent and only one of them is used, so a candidate is feasible when the cheapest machine for that count fits the budget.

Each machine is limited by its scarcest metal, which bounds the range before the walk starts.

## The solution

The range runs from nought to a bound built from the stock and the budget. Each probe costs every machine and takes the minimum.

```java
long low = 0;
long high = upperBound(comp, held, price, budget);
while (low < high) {
    long middle = (low + high + 1) / 2;
    long bill = cheapest(comp, held, price, budget,
            middle);
    if (bill <= budget) {
        low = middle;
    } else {
        high = middle - 1;
    }
}
return (int) low;
```

The cost of one machine for a count is the shortfall of every metal times its price, added in longs because a count of a hundred million alloys over a hundred units of metal reaches a hundred billion units of value.

```java
long total = 0;
for (int j = 0; j < held.length; j++) {
    long need = alloys * comp[i][j] - held[j];
    if (need > 0) {
        total += need * price[j];
        if (total > budget) {
            break;
        }
    }
}
```

The bound is the most a machine could ever make with the budget spent on one metal at a time, which is a per-metal limit and therefore an over-estimate, so the walk can start from it without checking it.

## Why the minimum over machines and not a sum

All alloys must come from one machine, so the stock and the budget are spent on that machine alone. The cheapest machine is the only one that matters, and the others are alternatives rather than contributors. A sum over machines would answer the question for a factory that shares its metals, which is not this statement.

## What it costs

The sort of nothing: the probe is a walk over machines and metals, so it costs the machines times the metals. The walk runs the logarithm of the bound, and the bound is at most the stock plus the budget divided by the cheapest price, which is small for the stated limits.

![Diagram: the count, the cost per machine and the cheapest](../diagrams/ag-solution-2861.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Halve the count x] --> B[For every machine]
    B --> C[Shortfall of each metal times its price]
    C --> D[Keep the cheapest machine]
    D --> E{Cheapest at most budget?}
    E -->|yes| F[x passes, raise the low end]
    E -->|no| G[x fails, lower the high end]
```

</details>

## Where to read next

- [The practice route](../problem-sets/ag-practice.md)
- [2071. Maximum Number of Tasks You Can Assign](../solutions/maximum-number-of-tasks-you-can-assign-2071.md)
- [Four forms of a feasibility test](../comparisons/ag-forms.md)
- [The row itself](../notes/20-binary-search-plus-greedy.md)
- [Chapter 23](../README.md)
