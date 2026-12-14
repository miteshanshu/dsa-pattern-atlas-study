[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Why the earliest end is safe

## The choice and the swap

The rule is to take the activity that ends first and then repeat on what is left. The exchange argument for it is short: take any best answer, and let its first activity be some activity A. The activity the rule takes, call it B, ends no later than A does, because B is the earliest end of all. Swapping A for B keeps the answer valid, since everything after A in the plan starts at or after A's end and B ends no later than that, and it does not change the number of activities. So some best answer starts with B, and the same argument applies to the rest.

That is why the rule is right and why sorting by the end is the key: the only thing an activity contributes to the rest of the plan is the time it frees, and the earliest end frees the most.

## What a step looks like

| Moment | What happens | Cost |
| --- | --- | --- |
| an activity is read | its start is compared with the last end | one comparison |
| it fits | it is taken and its end is kept | one assignment |
| it does not fit | it is skipped | nothing |

## Why sorting by the start fails

Sorting by the start and taking the longest first, or the shortest first, both fail on small lists. The classic counterexample is an activity that starts first and runs long: taking it blocks two shorter ones that would both have fitted after it. The end is the only key that carries what the rest of the plan needs.

## The lesson run by hand

The eleven lesson activities sorted by their ends begin 1 to 4, then 3 to 5, 0 to 6, 5 to 7 and so on. The rule takes 1 to 4, then 5 to 7, then 8 to 11, then 12 to 16, which is four activities, and the exhaustive search over all subsets finds no five. The pair 1 to 2 and 2 to 3 is taken whole, because the second starts exactly when the first ends.

![Diagram: the earliest end leaves the most room](../diagrams/asl-end.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The rule takes the earliest end] --> B[Any best answer starts with something]
  B[Any best answer starts with something] --> C[Swapping in the earlier end stays valid]
  C[Swapping in the earlier end stays valid] --> D[So some best answer uses the rule]
```

</details>

## Where to read next

- [When a weight changes the reading](asl-weights.md)
- [The count or the table](../comparisons/asl-forms.md)
- [The row that teaches the reading](../notes/02-activity-selection.md)
