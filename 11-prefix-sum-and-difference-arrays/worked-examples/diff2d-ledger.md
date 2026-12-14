# Ledger: a 4 by 4 grid and the two problems

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

Every number below is worked by hand from the sample of this row, and the demo prints the same lines next to the oracles. The demo's seed is `1034`.

## Building the final grid

The grid has four by four zeros and the updates are `[0, 0, 1, 1, +2]`, `[1, 2, 3, 3, +1]`, `[2, 1, 2, 2, +3]`. Each lands as four marks in a 5 by 5 marks grid:

| mark | +2 update | +1 update | +3 update | total |
|------|-----------|-----------|-----------|-------|
| diff[0][0] | +2 | | | 2 |
| diff[0][2] | -2 | | | -2 |
| diff[1][2] | | +1 | | 1 |
| diff[1][4] | | -1 | | -1 |
| diff[2][0] | -2 | | | -2 |
| diff[2][1] | | | +3 | 3 |
| diff[2][2] | +2 | | | 2 |
| diff[2][3] | | | -3 | -3 |
| diff[3][1] | | | -3 | -3 |
| diff[3][3] | | | +3 | 3 |
| diff[4][2] | | -1 | | -1 |
| diff[4][4] | | +1 | | +1 |

Every other mark is zero. The inclusive prefix totals, each cell the sum of every mark above and to its left, give the final grid:

```
2 2 0 0
2 2 1 1
0 3 4 1
0 0 1 1
```

Cell `(2, 2)` collects marks `diff[0][0] = 2`, `diff[0][2] = -2`, `diff[1][2] = 1`, `diff[2][0] = -2`, `diff[2][1] = 3`, `diff[2][2] = 2`: total `4`, which is the `+1` and the `+3` updates, the two that cover it. Cell `(3, 3)` additionally collects `diff[2][3] = -3`, `diff[3][1] = -3`, `diff[3][3] = 3`: total `1`, only the middle update. The demo prints `grid=[[2, 2, 0, 0], [2, 2, 1, 1], [0, 3, 4, 1], [0, 0, 1, 1]]` with the oracle agreeing.

## The matrix of problem 2536

`n = 3`, queries `[[1, 1, 2, 2], [0, 0, 1, 1]]`. The first query marks `(1, 1) +1`, `(1, 3) -1`, `(3, 1) -1`, `(3, 3) +1`; the second marks `(0, 0) +1`, `(0, 2) -1`, `(2, 0) -1`, `(2, 2) +1`. The prefix totals give

```
1 1 0
1 2 1
0 1 1
```

Cell `(1, 1)` is the only one covered by both queries and holds `2`; cell `(2, 0)` is covered by neither and holds `0`. The second official example, `n = 2` with the single query `[[0, 0, 1, 1]]`, paints the whole matrix once: `[[1, 1], [1, 1]]`.

## The count of problem 598

`m = 3, n = 3`, ops `[[2, 2], [3, 3]]`. Building the grid by hand: the first op paints rows and columns `0..1`, the second paints everything, so the corner 2 by 2 block holds `2` and every other cell holds `1`. The maximum is `2`, and it appears four times: the answer is `4`. Without building anything: every op covers the rectangle `[0, min a) x [0, min b)`, here `min a = 2` and `min b = 2`, so the corner block is covered by all `2` ops and `2 * 2 = 4` cells hold the maximum. The twelve-op official example has the same minima and the same answer `4`, and the empty example has no op, so every one of the nine cells holds the maximum `0` and the answer is `9`.

![Diagram: the ledger](../diagrams/diff2d-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Four marks per rectangle"] --> B
 B["Prefix: cell (2,2) = 4"] --> C
 C["Grid ends [[2,2,0,0],[2,2,1,1],[0,3,4,1],[0,0,1,1]]"] --> D
 D["Direct walk agrees"]
```

</details>


## The same walk in the code

`Difference2D.applyUpdates` runs exactly these four-mark writes and the prefix walk, `Difference2DOracle.applyUpdates` re-walks every update's cells, and the test class requires them equal on thousands of random batches. The demo prints the sample above and the official examples with their oracles.
