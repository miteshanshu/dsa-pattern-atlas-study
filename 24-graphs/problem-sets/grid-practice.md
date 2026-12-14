# The row's practice pair

[The row itself](../notes/07-number-of-islands.md) · [Chapter 24](../README.md)

![Diagram: the practice pair](../diagrams/grid-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Grid of land and water"] --> B["How many patches?"]
    A --> C["How big is the biggest?"]
    B --> D["200: count the starts"]
    C --> E["695: count the cells"]
```

</details>

## 200 Number of Islands

A grid of characters and the question of how many islands it holds, where an island is land joined by sides. This is the row's own question with nothing added, so the answer is the scan and the count, and the grid may be sunk as it is read.

The statement's examples answer one for a four by five grid whose land is a single block with one stray cell joined to it, and three for a grid with a two by two block, a lone cell and a pair. Both are in the row's tests.

## 695 Max Area of Island

A grid of numbers and the question of the largest island's area, which is the number of land cells in it. The scan is the same; what changes is that each spread has to answer how many cells it took, and the answer is the largest of those counts.

The statement's first example answers six on a grid that holds eleven land cells, which is the row's best warning: the cells are not all joined, so counting land is not counting an island. Its second example is a single row of water, which answers zero, and that is the case a solution that starts its best at one gets wrong.

## Which route to take

Both problems take either spread. The count is a few lines with a queue and a few with a recursion, and the area needs the spread to answer its size, which the row's code already does for both.

The recursion is shorter to write and the queue is safer on a grid that may be one long row, because the depth there is the width. Neither problem's constraints force the choice, so the row's pages use the queue for the count and the recursion for the area, and the guide says when to switch.

## What to check before submitting

The four refusals the row's code makes are worth keeping: a missing grid, an empty one, a grid whose rows are not all the same length, and a cell that is neither land nor water. A judge will not send any of them, and a reader who calls the function with one deserves an answer rather than a crash inside a spread.

The other check is the corner case: two land cells that touch at a corner are two islands, not one, because the statement joins cells by sides.
