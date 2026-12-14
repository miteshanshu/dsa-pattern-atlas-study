# The island ledger

[The row itself](../notes/07-number-of-islands.md) · [Chapter 24](../README.md)

![Diagram: the island ledger](../diagrams/grid-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Start at row 0, cell 0"] --> B["Patch 0: four cells"]
    B --> C["Row 0, cell 3: patch 1"]
    C --> D["Row 2, cell 2: patch 2"]
    D --> E["Sizes 4, 1, 1"]
    E --> F["Count 3, largest 4"]
```

</details>

## The grid

Four rows and four columns. The first two cells of the first two rows are land, the last cell of the second row is land on its own, the third cell of the third row is land on its own, and everything else is water.

```
1 1 0 0
1 1 0 1
0 0 1 0
0 0 0 0
```

## The scan, step by step

The scan reads row nought and finds cell nought land, so it starts patch nought and spreads. The spread takes cell one beside it and the two cells below them, which are the whole two by two block, and turns all four to water. The scan then reads the rest of row nought and finds water.

Row one's last cell is land and was not reached, because the block does not touch it, so the scan starts patch one there and the spread finds no land neighbour. Row two's third cell is land and alone for the same reason, so it is patch two.

The rest of the grid is water, so the scan ends with three starts and therefore three patches.

## The sizes

Counting the cells each spread took gives four, one and one, and the largest is four. The sizes are listed in the order the scan found them, which is the order of each patch's earliest cell.

The recursion answers the same three patches, which is the check the row's tests make: a disagreement between the queue and the recursion would mean one of them is wrong about a neighbour, not that the grid has two answers.

## The two practice problems

The first problem asks for the count on a grid of characters, and the official examples answer one for a grid whose land is all joined and three for a grid with two blocks and a pair. The second asks for the largest area on a grid of numbers, and the official examples answer six and zero.

The six is the interesting one: the grid looks like it has eleven land cells, but they are not joined by sides, so the largest patch is six and the statement says so.

## The output

The demo prints the lesson and both problems, and its output is quoted here.

```text
rows: 4
columns: 4
count: 3
sizes: [4, 1, 1]
largest: 4
recursive count: 3
q200 first: 1
q200 second: 3
q695 first: 6
q695 second: 0
```
