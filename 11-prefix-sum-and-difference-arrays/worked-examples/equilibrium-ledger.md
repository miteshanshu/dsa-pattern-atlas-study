# Equilibrium Ledger

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The array

The array is `4 1 -1 1 1 -1 6`, with 7 values and a total of 11. The results below were printed by a run of `EquilibriumDemo`, and `EquilibriumTest` pins the total, the leftmost position and the list of positions, and compares the gaps with the oracle. At each position the left sum is the sum before it, and the right sum is `11 - left - value`.

![Diagram: Equilibrium Ledger](../diagrams/equilibrium-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["total = 11, left = 0"] --> B
 B["Position 0: right = 7, gap 7"] --> C
 C["Add 4: left = 4"] --> D
 D["Position 1: right = 6, gap 2"]
```

</details>

[Editable diagram](../diagrams/equilibrium-ledger.mmd).

## Position by position

| i | value | left | right | gap |
| --- | --- | --- | --- | --- |
| 0 | 4 | 0 | 7 | 7 |
| 1 | 1 | 4 | 6 | 2 |
| 2 | -1 | 5 | 7 | 2 |
| 3 | 1 | 4 | 6 | 2 |
| 4 | 1 | 5 | 5 | 0 |
| 5 | -1 | 6 | 6 | 0 |
| 6 | 6 | 5 | 0 | 5 |

The gaps are `7 2 2 2 0 0 5`. The gap is 0 at positions 4 and 5, so the equilibrium indices are 4 and 5, and the leftmost is 4. The last position has the empty right side, with sum 0, and the first has the empty left side.

## The same test as `2 * left + value = total`

At position 4 it reads `2 * 5 + 1 = 11`, which holds. At position 5 it reads `2 * 6 - 1 = 11`, which holds. At position 3 it reads `2 * 4 + 1 = 9`, which is not 11.

## Problem 2574 on 10 4 8 3

The total is 25. The official example answers `15 1 11 22`.

| i | value | left | right | gap |
| --- | --- | --- | --- | --- |
| 0 | 10 | 0 | 15 | 15 |
| 1 | 4 | 10 | 11 | 1 |
| 2 | 8 | 14 | 3 | 11 |
| 3 | 3 | 22 | 0 | 22 |

## Problem 2256 on 2 5 3 9 5 3

The total is 27. The official example answers 3. Averages use integer division.

| i | front sum | front average | back sum | back average | gap |
| --- | --- | --- | --- | --- | --- |
| 0 | 2 | 2 | 25 | 5 | 3 |
| 1 | 7 | 3 | 20 | 5 | 2 |
| 2 | 10 | 3 | 17 | 5 | 2 |
| 3 | 19 | 4 | 8 | 4 | 0 |
| 4 | 24 | 4 | 3 | 3 | 1 |
| 5 | 27 | 4 | 0 | 0 | 4 |

The smallest gap is 0, at position 3.

## Problem 1712 on 1 3 2 2 5 1 4

The prefix cells are `0 1 4 6 8 13 14 18`, and the total is 18. The class `EquilibriumDemo` prints 4 splits, matching its oracle. A split with cuts before `i` and `j` is good when `pre[j] >= 2 * pre[i]` and `2 * pre[j] <= 18 + pre[i]`.

| first cut i | pre[i] | first good j | last good j | splits |
| --- | --- | --- | --- | --- |
| 1 | 1 | 2 | 4 | 3 |
| 2 | 4 | 4 | 4 | 1 |
| 3 | 6 | 5 | 4 | 0 |
| 4 | 8 | none | none | 0 |
| 5 | 13 | none | none | 0 |

The total is 3 + 1 = 4. For `i = 3` the first good `j` is past the last, so the block is empty.

## What to do with your own array

Pick five values with a zero or a negative one. Add the total first. Walk the positions and write the left sum, the right sum and the gap in a table. Find the positions where the gap is 0. Then pick a short array of non-negative values and list the good three-part splits by hand, and check them against the cells.
