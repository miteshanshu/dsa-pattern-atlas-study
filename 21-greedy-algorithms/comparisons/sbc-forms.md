# The three readings side by side

## One rule, three ways to find the candidate

| Reading | What it does | Cost |
| --- | --- | --- |
| Heap | Sort by cost, keep the affordable gains in a max-heap, pop the best | O(n log n) |
| Scan | Look through the free affordable tasks each round | O(nk) |
| Search | Try every affordable sequence of rounds | Exponential |

## When each one is right

The heap is the shipped reading: it keeps the cost per round independent of how many candidates exist, which is what makes the rule usable when the candidate set is large.

The scan is the check. It is the same rule written in the most obvious way, so a disagreement between the two is a bug in the heap and never a difference of opinion.

The search is the oracle. It is only usable on small inputs, and it is what the row's tests and the independent harness compare against, because it assumes nothing about the rule being correct.

## What changes between the problems

In the row's own problem the candidates arrive as the budget grows and never leave. In the pass-ratio problem the best candidate changes after every placement, because adding a student shrinks the gain of the class it was added to, so the heap has to take the class back with its new gain. In the seat problem the candidates leave when they are taken and come back when they are released, so the heap has to be maintained rather than filled once.

Those are three different lives for the same structure: a set that grows, a set whose keys change, and a set whose members come and go. Recognising which one a problem has is the part that decides the code.

## What the row checks

All three readings agree on every exhaustive case and every random case the row runs, and the practice problems carry their own second readings: a distribution search for the pass ratio and a scan for the seats.

![Diagram: the three readings side by side](../diagrams/sbc-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[The same best-candidate rule]
    B[A heap for speed]
    C[A scan for a check]
    D[A search for the answer]
    E[All three agree on small cases]
    A --> B
    B --> C
    C --> D
    D --> E
```

</details>
