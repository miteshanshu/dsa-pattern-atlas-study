# Why the best affordable candidate is safe

## The rule

Take the largest gain among the tasks the budget already covers. The word "already" matters: a task whose cost the budget cannot reach is not a candidate at all, so the rule never has to compare an affordable gain with an unaffordable one.

## The exchange

Suppose an answer takes a task with gain g at some round while a task with a larger gain G is affordable at that same round and is taken later, or never. Swap the two. The task with gain G is affordable now, so the swap is legal, and the budget after that round is larger by G minus g. Every task that was affordable after the original round is still affordable after the swap, because the budget is only bigger. The rest of the answer therefore still runs, and the total is larger.

Repeating the swap turns any answer into one whose first round takes the largest affordable gain, then the largest affordable gain of the next round, and so on. So the rule's answer is at least as good as any other, which is what "safe" means here.

## Why the candidate set only grows

The budget never falls, so a task that was affordable at one round is affordable at every later round. Nothing has to be removed from the candidate set and nothing has to be re-admitted. That is what makes a heap enough: the candidates arrive as the budget grows, and each is pushed once.

A problem where the candidate set shrinks, or where a candidate can become unaffordable again, needs a different reading. The seat problem in this row's practice is the other direction: seats leave the candidate set when they are taken and come back when they are released, which a heap also handles, but the proof is about the smallest free seat rather than about a budget.

## Ties

Equal gains can be taken in any order: the budget after the round is the same, so the rest of the answer is unchanged. The row's code breaks ties by index only to keep the scan reading and the heap reading in step, not because the answer depends on it.

## What the row checks

Every combination of up to three tasks with costs 0 to 2 and gains 1 to 3, starting budgets 0 to 2 and up to three rounds, is compared with a search over every affordable sequence. Two hundred random cases up to six tasks are checked the same way, and every case is also checked against the scan reading.

![Diagram: why the best affordable candidate is safe](../diagrams/sbc-candidates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[A larger gain is affordable now]
    B[Swap it into this round]
    C[The budget after the round is larger]
    D[Every later task stays affordable]
    E[The rest of the answer still runs]
    A --> B
    B --> C
    C --> D
    D --> E
```

</details>
