# Subarray Sum Proof

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## The claim

Let `a` have `n` values, let `pre[j]` be the sum of the first `j` values with `pre[0] = 0`, and let `k` be the target. The number of non-empty runs with sum `k` is the number of pairs `(i, j)` with `0 <= i < j <= n` and `pre[i] = pre[j] - k`. The map walk counts exactly those pairs.

![Diagram: Subarray Sum Proof](../diagrams/subarray-sum-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Invariant: map holds boundaries 0 to j - 1"] --> B
 B["A run is a pair of boundaries"] --> C
 C["Sum k means earlier prefix is pre j - k"] --> D
 D["Add boundary j to the map, move on"]
```

</details>

[Editable diagram](../diagrams/subarray-sum-invariant.mmd).

## Runs and pairs of boundaries

A non-empty run is a block of neighbouring values from position `i` up to but not including position `j`, with `i < j`. Different pairs `(i, j)` are different runs, and every run is one pair. The sum of the run is `pre[j] - pre[i]`, because `pre[j]` is the values before `j` and `pre[i]` is the values before `i`, and the first group holds the second. The run sums to `k` exactly when `pre[i] = pre[j] - k`. Nothing here needs the values to be positive, so negative values and zeros are fine.

## The loop invariant

At the start of the round that handles end `j` (for `j = 1` to `n`), the map holds, for each value `v`, the number of boundaries `i` with `0 <= i <= j - 1` and `pre[i] = v`, and `prefix` equals `pre[j - 1]`.

1. Before the first round the map holds the single boundary 0 with `pre[0] = 0`, and `prefix` is 0.
2. In the round, `prefix` becomes `pre[j]`. The lookup reads the number of boundaries `i <= j - 1` with `pre[i] = pre[j] - k`, which is the number of runs that end at `j` and sum to `k`. The round adds that number to the count. Then it records `pre[j]`, so the map holds the boundaries `0` to `j`, which is what the next round needs.

The lookup comes before the record. If the record came first, the map would also hold boundary `j`, and for `k = 0` the lookup would match boundary `j` with itself, which is a run of no values.

## Why the count is exact

Every run ends at one `j`, and the round for that `j` counts the runs ending there once each, one per matching earlier boundary. No run is counted in two rounds. So the total is the number of pairs.

## The non-overlapping picks of problem 1546

Take the runs in the order in which they end. A run that ends as early as possible leaves the most room to the right, so a best choice can always take the earliest-ending run first: any choice that starts with a later-ending run can swap it for the earliest one without overlapping the rest. After a pick at `j`, the next run has to begin at `j` or later, so its earlier boundary must be `j` or later. Clearing the set and recording `pre[j]` leaves only the boundary `j` and boundaries after it. The count of picks is then the largest possible. A test checks this against a dynamic program that tries every start for every end.

## The parity counters of problem 1524

A run has an odd sum when `pre[j] - pre[i]` is odd, which is when `pre[j]` and `pre[i]` have different parity. The only information the lookup needs is how many earlier boundaries have each parity, so two counters replace the map. The empty prefix has parity even, so the even counter starts at 1.

## The two runs of problem 1477

For a fixed `j`, the runs that end at `j` and sum to the target start at the boundaries `i` with `pre[i] = pre[j] - target`. The shortest one starts at the latest such `i`, so a map from prefix to its latest boundary gives it. Let `best[j]` be the shortest run with the target sum that lies within the first `j` values. A pair of runs that do not overlap has a first run inside the first `i` values and a second run that starts at `i`. For each `j`, the best pair whose second run ends at `j` uses the shortest run ending at `j` and `best[i]`. A later `i` gives a shorter run ending at `j` and a `best[i]` that is no larger, so the latest `i` is the best choice. Taking the minimum over all `j` covers every pair, since each pair has one run that ends last.

## Why long

A prefix of 100000 values of 10000 is 1 billion, which fits an `int`, but the class takes any `int` values and any `long` target. A prefix of values near `Integer.MAX_VALUE` does not fit, so the class uses `long`. The count of runs can reach about `n * (n + 1) / 2`, so the count is `long` too.

## What the proof does not say

It does not say the map lookup is O(1) in the worst case. It does not say the walk works when the array changes between questions. It does not make a window with two edges correct for negative values. It does not make the greedy pick of problem 1546 correct for a different question, such as one that asks for the longest total length.
