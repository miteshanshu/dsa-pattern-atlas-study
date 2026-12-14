# Three ways to put one interval in

## The same answer, three readings

| Reading | What it does |
| --- | --- |
| One walk | Copies, absorbs, adds, copies |
| Append and merge | Adds the interval, merges the list again |
| Rebuild from points | Colours the points, reads the pieces back |

The one walk is the technique. The other two are checks, and each is useful for a different reason.

## What the append reading adds

Appending and merging is the definition of the answer written with a tool the reader already trusts: the union of the old pieces with the new interval is exactly what the merge row computes. It costs a sort, so it is not the program, but it is the check that catches a walk that copies a piece it should have absorbed.

## Why rebuilding from points is not a check here

Colouring every covered point and reading the pieces back is the wrong reading for this row, for the reason the merge row already found: two pieces that step by one look like one unbroken run of coloured points even when they share nothing. The insert is checked against the append reading instead.

## What decides between them

The walk is the program because the list is already ordered and only one position is in question. The append reading is the check when the collection is small or the case is awkward. Nothing here needs a search, which is what the practice problem on the right interval does when the question is which interval starts next rather than where one fits.

## What the row checks

The walk and the append reading agree on both official cases and on two hundred random inserts into merged lists; the harness repeats the comparison on three hundred. The runs reading is checked against a separate walk that groups by the step from the previous value.

![Diagram: three readings](../diagrams/ins-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Insert in one walk] --> B[Append then merge]
    B --> C[Rebuild from points]
```

</details>
