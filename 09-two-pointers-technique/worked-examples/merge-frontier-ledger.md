# Merge ledger, stable heads and protected tail slots

[Chapter](../README.md) | [Repository](../../README.md)

The [demo](../src/main/java/atlas/twopointers/MergeFrontierDemo.java) uses left=[1,4,4,10], right=[2,4,9]. A fresh merge writes seven output keys. Six comparisons finish because the right input ends before the left 10 is drained.

## Forward comparison states

| i | j | k | Heads | Output action |
| --- | --- | --- | --- | --- |
| 0 | 0 | 0 | 1,2 | left 1 |
| 1 | 0 | 1 | 4,2 | right 2 |
| 1 | 1 | 2 | 4,4 | left 4, stable tie |
| 2 | 1 | 3 | 4,4 | left 4, stable tie |
| 3 | 1 | 4 | 10,4 | right 4 |
| 3 | 2 | 5 | 10,9 | right 9 |
| 3 | 3 | 6 | right exhausted | drain left 10 |

Both i and j count consumed items, not output indices in their own arrays. k=i+j after every step. Neither pointer moves just to keep the two indices aligned.

## Backward into supplied storage

Start destination=[1,4,4,10,77,88,99,123], m=4 and source=[2,4,9], n=3. The first three spare cells are arbitrary values, not zeros. The final 123 is outside the merge range and must survive.

| i,j,k before | Selection | Destination after write |
| --- | --- | --- |
| 3,2,6 | left 10 | [1,4,4,10,77,88,10,123] |
| 2,2,5 | right 9 | [1,4,4,10,77,9,10,123] |
| 2,1,4 | right 4 on tie | [1,4,4,10,4,9,10,123] |
| 2,0,3 | left 4 | [1,4,4,4,4,9,10,123] |
| 1,0,2 | left 4 | [1,4,4,4,4,9,10,123] |
| 0,0,1 | right 2 | [1,2,4,4,4,9,10,123] |

Now j=-1 and k=i=0. Stop; the left 1 is already final. Intermediate duplicated values are harmless because only the unread prefixes and finalized suffix have meaning. Do not interpret the entire temporary array as a sorted result.

## A write-count contrast

The shift baseline inserts 2 before the two 4 s and 10, requiring three shifts plus one insertion. The right 4 passes existing left 4 s and then shifts 10, requiring two assignments. Inserting 9 shifts 10 once and writes 9, another two assignments. Total is 8. Backward merge performs 6 assignments. Fresh output performs 7. The methods solve different ownership contracts, so a smaller write count alone is not a universal speed claim.

## Actual compiled output

```text
fresh [1, 2, 4, 4, 4, 9, 10] Work[comparisons=6, writes=7]
shift Work[comparisons=6, writes=8]
back Work[comparisons=6, writes=6]
destination [1, 2, 4, 4, 4, 9, 10, 123]
stable [Item[key=4, origin=L, ordinal=0], Item[key=4, origin=R, ordinal=0]]
```

The final record output preserves L before R when keys tie. [The ownership proof](../patterns/merge-pointer-ownership.md) explains why the backward comparison uses strict >. [Practice](../problem-sets/merge-frontier-practice.md) changes the task while retaining independent cursors.


## Diagram

![Diagram: merge-frontier-ledger](../diagrams/merge-frontier-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Initial tails<br/>left 10, right 9, write 6"] --> B["Place 10 at 6<br/>Left cursor retreats"]
 B --> C["Place 9 at 5<br/>Right cursor retreats"]
 C --> D["Equal 4 tails<br/>Place right 4 at 4"]
 D --> E["Place left 4, left 4, right 2"]
 E --> F["Right exhausted<br/>Left 1 stays in place<br/>Suffix 123 untouched"]
```

</details>
