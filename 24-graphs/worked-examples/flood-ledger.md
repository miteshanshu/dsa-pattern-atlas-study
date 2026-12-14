# The fill ledger

[The row itself](../notes/08-flood-fill.md) · [Chapter 24](../README.md)

![Diagram: the fill ledger](../diagrams/flood-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Fill from row 1, cell 1"] --> B["Three cells recoloured"]
    B --> C["Border walk from the edge"]
    C --> D["Two cells marked"]
    D --> E["130 captures the middle block"]
    E --> F["1020 counts three, then none"]
```

</details>

## The board

Five rows and five columns, with two regions of open cells: a block of three in the upper middle, and a pair at the right of the fourth row that touches the last column.

```
XXXXX
XOOXX
XXOXX
XXXOO
XXXXX
```

## The fill, step by step

The fill starts at the first row and first column of the open block, which is row one, cell one. It reads the colour there, which is O, writes X, and takes the four sides that are also O. Two neighbours qualify, one beside it and one below the cell beside it, and each of those takes its own sides in turn.

The region is three cells, so the fill answers three and the board reads as follows, with the open pair at the bottom untouched because it is a different region.

```
XXXXX
XXXXX
XXXXX
XXXOO
XXXXX
```

## The border walk

On a fresh copy of the same board, the walk seeds from every open cell on the edge. The only open cells on the edge are the two at the end of the fourth row, because the last column is an edge, so both are taken at once and the walk stops there.

It answers two, and the board reads with those two marked, while the block of three is untouched because nothing on the edge reaches it.

```
XXXXX
XOOXX
XXOXX
XXX##
XXXXX
```

## The two practice problems

The first problem asks which regions are surrounded, and on its own board the answer is that the middle block is captured and the single cell at the bottom left survives, because it lies on the edge.

```
XXXX
XXXX
XXXX
XOXX
```

The second problem asks how many land cells cannot walk off the boundary. Its first grid answers three, the three enclosed cells of the middle block, and its second grid answers none, because every land cell there reaches the edge.

## The output

The demo prints the lesson and both problems, and its output is quoted here. One line, the walk's board, is longer than a phone column, so it is broken after a comma below; the break is this page's and the demo prints that line whole.

```text
rows: 5
columns: 5
filled: 3
after fill: [XXXXX, XXXXX, XXXXX, XXXOO, XXXXX]
border reachable: 2
after border walk: [XXXXX, XOOXX, XXOXX,
  XXX##, XXXXX]
q130 first: [XXXX, XXXX, XXXX, XOXX]
q1020 first: 3
q1020 second: 0
```
