[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Walking the masks of a small assignment

## The costs

Two rows and two columns, with costs `1, 2` on the first row and `2, 3` on the second. The mask has two bits, so there are four cells: nothing taken, the first column taken, the second taken, and both.

## The walk

- Mask zero is free, and it holds no columns, so the next row is the first one.
- From mask zero, taking column one costs one, and taking column two costs two. Both masks now hold one column.
- From the mask holding column one, only column two is left, and row two pays three, so both columns cost four.
- From the mask holding column two, only column one is left, and row two pays two, so both columns cost four.

The cell for both columns holds four, which is also the cheapest way to give each row its own column, and trying every arrangement outright answers four as well. The build reports four cells filled and four transitions tried.

## Why the row comes from the mask

Each mask holding one column is the second row's turn, whichever column it holds. Counting the bits of the mask says which row is being filled, so the sweep needs no other bookkeeping.

## Where it goes wrong

- Treating a mask as a position, when it is a set of columns.
- Writing into a mask that already holds the column being taken.
- Reading the answer from any cell but the full mask.

![Diagram: two rows, two columns](../diagrams/md-slot.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two rows, two columns] --> B[Mask zero: nothing taken]
  B --> C[Take column one for row one]
  C --> D[Take column two for row two]
  D --> E[Cost four]
```

</details>
