# Practice the relation, not the loop header

![Diagram: sorted-pair-practice](../diagrams/sorted-pair-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[2824: strict occurrence count] --> B[Copy then sort and batch accepted rows]
 B ~~~ C
 C[167: one sorted witness] --> D[Retire impossible endpoints and return one-based positions]
 D ~~~ E
 E[1755: nearest subset sum] --> F[Enumerate independent halves and scan sorted sum lists]
```

</details>

[Editable source](../diagrams/sorted-pair-practice.mmd).

[Chapter](../README.md) | [Source note](../notes/03-pair-sum-in-sorted-array.md) | [Repository](../../README.md)

These are three different contracts around sorted pair search. Current complete official statements, native Java starters and difficulty metadata were checked on 27 November 2026. Every solution is original and locally tested. No online acceptance or personal solved claim is implied. Three examples for 167, two for 2824 and three for 1755 are included in the checks.

## Easy, Count Pairs Whose Sum is Less than Target

[LeetCode 2824](https://leetcode.com/problems/count-pairs-whose-sum-is-less-than-target/) counts all unordered index pairs with a strict inequality. The supplied order is arbitrary. Sorting a copied array preserves occurrence multiplicity without changing the caller's list. Its length limit of 50 also makes a quadratic baseline practical. Required concepts are sorting, occurrence pairs and batching a monotone row.

<details><summary>Hint 1, identify the output</summary>

The answer is a count, not original positions. A permutation preserves how many pairs satisfy a value-based sum test, even though the positions attached to a witness would change.

</details>
<details><summary>Hint 2, use the largest remaining partner</summary>

After sorting a protective copy, if the smallest remaining value plus the largest is already below target, every other partner of that smallest occurrence also qualifies.

</details>
<details><summary>Hint 3, charge one row</summary>

Add right-left and advance left. Otherwise retire right without adding. Equality belongs to the rejecting branch. Duplicates are separate occurrences and must not be skipped.

</details>

[Separate explanation and native solution](../solutions/count-below-2824.md).

## Medium, Two Sum II - Input Array Is Sorted

[LeetCode 167](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) promises sorted values and exactly one answer. It requires constant extra space and one-based positions in increasing order. Required concepts are distinct-position witnesses, sorted endpoint elimination and output index conversion. Do not sort or copy a promised sorted array unnecessarily.

<details><summary>Hint 1, keep both requirements visible</summary>

A legal witness uses two different positions. The answer uses one-based indices even though the Java array does not.

</details>
<details><summary>Hint 2, prove one failed endpoint impossible</summary>

If the endpoint sum is too small, no smaller remaining partner can rescue the left occurrence. If it is too large, no larger remaining partner can rescue the right occurrence.

</details>
<details><summary>Hint 3, stop only on equality</summary>

Use left<right. Return left+1 and right+1 at equality. One guaranteed answer is a statement constraint, not a reason to access past the array if a broader test has no answer.

</details>

[Separate explanation and native solution](../solutions/sorted-two-sum-167.md).

## Hard, Closest Subsequence Sum

[LeetCode 1755](https://leetcode.com/problems/closest-subsequence-sum/) has up to 40 arbitrary signed numbers. It asks for the minimum absolute error from a goal, and permits the empty subsequence. Required concepts are exhaustive subset representation, meet in the middle, sorting two independent sum lists and nearest-error endpoint dominance. The pair scan is a transfer after exponential preparation, not a linear-time solution in original n.

<details><summary>Hint 1, split choices without losing any</summary>

Every full subsequence chooses one subset from the first half and one subset from the second. Keep zero in both half-sum lists so either half can contribute nothing.

</details>
<details><summary>Hint 2, sort both sum lists</summary>

A left sum plus a right sum describes a rectangular pair domain. Start at the smallest left sum and largest right sum. These pointers index different arrays, so do not use the one-array left<right guard.

</details>
<details><summary>Hint 3, save the current error before retirement</summary>

Below goal, every smaller remaining right sum is no closer for this fixed left sum. Record the current absolute error, then advance left. Above goal, mirror the argument and decrease right. Exact equality is globally optimal. Sorting and enumeration remain in the complexity.

</details>

[Separate explanation and native solution](../solutions/closest-subsequence-1755.md).

## After implementation

Change strict inequality to inclusive and predict the equality branch. Explain why sorted counting may discard original positions but 167 cannot. Show a 1755 answer using the empty subsequence, then one using both halves. Explain the difference between index multiplicity and duplicate sum values in an optimization-only list. Earlier HashMap and generic convergence implementations remain unchanged, and later source rows are still planned.
