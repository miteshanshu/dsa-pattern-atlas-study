[Stack](../README.md) | [Repository root](../../README.md)

# The lesson matrix, row by row

## The script

Three rows of four columns: one, zero, one, one, then four ones, then zero, one, one, one. The heights are rewritten once per row and the pass runs over the heights of that row, with a closing zero after the last column.

## Row zero

The heights are one, zero, one, one.

- Column zero, height one. Push.
- Column one, height zero. The bar of height one closes with a width of one and an area of one. Push the zero.
- Column two, height one. The zero is shorter, so nothing closes. Push.
- Column three, height one. The bar at column two is at least as tall, so it closes with a width of one and an area of one. Push.
- The closing zero. The bar at column three closes with a width of two and an area of two, and the zero bar at column one closes with an area of zero.

The best area on this row is two, from the two columns two and three.

## Row one

The heights are two, one, two, two.

- Column zero, height two. Push.
- Column one, height one. The bar of height two closes with a width of one and an area of two. Push.
- Column two, height two. Nothing closes. Push.
- Column three, height two. The bar at column two is at least as tall, so it closes with a width of one and an area of two. Push.
- The closing zero. The bar at column three closes with a width of two and an area of four, and the bar at column one closes with a width of four and an area of four.

The best area on this row is four, which is the row of ones itself.

## Row two

The heights are zero, two, three, three.

- Column zero, height zero. Push the zero.
- Column one, height two. The zero is shorter, so nothing closes. Push.
- Column two, height three. Nothing closes. Push.
- Column three, height three. The bar at column two closes with a width of one and an area of three. Push.
- The closing zero. The bar at column three closes with a width of two and an area of six, the bar at column one closes with a width of three and an area of six, and the zero bar at column zero closes with an area of zero.

The best area is six, from columns one, two and three across rows one and two.

## What the ledger shows

- Twelve pushes and twelve pops, four of each per row.
- Fifteen reads, five per row, which is four columns plus the closing zero.
- Nothing left open, because the closing zero ends every row's run.
- The areas that grew from two to four to six, which is the column history being carried forward rather than rebuilt.

![Diagram: Three rows](../diagrams/mr-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three rows"]
 A --> B["Twelve pushes"]
 B --> C["Twelve pops"]
 C --> D["Six at the last row"]
```

</details>

