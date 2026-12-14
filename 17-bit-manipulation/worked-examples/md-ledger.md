[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked example: two rows and two columns

## The costs

The first row costs `1` and `2`, the second `2` and `3`. Two rows means two bits, so the table has four cells.

## The cells

- Nothing taken costs zero, and the next row is the first.
- The first column taken costs one, and the next row is the second.
- The second column taken costs two, and the next row is the second.
- Both columns taken costs four, reached either as one then three, or as two then two.

The cheaper of the two routes to the full mask is four, and the build reports four cells and four transitions.

## The same table on other inputs

- One row and one column has two cells and one transition, and its answer is that single cost.
- Three rows have eight cells and twelve transitions.
- The full mask's cell is the cheapest complete assignment, which trying every arrangement confirms on two hundred random grids.

## A different question on the same shape

The partition problem keeps a running group sum instead of a cost. The values `4, 3, 2, 3, 5, 2, 1` split into four equal groups, and the values `1, 2, 3, 4` do not split into three, which the table and an outright placement agree on.

![Diagram: four cells, four transitions](../diagrams/md-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Costs one two and two three] --> B[Four masks, four tries]
  B --> C[Best four]
  C --> D[The oracle agrees]
```

</details>
