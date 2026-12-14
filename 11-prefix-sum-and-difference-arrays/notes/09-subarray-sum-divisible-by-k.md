# Subarray Sum Divisible by K

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one array

Take the array `4 5 0 -2 -3 1` and the divisor 5. Which runs of neighbouring values add to a multiple of 5? `5` does, `5 0` does, `0` does, `-2 -3` does, and three longer ones do: `4 5 0 -2 -3 1`, `5 0 -2 -3`, and `0 -2 -3`. The count is 7.

The lesson before this one, [Count Zero-Sum Subarrays](08-count-zero-sum-subarrays.md), fixed the target at 0 and counted runs whose two boundaries carry the same prefix. This row keeps the same equality and takes it modulo `k`: a run is divisible by `k` exactly when its two boundaries carry the same prefix remainder. The map key changes from the prefix to the prefix remainder, and nothing else moves.

The PDF names the technique of this row Prefix Modulo + Frequency Map. This lesson reads that name as keeping the prefix sum of the walk taken modulo the divisor, and a map from each remainder to how many times it appeared.

## What the task asks

I get an array and a divisor `k`, and I need the number of non-empty runs whose sum is a multiple of `k`. Negative values and zeros are allowed, so a window with two edges is out.

## The one idea

A run from `i` to `j` sums to `pre[j] - pre[i]`, so it is divisible by `k` exactly when `pre[i] mod k = pre[j] mod k`. For a fixed end `j`, every earlier boundary with the same remainder closes one run. So the map stores, for each remainder, how often it appeared. Seed it with remainder 0 seen once, walk the values, add the stored count of the current remainder, then record it.

One detail does all the work with negative values: the remainder must be the least non-negative one. In Java `-3 % 5` is -3, not 2, so every residue is folded back with `((x % k) + k) % k`. Without that fold, two boundaries that agree modulo `k` would sit under different keys and runs would go missing.

![Diagram: Subarray Sum Divisible by K](../diagrams/09-subarray-sum-divisible-by-k.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Map: remainder 0 seen once"] --> B
 B["Add the next value, fold the prefix mod k"] --> C
 C["Each earlier equal remainder closes one run"] --> D
 D["Then record the remainder count"]
```

</details>

[Editable diagram](../diagrams/09-subarray-sum-divisible-by-k.mmd).

The code is the class [DivisibleSubarrays](../src/main/java/atlas/divisible/DivisibleSubarrays.java). Its `countDivisible` is the frequency walk with `long` prefixes and least non-negative residues. `hasGoodSubarray` answers problem 523, where the run must have length at least two, by keeping the earliest position of each remainder. `minRemoval` answers problem 1590 by keeping the latest position of each remainder and looking for the shortest run whose sum matches the total modulo `p`.

## Three uses

The first use is the row itself, problem 974. For `4 5 0 -2 -3 1` with `k = 5` the folded residues are `4 4 4 2 4 0`. The remainder 4 appears four times, and its six pairs of boundaries give six runs; remainder 0 appears twice with the seed and gives one more. The [ledger](../worked-examples/divisible-ledger.md) lists every step.

The second use changes the question from a count to an existence. In problem 523 a good run must have length at least two, so the map keeps the earliest position of each remainder, never a count. When the same remainder appears again two or more places later, the run between is long enough and the answer is yes. A position map is the right shape because the earliest start gives the longest run.

The third use asks for the shortest run instead. In problem 1590 the whole array sums to some remainder `need` modulo `p`, and removing a run with that same remainder leaves a divisible total. The map keeps the latest position of each remainder, because the latest start gives the shortest run, and the answer is the best length seen, with -1 when only the whole array would do.

## A trace of the sample

The printed run of the class is:

- `a=[4, 5, 0, -2, -3, 1] k=5`
- `divisible=7 oracle=7`
- `b=[23, 2, 4, 6, 7] k=6`
- `good=true oracle=true`
- `c=[23, 2, 6, 4, 7] k=13`
- `good=false oracle=false`
- `d=[3, 1, 4, 2] p=6`
- `remove=1 oracle=1`
- `e=[6, 3, 5, 2] p=9`
- `remove=2 oracle=2`

## Cost

One pass with one map lookup per value, so O(n) expected time and O(k) space for the count form, since only `k` remainders exist. The [comparison page](../comparisons/divisible-versus-window.md) sets the walk against a loop over all runs.

## Mistakes worth naming

- Forgetting the `((x % k) + k) % k` fold on negative values. In Java `-3 % 5` is -3, and a boundary that should match remainder 2 hides under -3.
- Forgetting the seed of remainder 0 seen once. A run that starts at the first value needs it.
- Recording the remainder before counting it. The current boundary would match itself and count an empty run.
- In problem 523, keeping a count when the question needs a length. The earliest position is what proves the run is at least two long, and a second record of the same remainder must not overwrite it.
- In problem 1590, keeping the earliest position when the shortest run is wanted. The latest position gives the shortest run; the earliest gives the longest.
- In problem 1590, returning a length equal to the whole array. Removing everything is not allowed, so that answer means -1.
- Using `int` for the prefix. The values can reach 10^9 and there can be 10^5 of them, so the walk needs `long`.

## Recognizing it in a problem

The cues are a count or a question about runs whose sum divides a fixed number, values that may be negative or zero, and a fixed divisor. The exact count is the frequency map of this row. An existence question with a minimum length keeps the earliest position, and a shortest-run question keeps the latest position, exactly as [Subarray Sum Equals K](06-subarray-sum-equals-k.md) and [Longest Subarray Sum K](07-longest-subarray-sum-k.md) chose their payloads. If the target is an exact sum rather than a remainder, that is the earlier lesson.

## Habits that keep it correct

Say in words whether the map keeps a count, a first position or a last position, and why that one. Fold every residue before it touches the map, including the seed. Write the empty array, a single zero, and all zeros first. Check the count against a loop over every run on random arrays with negative values. The tests in this lesson check 3000 random arrays with values from -9 to 9 and divisors from 2 to 7.

## Questions to answer before moving on

1. Why does each earlier equal remainder close exactly one divisible run?
2. Why does `-3 % 5` need the fold before it is a map key?
3. Why is the map seeded with remainder 0 seen once?
4. In problem 523, why is the earliest position kept instead of a count?
5. In problem 1590, why does the latest position give the shortest run to remove?

## Where to go next

The [proof page](../explanations/divisible-proof.md) turns these claims into an invariant. The [contract page](../explanations/divisible-contract.md) fixes the input rules. The [comparison](../comparisons/divisible-versus-window.md) sets the walk next to a loop over all runs. The [worked ledger](../worked-examples/divisible-ledger.md) follows the sample step by step. The [practice set](../problem-sets/divisible-practice.md) lists three problems, and the solutions are [974](../solutions/subarray-sums-974.md), [523](../solutions/continuous-sum-523.md) and [1590](../solutions/min-removal-1590.md). The reusable pattern is [Prefix Modulo + Frequency Map](../../patterns/prefix-modulo-frequency-map.md).
