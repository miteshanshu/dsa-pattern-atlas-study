# Ledger: `1 3 4 8` with the four official queries

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

Every step of the walk from the [lesson](../notes/10-prefix-xor.md), on the sample of problem 1310. The seed is `pre[0] = 0`.

## Building the boundaries

| Value | Running XOR | Boundary |
| --- | --- | --- |
| (seed) | 0 | pre[0] = 0 |
| 1 | 0 ^ 1 = 1 | pre[1] = 1 |
| 3 | 1 ^ 3 = 2 | pre[2] = 2 |
| 4 | 2 ^ 4 = 6 | pre[3] = 6 |
| 8 | 6 ^ 8 = 14 | pre[4] = 14 |

## Answering the queries

Each query is `pre[right + 1] ^ pre[left]`:

| Query | Boundaries | Cancellation | Answer |
| --- | --- | --- | --- |
| [0, 1] | pre[2] ^ pre[0] | 2 ^ 0 | 2 |
| [1, 2] | pre[3] ^ pre[1] | 6 ^ 1 | 7 |
| [0, 3] | pre[4] ^ pre[0] | 14 ^ 0 | 14 |
| [3, 3] | pre[4] ^ pre[3] | 14 ^ 6 | 8 |

The answers `2 7 14 8` match the official example.

## Reading the cancellations

- In `[1, 2]`, the boundary `pre[3] = 6` is the XOR of `1 3 4`, and `pre[1] = 1` removes the 1, leaving `3 ^ 4 = 7`. The shared value 1 appears in both boundaries and cancels, because `1 ^ 1 = 0`.
- In `[3, 3]`, a one-value range still uses two boundaries: `pre[4] ^ pre[3]`. The shared prefix `1 3 4` cancels and 8 remains.
- In `[0, 3]` the left boundary is the seed itself. A range that starts at the first value cancels against `pre[0] = 0`, which is why the seed exists.

## The triplet count on the same machine

Problem 1442's sample `2 3 1 6 7` has boundaries `0 2 1 0 6 1`. The prefix 0 appears at boundaries 0 and 3, closing the run `2 3 1` of length 3, which offers 2 splits: the triplets (0,1,2) and (0,2,2). The prefix 1 appears at boundaries 2 and 5, closing the run `1 6 7` of length 3, which offers 2 more: (2,3,4) and (2,4,4). Total 4, the official answer.

## The same walk in the code

`PrefixXor.rangeXorQueries` runs exactly these steps, and the demo prints `rangeXor=[2, 7, 14, 8] oracle=[2, 7, 14, 8]` for this array and `triplets=4 oracle=4` for `2 3 1 6 7`.

![Diagram: the ledger](../diagrams/prefixxor-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seed pre[0] = 0"] --> B
 B["Boundaries 0 1 2 6 14"] --> C
 C["Query = pre[r+1] ^ pre[l]"] --> D
 D["Answers 2 7 14 8"]
```

</details>

[Editable diagram](../diagrams/prefixxor-ledger.mmd).
