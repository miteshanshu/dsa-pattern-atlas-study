# The readings side by side

The row reads the same question four ways, and they agree on every case the demo prints.

| Reading | Sorts on | Counts |
| --- | --- | --- |
| sort and scan | left end | the merged list |
| insert in one pass | nothing | the merged list with one interval added |
| append and merge | left end | the same list, by merging again |
| point grid | nothing | the covered runs, by search |

## When each one is the right tool

The sort and scan is the reading to reach for. It sorts once, scans once, and needs no case analysis beyond the boundary comparison.

The one-pass insert is the reading to use when the list is already sorted and merged, which is what makes it cheap. The append and merge is the same answer without the care, and it is the check that keeps the one-pass version honest.

The point grid is not a solution at all. It marks the covered points and reads the runs back, which is only possible when the coordinates are small, and it is what makes the other three tested rather than asserted. It also taught the row its most useful case: a gap of one is invisible on whole points, so the grid has to be doubled.

![Diagram: the readings](../diagrams/mrg-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One question] --> B[Sort and scan]
    B --> C[Insert in one pass]
    C --> D[Append and merge as the check]
    D --> E[The point grid as the search]
```

</details>
