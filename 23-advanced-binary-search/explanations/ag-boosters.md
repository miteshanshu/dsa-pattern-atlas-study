# When a booster is spent

## The rule

A booster is spent at a task only when the strongest free worker cannot cover it bare, and then it goes to the weakest free worker who reaches the requirement once boosted. Every other case spends nothing.

That is one line of code and three separate ideas, so this page takes them apart.

## Why the strongest free worker is asked first

The tasks are placed hardest first, so the task in hand is the hardest one left. If the strongest free worker covers it, then that worker covers every task left, and so does nobody else's strength. Spending a booster here buys nothing, and the booster is worth more later only if a later task needs it, which cannot happen because later tasks are easier. So the bare check comes first and it is always right to use the strongest.

## Why the search for a boosted worker starts at the requirement

The workers who can take the task with a booster are exactly those at or above the requirement minus the boost. Asking the pool for the weakest worker at or above that value is one lookup, and it answers the only question that matters: is there anyone the booster can rescue. A scan from the top would find the same answer more slowly, and a scan from the bottom would have to skip everyone too weak.

## Why the weakest of them, and not the strongest

The rescued worker takes the hardest task left, and every task after is easier. A weak worker who has just been rescued covers nothing bare, so using him up costs nothing later. The strong worker left in the pool covers an easy task bare, which saves a booster that the weak one would have needed. Both orders place this task; only one of them keeps the pool useful.

## What a booster cannot do

It cannot lift a worker twice, so the pool loses the worker when the booster is spent. It cannot rescue a task when the pool is empty, and it cannot make a worker who is still short after the boost cover anything: the eligibility test is against the requirement minus the boost, not against the requirement itself.

## Where it goes wrong

- Spending a booster on a task the strongest worker already covers, which wastes it on a task that needed nothing.
- Giving it to the strongest eligible worker, which leaves a pool of weak workers for the easier tasks and fails the third official example.
- Testing eligibility against the requirement instead of the requirement minus the boost, which refuses every worker the booster could actually rescue.
- Treating the boosters as a count to be minimised rather than a budget to be spent only when needed, which answers a different question.

![Diagram: The booster decision at one task](../diagrams/ag-boosters.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Task in hand, pool of free workers] --> B{Strongest free worker at or above the task?}
    B -->|yes| C[Take the strongest, spend nothing]
    B -->|no| D{Booster left?}
    D -->|no| E[The probe fails]
    D -->|yes| F{Any free worker at or above task minus boost?}
    F -->|no| E
    F -->|yes| G[Take the weakest such worker, spend one booster]
```

</details>

## Where to read next

- [The row itself](../notes/20-binary-search-plus-greedy.md)
- [Why the greedy test is exact](../explanations/ag-greedy.md)
- [The walk ledger](../worked-examples/ag-ledger.md)
- [Chapter 23](../README.md)
