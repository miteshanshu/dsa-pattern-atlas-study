# Subarray Sum Equals K

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one target

Take the array `3 4 7 2 -3 1 4 2` and the target 7. Which runs of neighbouring values add to 7? `3 4` does. `7` alone does. `7 2 -3 1` does, and so does `1 4 2`. That is four runs. Some values are negative, so a run can grow and shrink again, and the two-edge window of the earlier chapter cannot be trusted here.

The same question appears in the Hashing chapter as [Subarray Sum Equals K](../../08-hashing/notes/07-subarray-sum-equals-k.md), where it is taught as counting earlier states in a map. This lesson looks at the same idea from the side of the prefix cells of this chapter, and then uses it for three other questions.

The PDF names the technique of this row Prefix Sum + HashMap. This lesson reads that name as keeping the prefix sum of the walk so far, and a map from each earlier prefix value to how many times it has appeared.

## What the task asks

I get an array and a target, and I need the number of non-empty runs whose sum is the target. Looking at every run costs O(n squared). The prefix cells turn a run into a difference of two cells, and the map finds the matching earlier cell without a second loop.

## The one idea

Let `pre[j]` be the sum of the first `j` values, with `pre[0] = 0`. The run from position `i` up to but not including `j` sums to `pre[j] - pre[i]`. It sums to the target `k` exactly when `pre[i] = pre[j] - k`.

So for each end `j`, the number of runs that end there is the number of earlier boundaries `i < j` whose prefix equals `pre[j] - k`. A map from prefix value to a count answers that in one lookup. Walk from the left with a running prefix, look up `prefix - k`, add the count found, and only then record the current prefix in the map. The map starts with `0` seen once, which is the empty prefix before the first value.

The order matters. If the current prefix were recorded before the lookup, a target of 0 would match the boundary with itself and count a run with no values.

![Diagram: Subarray Sum Equals K](../diagrams/06-subarray-sum-equals-k.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Map starts with prefix 0 seen once"] --> B
 B["Add the next value to the prefix"] --> C
 C["Look up prefix minus k, add its count"] --> D
 D["Record the prefix, then go on"]
```

</details>

[Editable diagram](../diagrams/06-subarray-sum-equals-k.mmd).

The code is the class [SubarraySumCounts](../src/main/java/atlas/subarraysum/SubarraySumCounts.java). Its `countWithSum` is the map walk with `long` values. `oddSumSubarrays` replaces the map by two counters, because only the parity of a prefix matters. `maxNonOverlapping` keeps a set that is cleared after each pick. `minTwoLengths` keeps the latest index of each prefix.

## Four uses

The first use is the count. For `3 4 7 2 -3 1 4 2` with the target 7 the prefixes are `0 3 7 14 16 13 14 18 20`. At the end of `3 4` the prefix is 7 and the map holds 0, so one run ends there. The ledger on [its own page](../worked-examples/subarray-sum-ledger.md) lists every step.

The second use is a map with only two keys. In problem 1524 a run has an odd sum exactly when its two prefixes have different parity. So the map is two counters, the even prefixes and the odd prefixes seen so far, with the empty prefix counted as even.

The third use is a choice among runs. In problem 1546 the runs must not overlap, and as many as possible are wanted. Taking a run as early as it ends can never hurt, so after each pick the set of earlier prefixes is cleared and the walk starts again from the current prefix.

The fourth use keeps a position instead of a count. In problem 1477 two runs that do not overlap are wanted with the fewest values in total. The map keeps the latest boundary for each prefix, which gives the shortest run that ends at the current position, and an array keeps the shortest run found within each prefix length.

## A trace of the sample

The printed run of the class is:

- `a=[3, 4, 7, 2, -3, 1, 4, 2]`
- `count7=4 oracle=4`
- `odd=4 oracle=4`
- `nonOverlap=2 oracle=2`
- `two=2 oracle=2`

## Cost

One pass with one map lookup and one update per value, so O(n) expected time. The space is O(n) for the map. The expected time depends on hashing, and the worst case of a map is worse. The [comparison page](../comparisons/subarray-sum-map-versus-window.md) sets this against a loop over all runs and against a window with two edges.

## Mistakes worth naming

- Starting with an empty map. Runs that begin at the first value need the empty prefix 0 in the map with a count of 1.
- Recording the prefix before the lookup. A target of 0 then counts a run with no values.
- Storing only whether a prefix was seen, when the question counts runs. Two earlier boundaries with the same prefix give two runs.
- Using a window with two edges when values can be negative. The sum does not move in one direction when an edge moves.
- Using `int` for the prefix or the count. A prefix of large values and a count near n squared over two both need `long`.
- Forgetting to clear the set after a pick in the non-overlapping question. An old prefix would let the next run reach back across the pick.

## Recognizing it in a problem

The cues are a count of contiguous runs with an exact sum, a target that may be negative or zero, and a question where an earlier boundary has to match a later one. If the values are all positive and the question is about a sum at most the target, a window with two edges is enough. If the question asks about every sum in a range of values, the map holds more than one lookup per step.

## Habits that keep it correct

Say in words which boundaries the map holds at the time of the lookup. Write the empty array, a single value equal to the target, and a target of 0 first. Check the count against a loop over every run on random arrays with negative values. The tests in this lesson check 3000 random arrays with values from -3 to 3.

## Questions to answer before moving on

1. Why does the map start with 0 seen once?
2. Why is the lookup done before the prefix is recorded?
3. Why does a window with two edges fail on negative values?
4. In problem 1524, why are two counters enough?
5. In problem 1546, why does clearing the set after a pick keep the picks apart?

## Where to go next

The [proof page](../explanations/subarray-sum-proof.md) turns these claims into an invariant. The [contract page](../explanations/subarray-sum-contract.md) fixes the input rules. The [comparison](../comparisons/subarray-sum-map-versus-window.md) sets the map next to a loop and a window. The [worked ledger](../worked-examples/subarray-sum-ledger.md) follows the sample step by step. The [practice set](../problem-sets/subarray-sum-practice.md) lists three problems, and the solutions are [1524](../solutions/odd-sum-1524.md), [1546](../solutions/non-overlapping-1546.md) and [1477](../solutions/two-windows-1477.md). The reusable pattern is [Prefix Sum + HashMap](../../patterns/prefix-sum-hashmap.md).
