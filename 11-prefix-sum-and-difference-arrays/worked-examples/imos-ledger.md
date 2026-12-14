# Ledger: a ten-point line and the three problems

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

Every number below is worked by hand from the sample of this row, and the demo prints the same lines next to the oracles. The demo needs no seed, because it uses fixed inputs.

## Building the line

The line has ten zeros, positions `0` to `9`, and the updates are `[1, 4, +2]`, `[3, 6, +3]`, `[6, 8, +1]`. Each lands as two marks in an eleven-cell marks array:

| mark | +2 update | +3 update | +1 update | total |
|------|-----------|-----------|-----------|-------|
| diff[1] | +2 | | | 2 |
| diff[3] | | +3 | | 3 |
| diff[5] | -2 | | | -2 |
| diff[6] | | | +1 | 1 |
| diff[7] | | -3 | | -3 |
| diff[9] | | | -1 | -1 |

Every other mark is zero. The running sums give the final values:

```
position: 0 1 2 3 4 5 6 7 8 9
value:    0 2 2 5 5 3 4 1 1 0
```

Position `5` is `3` because the sum of `diff[0..5]` is `2 + 3 - 2 = 3`: the `+2` range has ended and the `+3` range is still open. Position `6` is `4`: `3 + 1`, the `+1` range has started. Eight positions are above zero, the largest value is `5`, and it first appears at position `3`. The demo prints `values=[0, 2, 2, 5, 5, 3, 4, 1, 1, 0]` with the oracle agreeing.

## The count of problem 2848

`nums = [[3, 6], [1, 5], [4, 7]]`. The marks are `+1` at `3`, `1` and `4`, and `-1` at `7`, `6` and `8`. The running sums over positions `1..7` are `1, 1, 2, 3, 3, 2, 1`, all above zero, and position `8` returns to `0`: `7` points. The second official example, `[[1, 3], [5, 8]]`, marks `+1` at `1` and `5`, `-1` at `4` and `9`, and the running sums are `1, 1, 1, 0, 1, 1, 1, 1` over positions `1..8`: `7` points, with position `4` the gap.

## The moves of problem 1674

`nums = [1, 2, 4, 3]`, `limit = 4`, so the sums run `2..8` and the pairs are `(1, 3)` and `(2, 4)`. Start with a baseline of `n = 4`. Pair `(1, 3)`: the one-move range is `[2, 7]` (`min + 1 = 2`, `max + limit = 7`), and the exact sum is `4`. Pair `(2, 4)`: the one-move range is `[3, 8]`, and the exact sum is `6`. The cost of sum `4` is `4 - 1 (range of the first pair) - 1 (exact of the first pair) - 1 (range of the second pair) = 1`, because the second pair needs one move to reach `4`. That is the minimum over `2..8`, so the answer is `1`. For `[1, 2, 2, 1]` with `limit = 2` the sums run `2..4` and the pairs are `(1, 1)` and `(2, 2)`. Pair `(1, 1)` has one-move range `[2, 3]` and exact sum `2`, so it costs `0` at sum `2`, `1` at sum `3` and `2` at sum `4`. Pair `(2, 2)` has one-move range `[3, 4]` and exact sum `4`, so it costs `2` at sum `2`, `1` at sum `3` and `0` at sum `4`. The totals are `2` at sum `2`, `2` at sum `3` and `2` at sum `4`, so the answer is `2`. The third official example, `[1, 2, 1, 2]` with `limit = 2`, has both pairs summing to `3`, so sum `3` costs `4 - 2 - 2 = 0`.

## The rotation of problem 798

`nums = [2, 3, 1, 4, 0]`, `n = 5`. Element `x` at index `i` loses its point on the cyclic range `[(i - x + 1) mod 5, i]`. Index `0`, `x = 2`: `[4, 0]`, wrapped, so `[4, 4]` and `[0, 0]`. Index `1`, `x = 3`: `[4, 1]`, so `[4, 4]` and `[0, 1]`. Index `2`, `x = 1`: `[2, 2]`. Index `3`, `x = 4`: `[0, 3]`. Index `4`, `x = 0`: no range. The running loss for `k = 0..4` is `3, 2, 2, 1, 2`: at `k = 0`, indices `0`, `1` and `3` lose; the lowest loss is `1` at `k = 3`, so the score is `5 - 1 = 4` and the answer is `3`, matching the official explanation. For `[1, 3, 0, 2, 4]` the losses are equal at every `k`, so the smallest, `0`, is returned.

![Diagram: the ledger](../diagrams/imos-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two marks per range"] --> B
 B["Running sum at 5 equals 3"] --> C
 C["Line ends 0,2,2,5,5,3,4,1,1,0"] --> D
 D["Direct walk agrees"]
```

</details>

## The same sweep in the code

`Imos.applyUpdates` runs exactly these two-mark writes and the sweep, `ImosOracle.applyUpdates` re-walks every update's points, and the test class requires them equal on thousands of random batches. The demo prints the sample above and the official examples with their oracles.
