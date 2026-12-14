# Longest Subarray Sum K

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one target

Take the array `2 -1 4 -3 1 5` and the target 3. Which runs of neighbouring values add to 3? `-1 4` does, with length 2. `-3 1 5` does, with length 3. And `2 -1 4 -3 1` does, with length 5: the sum climbs to 5 in the middle and comes back to 3, which only negative values allow. The longest is 5.

The counting version of this question appears in the previous lesson, [Subarray Sum Equals K](06-subarray-sum-equals-k.md). This row asks for the longest run instead of the count, and that one change flips what the map stores: the counting row keeps how many times each prefix appeared, and this row keeps the earliest position where it appeared.

The PDF names the technique of this row Prefix Sum + First Occurrence Map. This lesson reads that name as keeping the prefix sum of the walk so far, and a map from each prefix value to the first boundary where it appeared.

## What the task asks

I get an array and a target, and I need the length of the longest non-empty run whose sum is the target, or 0 when there is none. Negative values are allowed, so a window with two edges is out.

## The one idea

As before, a run from `i` to `j` sums to `pre[j] - pre[i]`, so it sums to `k` exactly when `pre[i] = pre[j] - k`. For a fixed end `j`, the longest run starts at the earliest boundary with that prefix. So the map stores, for each prefix value, the first boundary where it was seen, and never updates it. At each end, look up `prefix - k`, take the length `j - first`, and record the current prefix only if it is new.

![Diagram: Longest Subarray Sum K](../diagrams/07-longest-subarray-sum-k.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Map: prefix 0 first at boundary 0"] --> B
 B["Add the next value to the prefix"] --> C
 C["Earliest prefix minus k gives the longest run"] --> D
 D["Record the prefix only if it is new"]
```

</details>

[Editable diagram](../diagrams/07-longest-subarray-sum-k.mmd).

The code is the class [LongestSubarraySum](../src/main/java/atlas/longestsum/LongestSubarraySum.java). Its `longestWithSum` is the first-occurrence walk with `long` prefixes. `answerLimitedSumQueries` sorts a copy and binary searches prefix sums. `longestWellPerforming` keeps the earliest index of each prefix of a +1/-1 walk in an offset array. `countMedianK` keeps counts of each balance on the left of a pivot and matches them from the right.

## Four uses

The first use is the longest run. For `2 -1 4 -3 1 5` with the target 3 the prefixes are `0 2 1 5 2 3 8`. The prefix 2 appears at boundaries 1 and 4, and only boundary 1 is kept, so the run that ends at 5 with the earlier prefix 0 has length 5. The [ledger](../worked-examples/subarray-longest-ledger.md) lists every step.

The second use has no map at all. In problem 2389 the question is about a subsequence, so order does not matter: the best way to fit many values under a budget is to take the smallest ones. Sort a copy, build prefix sums, and binary search the longest prefix that fits each query.

The third use narrows the values to +1 and -1. In problem 1124 a day is tiring when it has more than 8 hours, and an interval is well-performing when tiring days beat the rest. The walk is +1 or -1 per day, and the longest well-performing interval ends at each position with the earliest prefix one below the current one. Because consecutive prefixes differ by exactly one, that single lookup is enough.

The fourth use counts instead of maximizing. In problem 2488 the values are a permutation and the median of a run must be exactly `k`, which is when the balance of greater-than-k minus less-than-k is 0 or 1. The map keeps how often each balance appears on the left of `k`, and the walk to the right matches the two balances that make a median.

## A trace of the sample

The printed run of the class is:

- `a=[2, -1, 4, -3, 1, 5] k=3`
- `longest=5 oracle=5`
- `limited=[2, 3, 4] oracle=[2, 3, 4]`
- `wpi=3 oracle=3`
- `median=3 oracle=3`

## Cost

One pass with one map lookup per value, so O(n) expected time and O(n) space. The 1124 walk uses an offset array instead of a map, because the prefix stays between -n and n. The 2389 answer costs O(n log n) for the sort and O(log n) per query. The [comparison page](../comparisons/subarray-longest-versus-window.md) sets the walk against a loop over all runs.

## Mistakes worth naming

- Updating the map when a prefix repeats. The earliest boundary gives the longest run, so a repeated prefix must keep its first position.
- Forgetting the empty prefix 0 at boundary 0. A run that starts at the first value needs it.
- Looking up the prefix after recording it. For a target of 0 that would give a run of length 0, which is not a run.
- Using a window with two edges on negative values. The sum does not move in one direction when an edge moves.
- Using `int` for the prefix. A prefix of large values passes the `int` range.
- In problem 1124, looking up only the exact prefix instead of the prefix one below. A well-performing interval needs a strictly positive balance, so the earlier prefix must be at most the current one minus 1.
- In problem 2488, letting the pivot add to the balance. The value `k` itself is neither greater nor less.

## Recognizing it in a problem

The cues are a longest or shortest run with an exact sum, values that may be negative, and a question where the earliest or latest earlier boundary is the one that matters. If every occurrence has to be counted, that is the previous lesson. If the values are all positive and the question is about a sum at most the target, a window with two edges is enough.

## Habits that keep it correct

Say in words whether the map keeps a count, a first position or a last position, and why that one. Write the empty array, a single value equal to the target, and a target of 0 first. Check the length against a loop over every run on random arrays with negative values. The tests in this lesson check 3000 random arrays with values from -3 to 3.

## Questions to answer before moving on

1. Why does the longest run start at the earliest matching prefix?
2. Why is a repeated prefix not recorded again?
3. In problem 1124, why is the lookup for exactly the prefix one below the current one?
4. In problem 2389, why can the values be sorted before the prefix sums are built?
5. In problem 2488, which two balances give a median of exactly `k`?

## Where to go next

The [proof page](../explanations/subarray-longest-proof.md) turns these claims into an invariant. The [contract page](../explanations/subarray-longest-contract.md) fixes the input rules. The [comparison](../comparisons/subarray-longest-versus-window.md) sets the walk next to a loop over all runs. The [worked ledger](../worked-examples/subarray-longest-ledger.md) follows the sample step by step. The [practice set](../problem-sets/subarray-longest-practice.md) lists three problems, and the solutions are [2389](../solutions/limited-sum-2389.md), [1124](../solutions/well-performing-1124.md) and [2488](../solutions/median-k-2488.md). The reusable pattern is [Prefix Sum + First Occurrence Map](../../patterns/prefix-sum-first-occurrence.md).
