# The path ledger

[The row itself](../notes/10-shortest-path-in-binary-matrix.md) · [Chapter 24](../README.md)

![Diagram: the path ledger](../diagrams/gridbfs-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Three by three board"] --> B["Start at the top left"]
    B --> C["One ring a step"]
    C --> D["Four cells reached"]
    D --> E["1091 and 909 answers"]
```

</details>

## The board

Three rows and three columns, open at the top row and down the right side, blocked in the block on the left.

```text
0 0 0
1 1 0
1 1 0
```

## Step by step

The start is the top left corner, which is open, so the walk begins with one cell counted and the two cells beside it queued: the one to its right, and the one below it, which is blocked and dropped.

The next step takes the top middle cell and queues the top right one, and the diagonal to the right edge of the second row, which is the cell a four-neighbour walk would have needed a second step for.

```text
0 1 2
-  -  2
-  -  -
```

The last step takes the right edge of the second row and queues the bottom right corner, which is the destination. The walk stops there rather than at the end of the board.

```text
0 1 2
-  -  2
-  -  3
```

The table above is the distance form of the same walk, with the blocked cells shown as dashes rather than as minus one. The destination is three steps from the start, which is four cells, and that is the answer the lesson prints.

## The two practice problems

The first problem asks the same question about a board of zeros and ones, so its examples answer two for a two by two board whose corners are the only open cells, four for the row's lesson, and minus one for a board whose start is blocked.

The second problem is a board of squares rather than a board of cells. The squares are numbered from the bottom left, every second row is read right to left, and a square holding a snake or a ladder moves the walker when it lands. Its first example answers four throws and its second answers one.

## The output

The demo prints the lesson and both practice problems, and its output is quoted here.

```text
rows: 3
columns: 3
cells: 4
q1091 first: 2
q1091 second: 4
q1091 third: -1
q909 first: 4
q909 second: 1
```

## What the ledger shows

The count is of cells, not of steps: the destination is three steps away and the answer is four. The table beside it shows the same thing from the other side, because the destination's entry is three.

The blocked start is the case the third line of the first problem answers, and it is decided before the walk begins rather than by the queue emptying. A walk that only checked the start would answer minus one for the right reason on this board and the wrong one on a board where only the end is blocked.
