[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# Why the largest affordable profit is right

## The heap holds what is affordable, the capital holds what is earned

A project can be funded only when the capital already reaches what it needs, and funding it adds its profit to the capital. So the projects that are affordable at any moment are decided by one number, and that number only ever grows. Sorting the projects by what they need and walking that order with one pointer is what makes the set of affordable projects a prefix of the order: the pointer stops at the first project that is still too expensive, and everything behind it has already been pushed.

The heap holds the profits of that prefix, so its front is the largest profit the capital can reach right now. The heap is a max heap because the question is which of the affordable projects pays the most.

## What happens in a round

| Moment | What happens | Cost |
| --- | --- | --- |
| the pointer advances | every newly affordable profit is pushed | one heap write each |
| the front is read | the largest affordable profit | one heap read |
| the project is funded | its profit is added to the capital | one addition |
| the round ends | the next project may be affordable | nothing |

## Why the largest profit and not some other one

Suppose the best plan funds one project next, and among the affordable projects there is one with a larger profit. Funding the larger one leaves the capital at least as large, so every project that was affordable after the original choice is still affordable, and the same number of rounds remains. Swapping the two therefore never gives a worse capital, which is why funding the largest affordable profit can always be part of the best plan.

The reading also never has to un-fund a project: a profit is added once and the capital never falls, so the affordable set never shrinks.

## The lesson run by hand

With a capital of 0 and the projects needing 0, 1 and 1 for profits 1, 2 and 3, the first round pushes only the project that needs nothing, and the front is 1, so the capital becomes 1. The second round pushes the two projects that need 1, and the front is 3, so the capital becomes 4, which is the answer after two rounds. The second lesson case asks for three rounds with the projects needing 0, 1 and 2: the capital goes 1, then 3, then 6, and each round pushed exactly the project the new capital had just reached.

![Diagram: affordable now, largest first](../diagrams/ipo-frontier.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The capital decides what is open] --> B[The pointer pushes each once]
  B[The pointer pushes each once] --> C[Front is the largest profit]
  C[Front is the largest profit] --> D[Funding it raises the capital]
  D[Funding it raises the capital] --> E[The capital never falls]
```

</details>

## Where to read next

- [The reading without a heap](ipo-scan.md)
- [Sort and heap or a scan](../comparisons/ipo-forms.md)
- [The row that teaches the reading](../notes/20-ipo-project-selection.md)
