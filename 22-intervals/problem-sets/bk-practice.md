# The practice route

## 1893. Check if All the Integers in a Range Are Covered

Ranges and a question range, and whether every value in the question is covered. The ranges are clipped to the question, marked where they start and past where they end, and one walk over the question finds any position left uncovered.

[The solution](../solutions/check-if-all-the-integers-in-a-range-are-covered-1893.md)

## 315. Count of Smaller Numbers After Self

For each value, how many later values are smaller. A Fenwick tree over the ranks of the values is walked from the right, so each answer is one prefix query and each value is one update.

[The solution](../solutions/count-of-smaller-numbers-after-self-315.md)

## Why these two

Both practice problems the chapter would reach for, My Calendar I and My Calendar II, are already used by an earlier row, so the picks carry the row's two structures on their own. 1893 is the ordered coverage reading, with marks standing in for a map, and 315 is a tree that answers a count per position, which is the row's segment tree in its prefix-sum form. Both are free and both are new to the atlas.

![Diagram: the practice route](../diagrams/bk-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[1893 coverage of a range] --> B[Marks and one walk]
    B[Marks and one walk] --> C[315 smaller counts]
    C[315 smaller counts] --> D[A Fenwick tree from the right]
```

</details>
