# Prefix minimum versus prefix frequency

## Shared boundary equation

Both methods begin with sum(left,right)=P[right]-P[left]. Both scan ending boundaries from left to right. Both must use an earlier boundary, not the current one. Both can handle signed input because cancellation does not require monotone prefix values.

What differs is the question asked about earlier prefixes. A maximum-sum range wants the smallest eligible earlier prefix. A target-sum count wants every earlier prefix equal to current-target. One retained minimum cannot answer that frequency question, while a frequency alone does not identify the best maximum range with its tie policy.

![Diagram: prefix minimum vs frequency](diagrams/prefix-minimum-vs-frequency.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Same prefix equation; choose the requested output"] --> B["Greatest sum: smallest earlier prefix"]
 B --> C["Retain one minimum and tie-selected position"]
 C --> D["Exact target count: match current - target"]
 D --> E["Retain frequency of every equal prefix"]
 E --> F["Longest exact target: earliest matching position"]
 F --> G["Different position policy; later source work"]
```

</details>

[Editable diagram source](diagrams/prefix-minimum-vs-frequency.mmd).

## What the output requires

For a maximum, smaller earlier prefixes dominate larger ones for every future current prefix. If x<y, then current-x>current-y. The earlier maximum-subarray guide therefore retains the smallest value and its tie-selected boundary. The state compresses all earlier choices by an ordering argument.

For an exact target count, there is no such domination. A prefix larger than another can be exactly the one a future endpoint needs. Equal values at different boundaries each contribute separately. The state groups equality while preserving multiplicity, using a frequency map rather than an extremum.

For longest length at an exact target, earlier position matters once the needed value is known. That version retains the first occurrence, not the number of occurrences. It belongs to the next original source row. This comparison explains why its summary will differ without claiming that later row complete.

## Same example, different answers

On `[1,-1,0]`, maximum nonempty sum is one. The earlier maximum helper's tie rules select `[0,1)`, since it has the earliest start and then earliest end among equal maximum sums. For exact target zero, the answer is three ranges: `[0,2)`, `[0,3)` and `[2,3)`.

At the last boundary, prefix zero has been seen at boundaries zero and two. The maximum method needs the smallest earlier prefix, with its tie policy. The count method needs the frequency of zero, which is two at that moment. Storing one boundary instead of the frequency would lose one new answer.

On `[0,0,0]`, a maximum has sum zero and its chosen range can be one singleton under the stated tie rule. Target-zero counting returns six. These outputs cannot be recovered from one another by renaming the same accumulator.

## Preconditions and initialization

Both generic methods reject null and leave input unchanged. The maximum helper requires nonempty input because it returns an actual nonempty winning range. The target-count helper permits empty input and returns zero. The separate contracts are visible instead of inheriting initialization mechanically.

The maximum prefix scan queries its best candidate against the smallest strictly earlier prefix before admitting the current prefix as a new minimum. The frequency scan queries needed earlier values before inserting the current boundary. At target zero, inserting too early counts an empty range. An initial zero prefix is required in both derivations to represent starts at index zero, but it is not itself an answer.

Neither signed algorithm requires sorting or positive values. The nonnegative window contrast has stronger domain assumptions. A fixed-size window is a separate case that can work with signed values because its removal rule comes from length, not sum monotonicity.

## Time and storage

The minimum-prefix maximum scan takes deterministic Theta(n) time and O(1) peak state, with a constant-sized range result. It retains one extreme and a boundary, not every prefix. The frequency scan takes expected Theta(n) time under the HashMap dispersion assumption and O(n) peak auxiliary storage. It returns one long count.

A copied prefix table plus all boundary pairs is Theta(n^2) time and Theta(n) extra storage. Running sums also take Theta(n^2) but only O(1) own state. They are correct baselines for these respective goals, not equivalent resource costs just because each uses a sum.

For binary counts, dense prefix frequencies give deterministic Theta(n) time and Theta(n) memory. An at-most difference gives Theta(n) time and O(1) extra state after validating the binary domain. That different decomposition does not replace the signed frequency-map solution.

## A decision that starts with the question

Ask whether a range must be contiguous. If not, prefix-boundary subtraction may no longer describe the desired object. Then ask what must be returned. A greatest sum suggests an extremum summary. An exact count suggests a matching-value frequency. Existence suggests membership. Longest or shortest length suggests a position policy.

Only after this choice should I inspect input conditions for a faster or smaller representation. Binary prefixes fit dense indices. Nonnegative sums justify certain windows. Signed inputs need no monotonicity for prefix cancellation. The data domain changes which implementation is valid; it must not silently change the question.

## Failure cases

Using a prefix minimum for target counting loses nonminimum prefixes and repeated occurrences. Using one map position for total count loses multiplicity. Using frequency as if it were the earliest position cannot produce a longest length. Resetting a negative prefix confuses a global boundary total with Kadane's ending-here state.

Using a nonnegative window on `[3,-2]`, target one, can remove start zero when the sum first exceeds one, even though the later signed extension is valid. Counting only one equality per endpoint fails on zero-filled input even without negatives. These are distinct failure modes, so one counterexample should not be used as a proof for both.

## Practices and revision

[Maximum Subarray](../problem-sets/maximum-subarray.md) practices the greatest-sum objective. [Subarray Sum Equals K](../problem-sets/subarray-sum-equals-k.md) practices exact signed counting. [Binary Subarrays With Sum](../problem-sets/binary-subarrays-with-sum.md) shows how a restricted domain permits dense storage and a separately proved window difference.

Before coding, state the equation, the output and the smallest summary that preserves every needed earlier boundary. Then give one example where the alternative summary loses information. A useful explanation says why a state can be discarded, not merely which pattern name to use.

Return to [Prefix Sum](../patterns/prefix-sum.md), [prefix-frequency map](../patterns/prefix-sum-frequency-map.md), [Maximum Subarray Sum](../04-arrays/notes/12-maximum-subarray-sum.md), [Subarray Sum Equals K](../04-arrays/notes/13-subarray-sum-equals-k.md), [Arrays](../04-arrays/README.md) and [repository root](../README.md).
