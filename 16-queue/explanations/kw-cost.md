[Queue](../README.md) | [Repository root](../../README.md)

# What the Merge Costs

## Two ways to count the same work

The merge takes every value exactly once and puts it into the answer exactly once, so the polls are the total number of values and nothing can make them fewer. What changes between the forms is the work per value: a heap pays a logarithm of the number of runs, and a sort pays a logarithm of the number of values.

## Why the heap's logarithm is the runs

- The heap holds one entry per run, so its size is the number of runs rather than the number of values.
- An offer and a poll each walk one path of that heap, so each costs the logarithm of the runs.
- The total is therefore the values times the logarithm of the runs, plus one offer per run at the start.

## Why the sort's logarithm is the values

- Collecting every value costs the values, and sorting them costs the values times the logarithm of the values.
- That is cheaper when there are two runs of a thousand values each, and dearer when there are a thousand runs of two.
- The sort also needs every value in memory at once, while the heap needs only one head per run.

## What the numbers say

On the lesson the runs are four and the values are eleven. The heap peaks at four entries, the offers are eleven and the polls are eleven, and the comparisons come to twenty-nine.

The same eleven values sorted by hand would cost about eleven times four comparisons, which is a similar number at this size and a much larger one when the runs are many.

## Where it goes wrong

- Claiming the merge is linear, which it is not: the logarithm of the runs is paid on every value.
- Comparing the heap's logarithm of the runs with the sort's logarithm of the values without checking which is larger for the case at hand.
- Forgetting the one offer per run at the start, which is a real cost when the runs are many and short.
- Counting the advances as comparisons, which mixes the work of the container with the work of the cursor.

![Diagram: one entry per value, one path per poll](../diagrams/kw-cost.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each value enters once"]
 A --> B["Each poll costs a path"]
 B --> C["The work is k and n"]
```

</details>
