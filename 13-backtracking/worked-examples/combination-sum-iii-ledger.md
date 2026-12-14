# The ledger of one bounded search

[Backtracking](../README.md) | [Repository root](../../README.md)

## The case

The slots are 3 and the target is 7, and the numbers are 1 to 9. The nine lines below are the exact output of `CombinationSumIII.trace(3, 7)` from the lesson program.

![Diagram: The ledger](../diagrams/combination-sum-iii-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take 1"] --> B
 B["Take 2"] --> C
 C["Take 3 stops"] --> D
 D["Take 4 answers"] --> E
 E["Stop at 5"] --> F
 F["Stop at 3"] --> G
 G["Stop at 2"]
```

</details>

## Reading the lines

A take line names the value, the slots that stay open and the sum still to reach. A stop line names why a loop ended: the next value is past what is left of the target, or the smallest sum the open slots can reach already passes it.

The nine lines in order:

1. take 1 with 2 slots left and 6 to reach
2. take 2 with 1 slots left and 4 to reach
3. take 3 with 0 slots left and 1 to reach
4. stop with 1 left and no slots
5. take 4 with 0 slots left and 0 to reach
6. answer [1, 2, 4]
7. stop at 5 with 4 left
8. stop at 3 with 2 slots open and 6 left, the smallest sum is 7
9. stop at 2 with 3 slots open and 7 left, the smallest sum is 9

## What the lines show

Line 1 to 3 take 1, 2 and 3 and arrive at the last slot with 1 still to reach. Line 4 is the leaf that fails, and it fails because no number is left to fill the slot, which is the slots bound doing its work at the end of a branch.

Line 5 takes 4 instead of 3, the remaining sum becomes 0 at the last slot, and line 6 is the answer. The loop then moves on: line 7 is the target bound, because 5 is larger than the 4 that is left, and every later value is larger still.

Lines 8 and 9 are the smallest sum bound at the two levels above. With two slots open at 3, the smallest sum is 3 plus 4, which is 7, and 7 is larger than the 6 that is left. With three slots open at 2, the smallest sum is 2 plus 3 plus 4, which is 9, and 9 is larger than the 7 that is left. Neither branch is entered, and neither could have finished.

## What the ledger teaches

The two bounds are not decoration. On this small case they remove two whole levels of the search after the single answer is found, and they remove the branch that would have tried 3 in the last slot. The search makes 5 calls where the full walk makes 512 visits.

The ledger also shows why the answer is found in increasing order: every take moves past its value, so the answer can only be 1, 2, 4 and never 2, 1, 4.

## The counts

The lesson program reports 5 calls at a depth of 3 for this case, and the count of the answers is 1. For k of 3 and n of 9 the same search reports 3 answers, and the table over the numbers gives the same 3 without a search.
