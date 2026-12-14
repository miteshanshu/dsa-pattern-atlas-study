# Four readings of the same removal

## The same question, four readings

| Reading | What it does |
| --- | --- |
| Keep by earliest end | Sorts on the right end, keeps what fits |
| Subset search | Tries every set of intervals |
| Weighted program | Sorts, then compares skip and take |
| At most k | The same program with a budget |

The first is the row's technique. The second is the definition written out and is the check on the first. The third and fourth are what the question becomes once the intervals carry weights or a budget.

## Why the greedy rule stops at counting

The greedy rule chooses by one number, the end, and that is enough while every interval counts the same. A weight is a second number that the end order knows nothing about, so a heavy interval that blocks two light ones has to be compared rather than assumed, and the comparison is the program.

## Why the boundary is a separate decision

Closed and half-open intervals differ on one point, the point where one interval ends and the next begins. The row's own lesson is closed; the taxi problem is half-open; the events problem is closed again. The readings take the boundary as a parameter so that the same code answers all three, and the demo prints both answers for one weighted collection to show that they differ.

## What the row checks

The greedy count is compared with the subset search on every triple from a small pool, on two hundred random collections in the tests and three hundred in the harness. Both weighted readings are compared with the quadratic scan on the same random collections, in both boundaries, and the at-most-k reading is checked against the unbudgeted one at a budget equal to the length.

![Diagram: four readings](../diagrams/rmv-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Keep by earliest end] --> B[Subset search]
    B --> C[Weighted program]
    C --> D[At most k]
```

</details>
