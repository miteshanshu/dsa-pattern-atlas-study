# Count Zero-Sum Subarrays

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one array

Take the array `1 -1 2 -2 3`. Which runs of neighbouring values add to 0? `1 -1` does. `2 -2` does. And `1 -1 2 -2` does: the sum climbs to 2 in the middle and comes back to 0, which only negative values allow. The count is 3.

Two lessons ago, [Subarray Sum Equals K](06-subarray-sum-equals-k.md) counted runs with any target `k`. This row fixes the target at 0, the case the PDF singles out, and the walk shortens by one step: a run sums to 0 exactly when its two boundaries carry the same prefix, so the lookup is for the prefix itself, with nothing subtracted.

The PDF names the technique of this row Prefix Frequency HashMap. This lesson reads that name as keeping the prefix sum of the walk so far, and a map from each prefix value to how many times it appeared.

## What the task asks

I get an array, and I need the number of non-empty runs whose sum is 0. Negative values and zeros are allowed, so a window with two edges is out.

## The one idea

A run from `i` to `j` sums to `pre[j] - pre[i]`, so it sums to 0 exactly when `pre[i] = pre[j]`. For a fixed end `j`, every earlier boundary with the same prefix closes one run. So the map stores, for each prefix value, how often it appeared, never a position. Seed it with prefix 0 seen once, walk the values, add the stored count of the current prefix, then record the prefix.

![Diagram: Count Zero-Sum Subarrays](../diagrams/08-count-zero-sum-subarrays.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Map: prefix 0 seen once"] --> B
 B["Add the next value to the prefix"] --> C
 C["Each earlier equal prefix closes one run"] --> D
 D["Then record the prefix count"]
```

</details>

[Editable diagram](../diagrams/08-count-zero-sum-subarrays.mmd).

The code is the class [ZeroSumSubarrays](../src/main/java/atlas/zerosum/ZeroSumSubarrays.java). Its `countZeroSum` is the frequency walk with `long` prefixes and a `long` count. `goodPairs` counts pairs of equal values for problem 1512. `countBadPairs` counts pairs with the derived key `nums[i] - i` for problem 2364 and subtracts from all pairs. `countPaths` runs the same prefix walk on the paths of a tree for problem 437, and removes each record on the way back.

## Four uses

The first use is the row itself. For `1 -1 2 -2 3` the prefixes are `0 1 0 2 0 3`. The prefix 0 appears three times, and three pairs of boundaries give the three runs. The [ledger](../worked-examples/zero-sum-ledger.md) lists every step.

The second use drops the prefix sums. In problem 1512 a pair is good when two values are equal, so the key is the value itself. Each earlier equal value closes one new pair, and the frequency map counts them in one pass.

The third use moves the walk onto a tree. In problem 437 a path must go downwards, so the prefix sum runs along each root-to-node walk. A downward path sums to the target exactly when an ancestor boundary has the prefix minus the target. The map is seeded with 0 once, updated on the way in, and cleaned on the way back, so only ancestors count.

The fourth use changes the key. In problem 2364 a pair is good exactly when `nums[i] - i` matches, so the frequency map counts equal derived keys, and the bad pairs are all pairs minus the good ones.

## A trace of the sample

The printed run of the class is:

- `a=[1, -1, 2, -2, 3]`
- `zeros=3 oracle=3`
- `good=4 oracle=4`
- `bad=5 oracle=5`
- `paths=3 oracle=3`

## Cost

One pass with one map lookup per value, so O(n) expected time and O(n) space. The tree walk of problem 437 is one visit per node with O(h) map entries on the current walk. The [comparison page](../comparisons/zero-sum-versus-window.md) sets the walk against a loop over all runs.

## Mistakes worth naming

- Recording the prefix before counting it. The current boundary would match itself and count an empty run.
- Forgetting the empty prefix 0 seen once. A run that starts at the first value needs it.
- Storing a position when the question asks for a count. The two lessons before this one store positions; a count only needs how often.
- Using a window with two edges on negative values. The sum does not move in one direction when an edge moves.
- Using `int` for the count. With n values the count can reach n * (n - 1) / 2.
- In problem 437, forgetting to remove the record on the way back. A leftover prefix lets a path start in a finished subtree, and that path does not go downwards.
- In problem 2364, counting bad pairs directly. The map counts equal keys, and equal keys are the good pairs; subtract.

## Recognizing it in a problem

The cues are a count of runs with an exact sum, values that may be negative or zero, and a question where every earlier boundary matters, not the earliest or the latest. If the longest run is asked, that is the previous lesson. If the target is general, that is the lesson before it. The same counting shape works for pairs of equal values, for paths on a tree, and for any derived key.

## Habits that keep it correct

Say in words whether the map keeps a count, a first position or a last position, and why that one. Write the empty array, a single zero, and all zeros first. Check the count against a loop over every run on random arrays with negative values and zeros. The tests in this lesson check 3000 random arrays with values from -3 to 3.

## Questions to answer before moving on

1. Why does each earlier equal prefix close exactly one run?
2. Why is the map seeded with prefix 0 seen once?
3. Why is the prefix recorded after the count, not before?
4. In problem 437, why is each record removed on the way back?
5. In problem 2364, why do equal keys `nums[i] - i` make a good pair?

## Where to go next

The [proof page](../explanations/zero-sum-proof.md) turns these claims into an invariant. The [contract page](../explanations/zero-sum-contract.md) fixes the input rules. The [comparison](../comparisons/zero-sum-versus-window.md) sets the walk next to a loop over all runs. The [worked ledger](../worked-examples/zero-sum-ledger.md) follows the sample step by step. The [practice set](../problem-sets/zero-sum-practice.md) lists three problems, and the solutions are [1512](../solutions/good-pairs-1512.md), [437](../solutions/path-sum-437.md) and [2364](../solutions/bad-pairs-2364.md). The reusable pattern is [Prefix Frequency HashMap](../../patterns/prefix-frequency-hashmap.md).
