# Common-elements practice

[Hashing](../README.md) | [Repository](../../README.md)

These problems all use intersection, but the state and output differ. I first identify what a set element represents, what makes it eligible, and whether I need values, counts or transformed choices. The routes below are alternatives, not consecutive stages of one algorithm.

![Diagram: common elements practice](../diagrams/common-elements-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Choose the output contract"]
 A ~~~ B["Route 349: unique values<br/>consume eligibility once"]
 B ~~~ C["Route 2657: prefix counts<br/>grow two membership sets"]
 C ~~~ D["Route 2306: valid name pairs<br/>subtract suffix overlap"]
 D ~~~ E["Independent practice routes<br/>not consecutive stages"]
```

</details>

[Editable source](../diagrams/common-elements-practice.mmd).

## Easy 349, unique common values

[Intersection of Two Arrays](https://leetcode.com/problems/intersection-of-two-arrays/) asks for common values once, in any order. Lengths are 1..1000 and values 0..1000. The HashSet pattern fits because only membership matters, not repeated quantities or original indices.

<details><summary>Hint 1, define the result</summary>

If 2 occurs twice on both sides, the answer still contains 2 once. A Boolean membership record is enough; a count map is unnecessary for this contract.

</details>

<details><summary>Hint 2, combine match and uniqueness</summary>

Store distinct values from one side. A successful removal while scanning the other side proves the value exists and has not been emitted earlier.

</details>

<details><summary>Hint 3, bound lookup storage</summary>

Store the shorter array and scan the longer. The output follows the scanned array, not necessarily the first argument. Return a detached primitive array. State expected hash time and separate output storage.

</details>

[Separate explanation and native source](../solutions/intersection-349.md). Contrast [4,4,4] with [4,4]: unique result [4], multiset result [4,4].

## Medium 2657, growing prefix intersections

[Find the Prefix Common Array of Two Arrays](https://leetcode.com/problems/find-the-prefix-common-array-of-two-arrays/) asks for intersection sizes after each paired arrival. Both arrays are permutations of 1..n with 1<=n<=50. That unique-per-side condition matters to the simple incremental update.

<details><summary>Hint 1, store the two processed prefixes</summary>

At index i, the answer is not the full-array intersection. Keep separate membership for the processed part of A and B and a running common count.

</details>

<details><summary>Hint 2, decide insertion order</summary>

Add A[i] and check B's old membership. Then add B[i] and check A's updated membership. Explain the case A[i]==B[i] before writing the loop.

</details>

<details><summary>Hint 3, use the permutation contract</summary>

Equal arrivals count once because the first check cannot see the new value in B yet. Different arrivals may each make a distinct value common. Without per-side uniqueness, this update needs insertion guards.

</details>

[Separate proof, dry run and native source](../solutions/prefix-common-2657.md). Rebuild prefix sets as an independent baseline, not as the optimized implementation.

## Hard 2306, intersection of suffix buckets

[Naming a Company](https://leetcode.com/problems/naming-a-company/) counts ordered idea pairs whose first-letter swap produces two new names. There are 2..50000 unique lowercase ideas of length 1..10. Group by first letter, then compare suffix sets.

<details><summary>Hint 1, transform the elements</summary>

The set elements are suffixes, not full ideas. A suffix present under both first letters makes a swap invalid because a resulting idea already exists.

</details>

<details><summary>Hint 2, remove forbidden choices</summary>

For two suffix sets A and B with common count c, eligible choices are |A|-c and |B|-c. Pick one eligible suffix from each side.

</details>

<details><summary>Hint 3, count both orders safely</summary>

Process unordered pairs of distinct initials. Add `2L * (|A|-c) * (|B|-c)`. Empty suffixes are valid. The result can exceed int, so promote before multiplying.

</details>

[Separate derivation, complexity and native source](../solutions/naming-company-2306.md). A title containing intersection is not enough to justify HashSet: the suffix-bucket derivation is what makes it fit here.

## Validation and revision

Official metadata, statements and Java starters were checked. Three ordinary native sources compile independently. Local oracles cover 24641 integer-array pairs, 15017 permutation pairs, 4096 idea subsets, extreme int values and a 50000 idea long-count case. Two complete clean Java 17 validations pass 1415 tests in 179 suites across 35 modules, zero failures/errors/skips. These are repository checks, not online accepted verdicts or personal achievements.

Before opening a solution, state what equality means, what each set stores, what order is promised, and which input assumptions prevent duplicate counting. Compare the [main lesson](../notes/15-find-common-elements.md), [consume-once pattern](../patterns/consume-common-membership.md), [rolling candidates](../comparisons/rolling-common-candidates.md), [set versus multiset](../comparisons/set-and-multiset-intersection.md) and [order/capacity costs](../comparisons/intersection-order-and-capacity.md).
