# The scan over the cells

[The row itself](../notes/07-number-of-islands.md) · [Chapter 24](../README.md)

![Diagram: the scan over the cells](../diagrams/grid-scan.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Row 0, cell 0"] --> B["Land and unmarked"]
    B --> C["Patch 0 spread"]
    C --> D["Next cell in row 0"]
    D --> E["Row 1, cell 0"]
    E --> F["Row 2, cell 2"]
    F --> G["Three starts, three patches"]
```

</details>

## Reading in row order

The scan is two loops, the outer over the rows and the inner over the columns, so the cells are read left to right and top to bottom. The order matters only for what the count can be named after: the first patch found is the one whose first cell comes earliest in that order, and a page that quotes a patch number is quoting that order.

Nothing else depends on it. Any order that reads every cell once would give the same count, because the count is the number of patches and not a property of the reading.

## What starts a patch

A cell starts a patch when it is land and it is still land when the scan reaches it. The second half is the whole trick: a cell that an earlier spread already turned to water is skipped, so each patch is started exactly once, from its earliest cell in the reading order.

The test is one comparison against the land character. There is no separate visited array to keep in step with the grid, and so there is no way for the two to disagree.

## What the spread leaves behind

The spread marks every cell of the patch before the scan moves on, so when the scan reaches the patch's second cell it finds water and moves on. That is why the count is right without a second pass: by the time the scan finishes, every land cell belongs to exactly one patch and the number of starts is the number of patches.

The same property makes the function idempotent in an odd sense: counting the same grid twice gives three and then zero, because the first count sank it. The row's counting function avoids that surprise by working on a copy, and the page on the mark says why both behaviours exist.
