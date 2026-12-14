# Four forms of a feasibility test

## What is being compared

Every row in this chapter halves a range and asks one question of the middle. What changes from row to row is the question. This page sets the four forms side by side, because the row's own form is the one where the question is a construction rather than a count, and the difference is easier to see against the three that came before.

| Form | The test | Row |
| --- | --- | --- |
| Count in order | One sweep closes a run when the next item breaks it | 23.04, 23.10 |
| Count a spread | One sweep takes the next item that clears a gap | 23.05 |
| Sum a ceiling | Every item contributes its ceiling over the candidate | 23.08 |
| Build a pairing | The strongest worker takes the hardest task, boosters rescue | 23.20 |

## The count in order

A capacity is feasible when one left-to-right pass needs no more groups than allowed. The order is given and cannot be rearranged, so the pass is forced and the test is a count. The floor of the range is the largest single item, because an item cannot be split.

## The count a spread

A gap is feasible when a greedy spread over sorted positions takes the next position that clears it, and the count of taken positions reaches the requirement. Here the order is chosen by the greedy, but the choice is forced by the sorted order, so the pass is still one sweep.

## The sum a ceiling

A rate is feasible when the sum of the ceilings of every item over the rate fits the budget. Nothing is grouped and nothing is spread, so the test is a sum, and the floor of the range drops to one because an item can be covered over several units.

## The build a pairing

A count of tasks is feasible when a pairing exists, and the pairing has to be built: the strongest free worker takes the hardest task left, and a booster rescues a task only when no free worker covers it bare. This is the form where a wrong test still terminates and still halves, and still gives a wrong answer, which is why the row spends a page on the exchange arguments rather than on the loop.

## What the comparison is for

The first three forms can be written as a loop over the input with a counter. The fourth cannot: it needs a pool of workers that supports taking the largest and taking the weakest at or above a value, and the correctness lives in the order of those two decisions rather than in the counter. A reader who has written the first three should notice that the halving did not change at all, and that the whole difficulty moved into the test.

The fourth form also shows why a feasibility test is worth separating from the search. The halving is six lines and the test is twenty, and only the test differs between this row and the row before it.

![Diagram: Four feasibility tests under one halving](../diagrams/ag-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One candidate from the halving] --> B[Count in order]
    A --> C[Count a spread]
    A --> D[Sum a ceiling]
    A --> E[Build a pairing]
    B --> F[One forced sweep, no pool]
    C --> F
    D --> F
    E --> G[A sorted pool and two decisions]
```

</details>

## Where to read next

- [The row itself](../notes/20-binary-search-plus-greedy.md)
- [Why the greedy test is exact](../explanations/ag-greedy.md)
- [When a booster is spent](../explanations/ag-boosters.md)
- [The practice route](../problem-sets/ag-practice.md)
- [Chapter 23](../README.md)
