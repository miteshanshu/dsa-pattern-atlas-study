# Ledger: 4 2 2 6 4 with target 6

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

Every step of the count from the [lesson](../notes/11-subarray-xor-equals-k.md), on the sample of this row. The target is `k = 6`.

## Building the prefix XORs

| Boundary | Value folded in | Running XOR |
| --- | --- | --- |
| pre[0] | (seed) | 0 |
| pre[1] | 4 | 4 |
| pre[2] | 2 | 6 |
| pre[3] | 2 | 4 |
| pre[4] | 6 | 2 |
| pre[5] | 4 | 6 |

## Counting the matches

Each step looks up `pre ^ 6` among the earlier boundaries, adds its count, and only then records the boundary.

| Step | pre | pre ^ 6 | Matches | Count after | The runs found |
| --- | --- | --- | --- | --- | --- |
| 1 | 4 | 2 | 0 | 0 | none |
| 2 | 6 | 0 | 1 | 1 | 4 2 |
| 3 | 4 | 2 | 0 | 1 | none |
| 4 | 2 | 4 | 2 | 3 | 2 2 6 and 6 |
| 5 | 6 | 0 | 1 | 4 | 4 2 2 6 4 |

Step 4 finds two matches because the boundary value `4` appeared twice earlier: the run from boundary 1 is `2 2 6`, and the run from boundary 3 is `6`. The last step matches the seed, which is the whole array. Four runs, matching the demo output `count=4 oracle=4`.

![Diagram: Prefix XOR ledger](../diagrams/xork-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["pre values 0, 4, 6, 4, 2, 6"] --> B
 B["Look up pre ^ 6 at each boundary"] --> C
 C["Matches 0, 1, 0, 2, 1"] --> D
 D["Four subarrays XOR to 6"]
```

</details>


## The same walk on "aba"

Problem 1915 on `aba`, with masks written as bits over letters `a`, `b`. The map starts with mask `0` seen once.

- Fold `a`: mask `01`. Equal mask: 0. One-bit neighbours: `00` is in the map once (the run `a`). Count 1.
- Fold `b`: mask `11`. Equal mask: 0. Neighbours: `01` is in the map once (the run `b`). Count 2.
- Fold `a`: mask `10`. Equal mask: 0. Neighbours: `11` once (the run `a`) and `00` once (the run `aba`). Count 4.

The four wonderful substrings of the official example.

## The queries of problem 1829

`nums = 0 1 1 3`, `maximumBit = 2`, so the mask is `3` and every answer is `total ^ 3`.

| Query | Current total | Answer |
| --- | --- | --- |
| 1 | 0^1^1^3 = 3 | 0 |
| 2 | 0^1^1 = 0 | 3 |
| 3 | 0^1 = 1 | 2 |
| 4 | 0 | 3 |

Each removal folds the last value out of the total, so the whole table costs one pass from the end.

## The same walk in the code

`SubarrayXorK.countSubarraysXorK` runs exactly these steps, and the demo prints `count=4 oracle=4` for this array and target. The seed is `1031`.
