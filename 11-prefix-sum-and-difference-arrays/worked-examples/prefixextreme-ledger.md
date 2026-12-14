# Ledger: one array and the three problems

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

Every number below is worked by hand from the sample of this row, and the demo prints the same lines next to the oracles. The demo needs no seed, because it uses fixed inputs.

## Building the four arrays

The array is `a = [2, 1, 4, 3, 6, 5, 8, 7]`. Each prefix cell is the better of the cell before it and the new element:

| i | a[i] | pmax | pmin |
|---|------|------|------|
| 0 | 2 | 2 | 2 |
| 1 | 1 | 2 | 1 |
| 2 | 4 | 4 | 1 |
| 3 | 3 | 4 | 1 |
| 4 | 6 | 6 | 1 |
| 5 | 5 | 6 | 1 |
| 6 | 8 | 8 | 1 |
| 7 | 7 | 8 | 1 |

The suffix arrays run from the right and give `smax = [8, 8, 8, 8, 8, 8, 8, 7]` and `smin = [1, 1, 3, 3, 5, 5, 7, 7]`. For the cut, `k = 1` fails because `pmax[0] = 2` is above `smin[1] = 1`. The cut `k = 2` holds because `pmax[1] = 2` is at most `smin[2] = 3`, so the smallest split is `2`, with left `[2, 1]` and right `[4, 3, 6, 5, 8, 7]`. The demo prints all four arrays and the split with the oracle agreeing.

## The mountain of problem 2908

`nums = [8, 6, 1, 5, 3]`. The smallest values before each position are `pmin = [8, 6, 1, 1, 1]` and after each are `smin = [1, 1, 1, 3, 3]`. Peak `j = 1` has value `6` and left side `8`, which is not below it. Peak `j = 2` has value `1` and left side `6`, not below it. Peak `j = 3` has value `5`, left `pmin[2] = 1` and right `smin[4] = 3`, both below it, so the sum is `1 + 5 + 3 = 9`. The answer is `9`, matching the official example. For `[5, 4, 8, 7, 10, 2]` the peaks `8`, `7` and `10` give `4 + 8 + 2 = 14`, `4 + 7 + 2 = 13` and `4 + 10 + 2 = 16`, so the answer is `13`. For `[6, 5, 4, 3, 4, 5]` no peak has a smaller value on both sides, so the answer is `-1`.

## The pair of problem 1014

`values = [8, 1, 5, 2, 6]`. The running value starts at `8`. Spot `1`: `8 + 1 - 1 = 8`, then the running value becomes `max(8, 1 + 1) = 8`. Spot `2`: `8 + 5 - 2 = 11`, the running value stays `8`. Spot `3`: `8 + 2 - 3 = 7`. Spot `4`: `8 + 6 - 4 = 10`. The largest score is `11`, matching the official example. For `[1, 2]` the only pair scores `1 + 2 - 1 = 2`.

## The cut of problem 915

`nums = [5, 0, 3, 8, 6]`. The suffix minimum is `[0, 0, 3, 6, 6]` and the running prefix maximum starts at `5`. Cut `1`: `5 <= 0` is false. Cut `2`: the maximum is still `5`, and `5 <= 3` is false. Cut `3`: `5 <= 6` is true, so the answer is `3`, with left `[5, 0, 3]`. For `[1, 1, 1, 0, 6, 12]` the suffix minimum is `[0, 0, 0, 0, 6, 12]`. Cuts `1` to `3` fail because the left maximum `1` is above `0`, and cut `4` holds because `1 <= 6`, so the answer is `4`.

![Diagram: the ledger](../diagrams/prefixextreme-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each cell is the better of two"] --> B
 B["pmax 2,2,4,4,6,6,8,8"] --> C
 C["Cut 2: pmax 2 <= smin 3"] --> D
 D["Direct scan agrees"]
```

</details>


## The same cells in the code

`PrefixExtreme.prefixMax` and the three other builders run exactly these steps, `PrefixExtremeOracle` rescans every range, and the test class requires them equal on hundreds of random arrays. The demo prints the sample above and the official examples with their oracles.
