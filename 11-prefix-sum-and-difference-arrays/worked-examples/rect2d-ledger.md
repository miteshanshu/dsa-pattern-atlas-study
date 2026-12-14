# Ledger: a 3 by 3 grid and the three problems

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

Every number below is worked by hand from the sample of this row, and the demo prints the same lines next to the oracles. The demo's seed is `1032`.

## Building the table

The grid is

```
1 2 3
4 5 6
7 8 9
```

Each entry is `cell + above + left - corner`:

| P | c=0 | c=1 | c=2 | c=3 |
|---|-----|-----|-----|-----|
| r=0 | 0 | 0 | 0 | 0 |
| r=1 | 0 | 1 | 3 | 6 |
| r=2 | 0 | 5 | 12 | 21 |
| r=3 | 0 | 12 | 27 | 45 |

Row `r=2`, column `c=2`: cell `5`, above `P[1][2] = 3`, left `P[2][1] = 5`, corner `P[1][1] = 1`, so `5 + 3 + 5 - 1 = 12`. The last entry `45` is the whole grid.

## Four-corner queries

- `[1, 3) x [1, 3)`: `P[3][3] - P[1][3] - P[3][1] + P[1][1] = 45 - 6 - 12 + 1 = 28`. The cells are `5 + 6 + 8 + 9 = 28`.
- `[0, 2) x [0, 2)`: `P[2][2] - P[0][2] - P[2][0] + P[0][0] = 12 - 0 - 0 + 0 = 12`. The cells are `1 + 2 + 4 + 5 = 12`.
- `[0, 3) x [1, 3)`: `P[3][3] - P[0][3] - P[3][1] + P[0][1] = 45 - 0 - 12 + 0 = 33`. The cells are `2 + 3 + 5 + 6 + 8 + 9 = 33`.
- `[2, 3) x [2, 3)`: `P[3][3] - P[2][3] - P[3][2] + P[2][2] = 45 - 21 - 27 + 12 = 9`. One cell.
- `[1, 1) x [1, 1)`: the corners coincide, `12 - 3 - 12 + 3 = 0`. An empty rectangle is a legal zero.

## The square of problem 1292

The matrix is three copies of the row `1 1 3 2 4 3 2`, and the threshold is `4`. Side `3` first: the only positions are the five 3 by 3 squares, and the cheapest one starts at column `0` with sum `3 * (1 + 1 + 3) = 15 > 4`. Side `2`: the square at corner `(0, 0)` sums to `1 + 1 + 1 + 1 = 4 <= 4`, so the answer is `2`. Five copies of `2 2 2 2 2` with threshold `1` give a cheapest cell of `2 > 1`, so the answer is `0`.

## The count of problem 3070

Grid `7 6 3 / 6 6 1`, budget `18`. The origin-anchored values are `P[1][1] = 7`, `P[1][2] = 13`, `P[1][3] = 16`, `P[2][1] = 13`, `P[2][2] = 25`, `P[2][3] = 26`. Four of them, `7, 13, 16, 13`, stay at or under `18`: the answer is `4`. Grid `7 2 9 / 1 5 0 / 2 6 6`, budget `20`: the values are `7, 9, 18, 8, 15, 24, 10, 23, 38`, six stay at or under `20`, and the answer is `6`.

## The stamps of problem 2132

Grid `1 0 0 0` repeated five rows, stamp `4 x 3`. A stamp may start at rows `0..1` and columns `0..1`. Column `0` starts cover an occupied cell: their rectangle sum is `4`, not `0`. Column `1` starts are clear: rows `0..3` and `1..4` over columns `1..3` both sum to `0`, so `can[0][1] = can[1][1] = 1`. Now every empty cell: cell `(4, 3)` looks back one stamp height to starts in rows `[1, 1]` and columns `[1, 1]`, finds `can[1][1] = 1`, and is covered; every other empty cell of rows `0..4`, columns `1..3` finds one of the two clear starts in its own window. The answer is `true`. The diagonal grid with a `2 x 2` stamp has no clear position at all, since every window holds a `1`, so the empty cells stay uncovered and the answer is `false`.

![Diagram: the ledger](../diagrams/rect2d-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Cell 5: 5 + 3 + 5 - 1 = 12"] --> B
 B["Table ends at 45, the whole grid"] --> C
 C["Query: 45 - 6 - 12 + 1 = 28"] --> D
 D["Direct walk: 5 + 6 + 8 + 9 = 28"] --> E
 E["Both shapes agree"]
```

</details>


## The same walk in the code

`RectanglePrefix.sum` runs exactly these four-corner reads, `RectanglePrefixOracle.sum` re-walks the cells, and the test class requires them equal on thousands of random rectangles. The demo prints `sum(1,1,3,3)=28 oracle=28` and the three problem examples with their oracles.
