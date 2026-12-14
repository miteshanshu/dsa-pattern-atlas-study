# Consecutive sequence practice

[Hashing](../README.md) | [Main note](../notes/10-longest-consecutive-sequence.md) | [Repository](../../README.md)

![Diagram: Consecutive sequence practice](../diagrams/consecutive-sequence-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the actual contract"] --> B["Easy 594: exactly spread one<br/>Two present keys, add counts"]
 C["Medium 128: longest distinct run<br/>Expand only unique starts"]
 D["Hard 352: state persists<br/>Merge touching intervals"]
 B ~~~ C
 C ~~~ D
```

</details>

These problems share neighboring values but do not ask for the same result. Current official statements, difficulty labels, constraints and Java starters were checked on 26 November 2026. Native code is compiled and tested locally. No online acceptance or personal solve history is claimed.

## Easy: 594, Longest Harmonious Subsequence

[Official problem](https://leetcode.com/problems/longest-harmonious-subsequence/) | [Original explanation](../solutions/harmonious-594.md) | [Native Java](../native/harmonious-594/Solution.java)

The maximum minus minimum must be exactly one. All occurrences chosen from those two values can contribute. Official constraints have 1..20000 elements with values from -10^9 through 10^9. This practises frequency counting over neighboring keys, not distinct start expansion.

Hint 1: test an all-equal array. Its answer is zero, not its length. Hint 2: a valid answer uses two values x and x+1, both present. Hint 3: add their frequencies and maximize over distinct x. Do not add the same value to itself when the neighbor is absent.

For `[1,3,2,2,5,2,3,7]`, counts 2=3 and 3=2 give answer 5. A set would remember only two keys and lose the multiplicity. The original solution supports all signed ints with a MAX guard, although that wider domain is not required by the official statement.

## Medium: 128, Longest Consecutive Sequence

[Official problem](https://leetcode.com/problems/longest-consecutive-sequence/) | [Existing original solution](../solutions/set-consecutive-128.md) | [Unchanged native Java](../native/set-consecutive-128/Solution.java)

Find the longest distinct-value consecutive run in an unsorted array. The statement requires O(n) time. It permits an empty array, length at most 100000 and values from -10^9 through 10^9. Current official examples return 4,9,3. The earlier practice implementation is reused unchanged rather than duplicated.

Hint 1: positions are irrelevant but gaps in value matter. Hint 2: put distinct values in a membership set and ask which have no predecessor. Hint 3: iterate the set, expand only from those starts, and guard both signed boundaries for the wider library contract. Explain the hash assumptions behind the expected-linear implementation rather than promising adversarial worst-case constant lookups.

A duplicate minimum is the counterexample to a source-array outer loop. A second interior start is the counterexample to expanding from every distinct value. The [main note](../notes/10-longest-consecutive-sequence.md) proves why the corrected scan measures each run once.

## Hard: 352, Data Stream as Disjoint Intervals

[Official problem](https://leetcode.com/problems/data-stream-as-disjoint-intervals/) | [Original explanation](../solutions/disjoint-stream-352.md) | [Native Java](../native/disjoint-stream-352/SummaryRanges.java)

Implement stateful SummaryRanges with a public constructor, addNum(int value) and getIntervals(). Output must be sorted maximal disjoint intervals. Values are 0..10000. There are at most 30000 total method calls and at most 100 getIntervals calls. Preserve that native multi-call shape; a single batch Solution method would not match the judge contract.

Hint 1: a new value can touch only its nearest left and right intervals. Hint 2: detect a duplicate inside the left interval before creating anything. Hint 3: distinguish isolated insertion, left extension, right extension and a bridge that merges two intervals. Return detached rows so editing an old snapshot does not corrupt future results.

After 1,3,7,2,6, output is `[[1,3],[6,7]]`. The original implementation uses a TreeMap and keeps only intervals, fitting the follow-up about many merges and few remaining intervals. A Boolean universe scan is the independent oracle and a valid bounded-domain alternative, not the same cost model.

## A deliberate practice order

Use 594 to test whether duplicates matter. Then solve 128 with a complete ownership proof. Finally use 352 to distinguish a batch calculation from an incremental data structure. The difficulty labels come from the current platform; they are not a claim that the local explanation follows one difficulty order for every learner.

For revision, state each output before naming a collection: count occurrences of two neighboring keys, longest length of a distinct run, or sorted intervals after updates. The [decision comparison](../comparisons/consecutive-values-counts-and-streams.md) and [pattern guide](../patterns/sequence-start-detection.md) make that distinction explicit. Reusing these problems does not mark later standalone source rows complete.
