# Quick Sort and Partition Practice

![Diagram: 05-quick-practice](../07-sorting-algorithms/diagrams/05-quick-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Three separate practice problems"]
 N1["905: parity groups need one predicate boundary"]
 N2["75: three labels need one unknown-region pass"]
 N3["315: original-position counts need stable index groups"]
 N4["One partition and a complete sort are different tasks"]
 N0 --- N1
 N1 --- N2
 N2 --- N3
 N3 --- N4
```

</details>

These problems practise partition decisions, not a claim that every answer must run a complete quicksort. Titles, difficulties, free status, current constraints and Java starters were checked against the native problem metadata. The solutions are original local implementations, not copied editorials or online acceptance claims.

| Difficulty and problem | Why the pattern fits | Solution |
| --- | --- | --- |
| Easy [905 Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/) | Only two membership categories; numeric order within a category is irrelevant | [Predicate boundary](../solutions/parity-predicate-partition-905.md) |
| Medium [75 Sort Colors](https://leetcode.com/problems/sort-colors/) | Three fixed labels make a single unknown-region pass sufficient | [Three-way labels](../solutions/color-three-way-partition-75.md) |
| Hard [315 Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) | Value splits count cross-group pairs, but original-position order must survive inside each child | [Stable index partitions](../solutions/smaller-right-stable-partition-315.md) |

## Try the decision before the code

For 905, first name a processed even prefix. Next decide where a new even value can be placed. Fin ally ask why the displaced odd value does not need reclassification. For 75, name four regions. Next identify the unknown interval. Fin ally decide whether the replacement from its right end has been examined.

For 315, start with the quadratic pair definition. Next carry original indices through value groups. Fin ally scan those indices from right to left and count the strictly smaller groups already seen. The greater branch needs equal-to-pivot occurrences too. Stable group order is part of the correctness proof, not an optional style choice.

## Native contracts and honest scope

905 returns int[] and allows any satisfying arrangement. 75 returns `void` and forbids library sorting. 315 returns `List<Integer>` and must leave answers aligned with original indices. Separate packages allow all ordinary-instance Solution classes to compile in one Maven module. Each solution explains the isolated starter adaptation and its imports/helpers.

324 Wiggle Sort II was considered but its live metadata says Medium, so it is not mislabeled Hard here. This set uses verified Hard 315 instead. The later Quickselect source row remains unfinished. A related practice example does not close an unreviewed source entry.

## Revision questions

Why would numeric sorting not solve parity grouping? Why does moving a 2 right leave scan fixed? Why is quicksort not a stable index-counting algorithm? Where is a pair counted in 315? Which variants use constant partition state, a logarithmic sort stack or a linear stable buffer? The answers are in the linked guides rather than hidden in a one-line pattern label.

Continue with [quick sort](../07-sorting-algorithms/notes/05-quick-sort.md), [pivot choices](../patterns/quick-pivot-selection.md) and [partition contracts](../comparisons/quick-partition-contracts.md). Official sources are the three problem links in the table; checked native payloads are retained with the review evidence.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
