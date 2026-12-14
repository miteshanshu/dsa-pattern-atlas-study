# The ledger of cases

![Diagram: the cases the demo prints](../diagrams/isb-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Lesson of four intervals] --> B[Two points at four and nine]
    B[Two points at four and nine] --> C[Touching pair needs one point]
    C[Touching pair needs one point] --> D[Two apart need two]
    D[Two apart need two] --> E[Nested pair still needs two]
    E[Nested pair still needs two] --> F[An empty list needs none]
```

</details>

## The cases the demo prints

| Case | Points |
| --- | --- |
| Four intervals, lesson | 2 |
| Touching pair | 1 |
| Two apart | 2 |
| Nested set | 2 |
| Empty list | 0 |

## Where the points land

| Case | Points |
| --- | --- |
| Four intervals, lesson | 4, 9 |
| Touching pair | 2 |
| Nested set | 3, 5 |

## The selection count beside it

| Case | Kept |
| --- | --- |
| Four intervals, lesson | 2 |
| Touching pair | 1 |
| Nested set | 2 |

## The two practices

| Case | Answer |
| --- | --- |
| Attacks at 1 and 4, duration 2 | 4 |
| Attacks at 1 and 2, duration 2 | 3 |
| Attacks at 1 to 5, duration 5 | 9 |
| Points, width 1, six of them | 2 |
| Points on a diagonal, width 2 | 3 |
| Two points, width 0 | 2 |

Every number in these tables is printed by the row's demo, and the demo is checked against the saved run before the pages are written.

## Where to read next

- [The stabbing rule](../explanations/isb-points.md)
- [The practice route](../problem-sets/isb-practice.md)
- [The three questions side by side](../comparisons/isb-forms.md)
