# Why the remainder walk counts every divisible run

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

This page proves the claims of the [lesson](../notes/09-subarray-sum-divisible-by-k.md): the walk counts each run whose sum is a multiple of `k` exactly once, and only those runs.

## The equality that drives it

Write `pre[j]` for the sum of the first `j` values, with `pre[0] = 0`. A run from `i` to `j` sums to `pre[j] - pre[i]`. A number is a multiple of `k` exactly when its remainder modulo `k` is 0, and a difference has remainder 0 exactly when the two ends share a remainder:

`pre[j] - pre[i] ≡ 0 (mod k)` if and only if `pre[j] ≡ pre[i] (mod k)`.

So the runs the question wants are exactly the pairs of boundaries that agree on the remainder. The [contract page](divisible-contract.md) fixes what the remainder is for negative values; here it is always the least non-negative one, so two boundaries that agree modulo `k` produce the same key.

## The invariant

The loop walks the values and keeps one map. The claim that holds at every step:

> After the boundary at position `j` is processed, the map holds, for each remainder, how many of the boundaries `0..j` carry it.

The seed is the boundary before the array starts: `pre[0] = 0`, remainder 0, seen once. That entry is what lets a run starting at the first value be counted, because such a run is divisible exactly when `pre[j]` itself has remainder 0.

At each new value the prefix grows by that value and is folded to its least non-negative residue. The loop then does two things in a fixed order:

1. **Count.** It adds the stored count of the current remainder. By the invariant, that is the number of earlier boundaries with the same remainder, and each one closes exactly one run that ends here.
2. **Record.** It merges one more sighting of the current remainder into the map.

## Why the order matters

The count comes before the record so the current boundary never pairs with itself. If the record came first, the lookup would find the boundary it just wrote and count one empty run per step. With the count first, only strictly earlier boundaries are seen, so every counted run has at least one value in it.

## Why nothing is missed and nothing is double counted

Every divisible run ends at some boundary `j`, and at that step its opening boundary is earlier, carries the same remainder, and is already in the map by the invariant, so it is counted. Conversely, every pair the loop counts is an earlier boundary with an equal remainder, which the equality above turns into a divisible run, so nothing extra is counted. A run has exactly one end, so it is counted at exactly one step, and the per-end contributions never overlap.

## The total

The answer is the sum over all ends of the stored counts, kept as a `long`. With `n` values there are at most `n * (n + 1) / 2` runs, which passes the `int` range for the constraints of the row, and the tests exercise that range with an all-zero array.

## What changes in the two problems

Problem 523 keeps the same equality but asks whether any run of length at least two is divisible. The map then stores the earliest position of each remainder, and the answer is yes when the same remainder returns at a distance of two or more. The earliest position is the right payload because it gives the longest possible run for that remainder, so if any record would fail the length test, the earliest one is the last to fail.

Problem 1590 fixes the target remainder at the total of the array modulo `p` and asks for the shortest run. The map stores the latest position of each remainder, because the latest opening boundary gives the shortest run ending here. The walk tries `prefix - need` at each step, the same lookup the [Subarray Sum Equals K lesson](../notes/06-subarray-sum-equals-k.md) used, taken modulo `p`.

![Diagram: the invariant](../diagrams/divisible-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Boundaries 0..j mapped by remainder"] --> B
 B["New value folds prefix mod k"] --> C
 C["Stored count = earlier equal boundaries"] --> D
 D["Count first, then record"] --> E
 E["Each counted pair is one divisible run"]
```

</details>

[Editable diagram](../diagrams/divisible-invariant.mmd).

## Where this is checked

The class [DivisibleSubarrays](../src/main/java/atlas/divisible/DivisibleSubarrays.java) is checked against a loop over every run on 3000 random arrays with negative values and zeros, on empty and all-zero arrays, and on values near 10^9 that force the fold and the `long` prefix to matter. The [ledger](../worked-examples/divisible-ledger.md) walks the sample by hand.
