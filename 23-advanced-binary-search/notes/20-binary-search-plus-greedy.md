# Binary Search + Greedy

## What the row asks

Every row before this one tested a candidate by counting something in one pass: groups, readers, trips, pieces, runs of flowers. The count was fixed by the order the input arrived in, so the test was a single sweep and the answer was a number.

This row tests a candidate by making choices. The question is how many tasks can be finished with the workers available, where each worker carries one task, a worker can only take a task at or below their strength, and a small number of boosters raise a worker's strength once. A count of workers is not the answer, because the wrong pairing wastes a strong worker on an easy task. The test has to build an assignment and report whether one exists.

## Why the answer can be searched

Finish one more task is never harder than finishing one fewer: take the assignment for the larger number and drop one of its pairs. So the counts that can be finished run from zero up to a point and stop, which is the same passing prefix every earlier row in this chapter halved. The range is nought to the smaller of the two lists, and the walk asks the middle count whether an assignment exists.

## The test is an assignment

Two choices make the test exact, and both are exchange arguments rather than searches.

The first is which tasks to attempt. If k tasks can be finished at all, then the k easiest can: replace any chosen task with an easier one that was not chosen and the same worker still covers it. So the test always attempts the k smallest requirements, and the k strongest workers are the ones to use, for the same reason.

The second is the order inside the assignment. Take the hardest of those k tasks first and give it the strongest worker still free. If that worker covers it without a booster, spend nothing. If not, the strongest worker is below the requirement, so no free worker covers it bare, and the only way is a booster: give it to the weakest free worker who reaches the requirement once boosted. Spending a booster on the weakest worker who can use it leaves the stronger workers for the harder tasks still to come, and there are none harder than this one, so nothing is lost.

Read the other way, the rule is that a booster is spent only when the strongest free worker cannot cover the task, and then on the weakest worker it rescues. That is the whole test, and it is a greedy pass over a sorted pool.

## The search

The count is halved between nought and the smaller list. Each probe sorts nothing new, because both arrays are sorted once before the walk, and it copies the k strongest workers into a sorted pool that supports taking the largest, taking the weakest at or above a value, and removing one copy. The probe answers yes when every attempted task found a worker, and no when one task could not.

![Diagram: the count, the greedy test and the halving](../diagrams/20-binary-search-plus-greedy.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Candidate count k] --> B[Take the k easiest tasks]
    B --> C[Take the k strongest workers]
    C --> D[Hardest task first]
    D --> E{Strongest free worker covers it?}
    E -->|yes| F[Use that worker, no booster]
    E -->|no| G{Booster left and a worker reaches it boosted?}
    G -->|yes| H[Spend one booster on the weakest such worker]
    G -->|no| I[The count fails]
    F --> J{Tasks left?}
    H --> J
    J -->|yes| D
    J -->|no| K[The count passes]
```

</details>

## What it costs

The sort is the logarithm of the list once, and each probe copies k workers and walks k tasks with a pool operation per task, so a probe costs k log k at worst. The walk runs the logarithm of the smaller list, so the whole answer costs the sort plus the logarithm times k log k, which is small for the fifty thousand the statement allows.

## The two practice problems

2071 is this row's own question under the judge's signature, with pills named as such and one pill per worker at most. It is the row's lesson written out, and the solution page shows the same pool and the same two decisions.

2861 changes what the test computes. The candidate is a number of alloys, one machine makes all of them, and the test costs every machine for that many alloys and keeps the cheapest: the stock covers part of each metal and the rest is bought at a price. Nothing is assigned and no booster is spent, but the shape is the row's, because the test is a construction whose cost decides feasibility rather than a count of the input. The pair is deliberately one assignment and one cost, so the row's technique is seen once as a matching and once as a bill.

## Where to read next

- [Why the greedy test is exact](../explanations/ag-greedy.md)
- [When a booster is spent](../explanations/ag-boosters.md)
- [Four forms of a feasibility test](../comparisons/ag-forms.md)
- [The walk ledger](../worked-examples/ag-ledger.md)
- [The practice route](../problem-sets/ag-practice.md)
- [Chapter 23](../README.md)
