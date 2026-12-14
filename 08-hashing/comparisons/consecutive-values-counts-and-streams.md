# Consecutive values, counts and online intervals

[Hashing](../README.md) | [Main note](../notes/10-longest-consecutive-sequence.md) | [Repository](../../README.md)

![Diagram: Consecutive values, counts and online intervals](../diagrams/consecutive-values-counts-and-streams.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose state from the output"] --> B["Batch distinct run length<br/>Set plus missing predecessor"]
 C["Neighboring values with duplicates<br/>Frequency map, not a set"]
 D["Online sorted interval snapshot<br/>Ordered interval map"]
 E["Position order matters<br/>Do not discard indices or order"]
 B ~~~ C
 C ~~~ D
 D ~~~ E
```

</details>

Several problems use neighboring integer values. That shared phrase does not decide the stored state. I first check whether the output needs positions, distinct values, multiplicity or a changing interval summary.

## Sorting a copy versus a batch membership set

Both methods ignore input order and can return the same longest distinct-value run. Sorting gives a visible ordered scan. Skip equal neighbors, extend on a difference of one, and reset at a gap. The current implementation clones the source, so callers do not lose their original order. Its time is O(n log n) and its auxiliary copy is O(n). Sorting the caller's array would be a different contract, not a free space improvement hidden inside the same method.

The membership version indexes d distinct values, skips every value with a predecessor, and expands only at starts. With well-dispersed bounded-cost hashing and ordinary fresh-set growth it takes expected O(n) time and O(d+1) storage. More explicitly, iteration and backing storage include capacity C. No unconditional worst-case linear hash-table promise is made.

Choose the set when linear expected batch time is required and membership storage fits. Choose the sorted-copy baseline for a simpler ordered proof, when sorting is already needed elsewhere, or as an independent cross-check. The two methods are alternatives. A diagram should not imply that sorting is a required stage before hashing.

## A set versus a frequency map

Input `[1,2,2,2,3]` has a longest distinct consecutive run of length three: values 1,2,3. A harmonious subsequence instead has spread exactly one. Choosing all 1 s and 2 s gives length four, as does choosing all 2 s and 3 s. Repeated occurrences matter there, so storing only `{1,2,3}` loses the correct length.

For 594, count every value and try each present neighbor pair x,x+1. Both sides must exist. An all-equal input has harmonious answer zero, even though its distinct consecutive-run answer is one. The frequency solution remains expected O(n) with standard hash assumptions, but its payload and correctness proof differ from the start-only set scan.

## A static maximum versus an online interval summary

128 returns one length for a supplied batch. 352 retains state across calls. After adding 1,3,7,2,6, its output is `[[1,3],[6,7]]`, sorted by interval start. A membership set can represent the seen values, but producing sorted maximal intervals after every query needs additional work.

A TreeMap from interval start to interval end retains only maximal disjoint intervals. Inserting a value needs at most the closest left interval and closest right interval. The insertion is isolated, extends left, extends right, bridges both, or is already covered. For r current intervals, insertion uses a fixed number of ordered-map operations, O(log(r+1)); returning all intervals costs O(r) time and returned storage. The map retains O(r) state. This fits the follow-up where many values merge into relatively few intervals.

There is also a bounded-domain baseline for the official 352 universe of 0..10000: mark a Boolean array, then scan the whole universe on getIntervals. Addition is O(1), retained storage O(U), and output construction O(U+r). That baseline is straightforward and serves as the independent oracle. The TreeMap pays logarithmic updates to avoid scanning empty universe positions on every output request. These are different tradeoffs, not an unsupported claim that one is always faster.

## Preserve the right order

A contiguous range is ordered by source position. An increasing subsequence is also constrained by source order. A consecutive-value component is ordered by mathematical value only. The input `[4,1,3,2]` has a consecutive-value run of four, but it does not contain an increasing length-four subsequence in its original order. Sorting would manufacture that order rather than solve the subsequence problem.

A sliding window also cannot recover the missing value-space ownership condition. Its moving endpoints refer to input positions. Only choose it when the requested output is a positional range and the maintained validity condition actually supports endpoint movement.

## Decision questions

Does input position matter? If yes, do not discard it. Do repetitions change the answer? If yes, keep counts or occurrences. Is the batch fixed, and does a missing predecessor uniquely identify every component? Then start detection is a candidate. Must sorted maximal intervals be returned after insertions? Maintain ordered components or account for repeated reconstruction work.

For each choice, state the key model, mutation policy, arithmetic boundaries and output cost. The [practice route](../problem-sets/consecutive-sequence-practice.md), [start pattern](../patterns/sequence-start-detection.md) and [worked example](../worked-examples/consecutive-start-ledger.md) apply those questions to real contracts. These comparisons do not complete separate later source rows for LIS, intervals or sliding windows.
