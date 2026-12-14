# Why two marks rebuild every value

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The marks keep one invariant

Claim: after the batch, the running total `run[i] = diff[0] + ... + diff[i]` is the final value of cell `i`. An update `[l, r, delta]` contributes `+delta` to `diff[l]` and `-delta` to `diff[r + 1]`, and nothing else. So `run[i]` collects `+delta` from every update whose start `l` is at or before `i`, and `-delta` from every update whose end mark `r + 1` is at or before `i`, meaning `r` is before `i`. The updates left over are exactly those with `l <= i <= r`: the ones that cover cell `i`. Each contributes its `delta` once, so `run[i]` is the sum of the deltas of the covering updates, which is the final value of cell `i`. The claim holds for every index, so one prefix walk rebuilds the whole array.

## The end mark belongs just past the range

The subtraction has to undo the addition for every cell after `r` and for no cell inside. Marking `diff[r]` would remove `delta` starting at cell `r` itself, and cell `r`, which the update covers, would miss its share. Marking `diff[r + 1]` removes `delta` starting at the first uncovered cell, and because the marks array has length `n + 1`, an update that reaches the last cell still finds a cell for its end mark. That cell is never read into the result: the walk stops at index `n - 1`.

## Why coverage questions collapse to one comparison

Problem 3355 asks whether each index can fall to zero. Every query can lower any subset of its covered indices by one, and no query can lower an index it does not cover, so index `i` can fall at most `cover[i]` times, the count of queries whose spans hold `i`. That bound is also reachable: to lower index `i` exactly `cover[i]` times, use every covering query on it. Independence makes the answer a per-index check: lower each index by as many of its covering queries as its value demands, which never exceeds what the covering queries allow, so the array becomes zero exactly when `cover[i] >= nums[i]` for every `i`. The [ledger](../worked-examples/diffarray-ledger.md) checks both official examples against this comparison.

![Diagram: the invariant](../diagrams/diffarray-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["diff[l] += d marks the start"] --> B
 B["diff[r+1] -= d marks the end"] --> C
 C["Prefix sum at i adds every start"] --> D
 D["and removes every finished update"] --> E
 E["value[i] is exact"]
```

</details>


## Why the pairing of problem 1589 is optimal

The score of a permutation is the sum over requests of the values placed inside the request's span, which regroups by index: each index contributes `value at i * cover[i]`. Placing values is choosing which value earns which frequency. Take any two indices with frequencies `f1 >= f2` holding values `v1 < v2`; swapping the values changes the total by `(v2 * f1 + v1 * f2) - (v1 * f1 + v2 * f2) = (v2 - v1) * (f1 - f2) >= 0`, so no arrangement beats the one where sorted values meet sorted frequencies. Sorting both and pairing largest with largest is optimal, and the modulo is applied to the final total.
