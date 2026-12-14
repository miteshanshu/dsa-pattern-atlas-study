# Ledger: six cells, three updates, and the three problems

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

Every number below is worked by hand from the sample of this row, and the demo prints the same lines next to the oracles. The demo's seed is `1033`.

## Building the final array

The array has six zeros and the updates are `[0, 2, +3]`, `[1, 4, +1]`, `[3, 5, +2]`. Each lands as two marks:

| mark | +3 update | +1 update | +2 update | total |
|------|-----------|-----------|-----------|-------|
| diff[0] | +3 | | | 3 |
| diff[1] | | +1 | | 1 |
| diff[2] | | | | 0 |
| diff[3] | -3 | | +2 | -1 |
| diff[4] | | | | 0 |
| diff[5] | | -1 | | -1 |
| diff[6] | | | -2 | -2 |

The running totals are `3, 4, 4, 3, 3, 2`: index `0` collects the +3, index `1` adds the +1, index `3` loses the +3 and gains the +2, index `5` loses the +1. The `+1` update reaches the last cell, so its end mark sits at index `5`; the `+2` update reaches it too, and its end mark lands at index `6`, which the walk never reads into the result. The direct walk agrees: cell `4` is covered only by the `+1` update and holds `1`, and the demo prints `result=[3, 4, 4, 3, 3, 2] oracle=[3, 4, 4, 3, 3, 2]`.

## The coverage of problem 1893

Ranges `[[1, 2], [3, 4], [5, 6]]`, asked span `2` to `5`. The coverage over the universe is: value `1` covered once, `2` once, `3` once, `4` once, `5` once, `6` once. Every integer from `2` to `5` has coverage at least one, so the answer is `true`. Ranges `[[1, 10], [10, 20]]`, asked span `21` to `21`: value `21` is covered by neither range, its coverage is zero, and the answer is `false`.

## The feasibility of problem 3355

Values `[1, 0, 1]`, queries `[[0, 2]]`. The coverage is `[1, 1, 1]`: index `0` needs to fall once and can fall once, index `1` needs nothing, index `2` needs once and can once, so the answer is `true`. Values `[4, 3, 2, 1]`, queries `[[1, 3], [0, 2]]`: the coverage is `[1, 2, 2, 1]`, and index `0` needs to fall `4` times but only `1` query covers it. The comparison fails at index `0`, and the answer is `false`; the official explanation walks the two queries and ends at `[3, 1, 0, 0]`, which agrees.

## The pairing of problem 1589

Values `[1, 2, 3, 4, 5]`, requests `[[1, 3], [0, 1]]`. The coverage is `[1, 2, 1, 1, 0]`: sorted frequencies `0, 1, 1, 1, 2` meet sorted values `1, 2, 3, 4, 5`, and the total is `0*1 + 1*2 + 1*3 + 1*4 + 2*5 = 19`. Values `[1, 2, 3, 4, 5, 6]`, requests `[[0, 1]]`: coverage `[1, 1, 0, 0, 0, 0]`, and the two largest values earn the two frequencies, `1*5 + 1*6 = 11`. Values `[1, 2, 3, 4, 5, 10]`, requests `[[0, 2], [1, 3], [1, 1]]`: coverage `[1, 3, 2, 1, 0, 0]`, sorted frequencies `0, 0, 1, 1, 2, 3` meet `1, 2, 3, 4, 5, 10`, and the total is `0 + 0 + 1*3 + 1*4 + 2*5 + 3*10 = 47`.

![Diagram: the ledger](../diagrams/diffarray-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["diff = [3, 1, 0, -1, 0, -1, -2]"] --> B
 B["Prefix: 3, 4, 4, 3, 3, 2"] --> C
 C["Direct walk agrees"] --> D
 D["Coverage answers all three problems"]
```

</details>


## The same walk in the code

`DifferenceArray.applyUpdates` runs exactly these two-mark writes and the prefix walk, `DifferenceArrayOracle.applyUpdates` re-walks every update's cells, and the test class requires them equal on thousands of random batches. The demo prints the sample above and the three problem examples with their oracles.
