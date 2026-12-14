# Partition practice, match the certificate to the next step

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Choose the required output first

Current official statements, examples, constraints, difficulties and Java starters were checked. These native classes compile separately. Local tests are not online accepted verdicts.


### Easy: 905 Sort Array By Parity

[Official problem](https://leetcode.com/problems/sort-array-by-parity/). Binary even-prefix/odd-suffix grouping. [Separate parity solution](../solutions/parity-binary-905.md).

### Medium: 215 Kth Largest Element in an Array

[Official problem](https://leetcode.com/problems/kth-largest-element-in-an-array/). Split preserves one occurrence rank. [Separate Hoare selection solution](../solutions/hoare-select-215.md).

### Hard: 41 First Missing Positive

[Official problem](https://leetcode.com/problems/first-missing-positive/). Filter signs, then encode presence. [Separate positive-prefix solution](../solutions/positive-prefix-mark-41.md).

Prerequisites are [binary range ownership](../patterns/selected-predicate-boundary.md), [split progress](../patterns/hoare-split-progress.md) and integer indexing. Difficulty is metadata, not a guarantee of learning effort. The Hard problem needs a second invariant after partitioning.

## 905, only categories matter

Official length is 1 to 5000, values 0 to 5000. Return any valid arrangement, not necessarily the displayed example. Same-reference output is our implementation choice, not a requirement imposed on every accepted answer.

<details><summary>Hint 1, identify the certificate</summary>

Every even must precede every odd. Neither group's internal order is required.

</details>

<details><summary>Hint 2, settle one occurrence</summary>

Keep an even prefix and odd suffix around an unknown interval. An odd left item belongs at the right border.

</details>

<details><summary>Hint 3, own the replacement</summary>

After exchanging with the last unknown, decrease right only. Recheck the incoming item. Return the same array when the unknown interval empties. Read the [full solution](../solutions/parity-binary-905.md).

</details>

## 215, count duplicate occurrences

Official length is at most 100000, 1<=k<=length, keys -10000 to 10000. It asks for kth largest, not kth distinct. Convert to absolute ascending target length-k. The question asks whether sorting can be avoided.

<details><summary>Hint 1, avoid fully sorting</summary>

After cross-ordering two groups, the target belongs to one side. Internal order in the other side is irrelevant.

</details>

<details><summary>Hint 2, ask what cut means</summary>

Hoare returns a border, not a final pivot rank. Keep [from,cut) or [cut,to), retaining cut on the right.

</details>

<details><summary>Hint 3, progress and cost</summary>

Move a sampled occurrence to the first position before splitting. Stop scans on equality and advance before retesting. Expected time under uniform sampling is linear, worst case quadratic. Read [selection](../solutions/hoare-select-215.md).

</details>

## 41, grouping is preparation

Official length is 1 to 100000 and keys span signed ints. Required time is O(n), auxiliary space O(1). The earlier [home-index native solution](../../08-hashing/native/set-missing-41/Solution.java) remains unchanged. This is a separate positive-prefix/sign-marking approach.

<details><summary>Hint 1, filter irrelevant values</summary>

Only positives can fill a positive-presence question. Move them into a prefix of length m. Their order does not matter.

</details>

<details><summary>Hint 2, bound the answer</summary>

m occurrences cannot fill all m+1 candidates from 1 through m+1. Candidate v<=m maps to prefix cell v-1.

</details>

<details><summary>Hint 3, preserve value magnitudes</summary>

Negate a candidate's marker only if still positive. Scan by magnitude because earlier marks may negate cells. Initially the prefix excludes zero and MIN_VALUE, making this magnitude safe. First unmarked cell yields the answer; otherwise return m+1. Read [full marking proof](../solutions/positive-prefix-mark-41.md).

</details>

## Revision and local evidence

Why can one position be tested repeatedly but total classification remain linear? When can cut equal the exclusive end? Why is cut+1 wrong after Hoare? What duplicate family makes strict-less pivot-final unbalanced? Why must MIN_VALUE be excluded before sign recovery?

The [application tests](../src/test/java/atlas/twopointers/PartitionApplicationsTest.java) run all official examples, exhaustive missing-value inputs from a seven-key domain including int extremes, seeded rank tests and large duplicate/presence arrays. Native executions have separate oracles. None claims an online submission. Return to the [main lesson](../notes/15-partition-array.md).

![Diagram: partition contract practice](../diagrams/partition-contract-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the output contract"] --> B["905: category certificate<br/>one binary partition"]
 A --> C["215: rank certificate<br/>repeat split, keep ONE side"]
 A --> D["41: presence certificate<br/>positive filter THEN marking"]
 B ~~~ C
 C ~~~ D
 D --> E["Only 41 has successive phases here<br/>Filtering alone cannot find the gap"]
```

</details>

[Editable diagram](../diagrams/partition-contract-practice.mmd) | [SVG](../diagrams/partition-contract-practice.svg)
