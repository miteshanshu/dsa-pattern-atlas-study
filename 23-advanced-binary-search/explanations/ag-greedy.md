# Why the greedy test is exact

## The invariant

The probe is a loop over the chosen tasks from the hardest down, and it keeps one promise: before each task is placed, every worker still in the pool is free, and every task already placed used a worker who covers it.

Two facts make the loop exact, and neither needs a search.

The first is that the k easiest tasks are the right ones to attempt. Suppose some set of k tasks can be finished. Sort both sets. The i-th easiest chosen task is at least as hard as the i-th easiest task overall, so replacing the chosen set by the k easiest never makes a pairing harder, and the same pairing still works.

The second is that the strongest free worker should take the hardest remaining task. Suppose a solution gives that task to a weaker worker and leaves the stronger one for a later task. Swapping the two keeps both covered, because the stronger worker covers anything the weaker one did and the weaker worker covers the task the stronger one had, which is no harder. So there is always a solution in the shape the loop builds.

## The walk with one booster

The row's lesson has workers 3, 5 and 9 and tasks 4, 6 and 8, with one booster worth 2. The walk tries three tasks first.

| Task | Strongest free | Action | Pool after |
| --- | --- | --- | --- |
| 8 | 9 | 9 covers it bare | 3, 5 |
| 6 | 5 | 5 is short, booster 5 to 7 | 3 |
| 4 | 3 | 3 is short, no booster left | fails |

Three fails, so the walk halves down. At two tasks the chosen pair is 4 and 6 and the pool is 5 and 9.

| Task | Strongest free | Action | Pool after |
| --- | --- | --- | --- |
| 6 | 9 | 9 covers it bare | 5 |
| 4 | 5 | 5 covers it bare | empty |

Two passes, and the answer is two. The booster is never spent at two tasks, which is the point of spending it only when the strongest free worker falls short.

## Why the booster goes to the weakest worker it rescues

At a task the strongest free worker cannot cover bare, every free worker is below the requirement. A booster helps exactly the workers who reach the requirement once boosted, and among them the weakest should get it. The strongest worker in that group is worth more unspent, because later tasks are easier and a strong worker covers an easy task bare, while a weak worker who was just rescued covers nothing bare.

Giving the booster to the strongest eligible worker is the mistake that looks harmless on the row's own example and fails on 2071's third: three workers of strength 10, three boosters of 10 and tasks 10, 15 and 30, where the two easiest are the ones to attempt and the strongest-first rule places 15 on a boosted 10 and 10 on a bare 10.

## What the greedy does not do

It does not decide which workers to hire, and it does not search over pairings. It reads one pairing per probe, and the halving is what searches. It also does not spend every booster it holds: a booster that no free worker can use is left alone, which is why the probe can pass with boosters unspent and why the answer is a count of tasks rather than a count of boosters.

![Diagram: Why the swap keeps both tasks covered](../diagrams/ag-greedy.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[k easiest tasks, k strongest workers] --> B[Hardest task first]
    B --> C{Strongest free worker covers it?}
    C -->|yes| D[Take that worker, no booster]
    C -->|no| E[Take the weakest worker the booster rescues]
    D --> F[Every earlier pair still covered]
    E --> F
    F --> G[The loop builds a pairing whenever one exists]
```

</details>

## Where to read next

- [The row itself](../notes/20-binary-search-plus-greedy.md)
- [When a booster is spent](../explanations/ag-boosters.md)
- [Four forms of a feasibility test](../comparisons/ag-forms.md)
- [The walk ledger](../worked-examples/ag-ledger.md)
- [Chapter 23](../README.md)
