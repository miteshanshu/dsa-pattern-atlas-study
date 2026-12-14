# The rotting ledger

[The row itself](../notes/09-rotting-oranges.md) · [Chapter 24](../README.md)

![Diagram: the rotting ledger](../diagrams/rotten-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["The lesson board"] --> B["One source at row 1"]
    B --> C["Six fresh cells"]
    C --> D["Four minutes"]
    D --> E["994 and 542 answers"]
```

</details>

## The board

Three rows and three columns, one rotten orange at the top left, six fresh oranges and two empty cells.

```text
2 1 1
1 1 0
0 1 1
```

## Minute by minute

The first minute turns the two fresh oranges beside the source, which are the one to its right and the one below it. The source itself is not turned again, because it was marked when it was queued.

```text
2 2 1
2 1 0
0 1 1
```

The second minute takes the neighbours of those two: the top right cell, and the middle cell, which both of them can reach. The walk turns it once, because it is marked as it is queued rather than as it is taken.

```text
2 2 2
2 2 0
0 1 1
```

The third minute reaches the bottom middle cell from the middle one, and the fourth reaches the bottom right corner from there. Nothing fresh is left, so the answer is four.

```text
2 2 2
2 2 0
0 2 2
```

## The two practice problems

The first problem asks the same question as the lesson, so its own board answers four and its second board answers minus one, because the orange in the bottom left corner is cut off from the only rotten one by an empty cell. The third example is a single row with an empty cell and a rotten one, which answers zero because nothing is fresh.

The second problem asks for the distance of every cell from the nearest zero, so its answer is a matrix rather than a number. Its first board is all zeros around one one, so the matrix it answers is the board it was given, and its second board has a corner of ones that answers one and two.

## The output

The demo prints the lesson and both practice problems, and its output is quoted here. The matrix lines are longer than a phone column, so they are shown whole below and are not wrapped by this page; the code block scrolls instead.

```text
rows: 3
columns: 3
sources: 1
minutes: 4
q994 first: 4
q994 second: -1
q542 first: [[0, 0, 0], [0, 1, 0], [0, 0, 0]]
q542 second: [[0, 0, 0], [0, 1, 0], [1, 2, 1]]
```

## What the ledger shows

The minutes are the number of passes, not the number of cells turned, and the ledger is written to make that visible: four passes turned two cells, two cells, one cell and one cell. A walk that counted cells would answer six.

The negative answer is decided before the walk runs, by counting the fresh cells, and the ledger's last line for the first problem is the case where the count never reaches zero.
