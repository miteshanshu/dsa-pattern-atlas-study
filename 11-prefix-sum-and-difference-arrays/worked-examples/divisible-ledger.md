# Ledger: `4 5 0 -2 -3 1` with divisor 5

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

Every step of the walk from the [lesson](../notes/09-subarray-sum-divisible-by-k.md), on the sample of problem 974. The map starts as `{0: 1}`, the seed of the empty prefix.

## Step by step

| Value | Prefix | Folded residue | Stored count added | Map after recording |
| --- | --- | --- | --- | --- |
| 4 | 4 | 4 | 0 | {0:1, 4:1} |
| 5 | 9 | 4 | 1 | {0:1, 4:2} |
| 0 | 9 | 4 | 2 | {0:1, 4:3} |
| -2 | 7 | 2 | 0 | {0:1, 4:3, 2:1} |
| -3 | 4 | 4 | 3 | {0:1, 4:4, 2:1} |
| 1 | 5 | 0 | 1 | {0:2, 4:4, 2:1} |

The counts add to 0 + 1 + 2 + 0 + 3 + 1 = 7, the official answer.

## Reading the table

- The value 0 in the third row changes nothing and still matters: the prefix stays 9, the residue stays 4, and one more boundary joins remainder 4. Runs made longer by a zero are counted on their own.
- The -3 step shows the fold. The raw prefix is 4, which is already in `0..4`, so nothing changes here. If the raw prefix had been -1, Java's `%` would give -1 and the fold would lift it to 4, matching every earlier boundary whose prefix was 4, 9 or -6.
- The last step finds residue 0 with a stored count of 1: the seed. That one count is the run that starts at the first value, the whole array `4 5 0 -2 -3 1`, which sums to 5.

## The seven runs

The four sightings of residue 4 are boundaries 1, 2, 3 and 5, and their six pairs give six runs: `5`, `5 0`, `5 0 -2 -3`, `0`, `0 -2 -3`, and `-2 -3`. The residue 0 pair, the seed with the final boundary, gives the whole array. Together: the official list of seven.

## The same walk in the code

`DivisibleSubarrays.countDivisible` runs exactly these steps, and the demo prints `divisible=7 oracle=7` for this array. The oracle reaches 7 by summing all 21 runs one at a time.

![Diagram: the ledger](../diagrams/divisible-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seed: remainder 0 seen once"] --> B
 B["Residues: 4 4 4 2 4 0"] --> C
 C["Counts: 0+1+2+0+3+1"] --> D
 D["Total 7 runs"]
```

</details>

[Editable diagram](../diagrams/divisible-ledger.mmd).
