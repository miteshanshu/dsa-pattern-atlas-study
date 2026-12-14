# Practise threshold crossing before changing the objective

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Verified practice, ordered by the reasoning

Start with the core [ledger](../worked-examples/cover-threshold-ledger.md). Then use the three current official problems below. The two Medium problems transfer the validity state into counting and quota replacement; Hard 76 returns the minimum cover itself. No Easy filler is added.

Native implementations follow their official bounded domains, while the reusable core has a separate code-point contract. No online acceptance or personal solve history is claimed.

## Medium 1358, Number of Substrings Containing All Three Characters

[Official statement](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/) gives a string of a,b,c with length 3 through 50000. Count every substring containing all three at least once. This trains the geometry of valid starts after threshold-based shrinking, not minimum-length updates.

<details><summary>Hint 1, identify the monotone condition</summary>

Once a range has a,b,c, extending it keeps them. Missing one type cannot be repaired by removing a prefix.

</details>
<details><summary>Hint 2, interpret the stopping boundary</summary>

After removing left tokens while all three exist, left points just beyond every valid start for this right endpoint. Starts 0 through left-1 qualify.

</details>
<details><summary>Hint 3, add the correct output</summary>

Add left, not current window length and not one per best update. Maintain three counts and a formed-type counter. Each start is discarded only after a cover is seen.

</details>

The separate [solution](../solutions/cover-three-1358.md) proves why those earlier starts remain valid for later right endpoints and checks the official integer bound.

## Medium 1234, Replace the Substring for Balanced String

[Official statement](https://leetcode.com/problems/replace-the-substring-for-balanced-string/) uses only QWER, length divisible by four and at most 100000. Replace one contiguous substring by another of the same length to give every type n/4 occurrences. Return the minimum length or zero if already balanced.

<details><summary>Hint 1, inspect what cannot change</summary>

Characters outside the replaced range remain. Their count for any type must not exceed the final quota.

</details>
<details><summary>Hint 2, convert outside limits into an inside target</summary>

For each type, require the range to contain at least max(0,totalCount-quota) copies. Those are the excess copies that cannot stay outside.

</details>
<details><summary>Hint 3, prove sufficient space remains</summary>

When all outside counts are at most quota, their deficits from quota sum exactly to the replaced length. Fill those slots with the deficit copies. Find the shortest range covering all excess requirements.

</details>

The separate [solution](../solutions/cover-balanced-1234.md) includes the already-balanced empty-replacement case and a direct outside-count oracle.

## Hard 76, Minimum Window Substring

[Official statement](https://leetcode.com/problems/minimum-window-substring/) requires all target copies, upper/lowercase English letters, source/target lengths 1 through 100000, unique answer. Return a substring, empty if absent. This trains the exact source-mapped validity counter.

<details><summary>Hint 1, multiplicity is necessary</summary>

A target AABC needs two A copies. A set of target types cannot express it. Keep each target count and one scalar counting fully satisfied types.

</details>
<details><summary>Hint 2, cross the threshold only once</summary>

On addition, increase formed only when the new count equals need. Before removal, decrease formed only when the old count equals need.

</details>
<details><summary>Hint 3, retain the last valid candidate</summary>

While covered, record the range before removing left. Stop only once a necessary copy leaves. Store indices and take one final substring rather than copying every candidate.

</details>

The separate [solution](../solutions/cover-minimum-76.md) has the complete standalone Java class and exact official signature.

## Revision and limits

Explain which question asks for a string, which for a count and which for a length. Show how the required target is given in 76, fixed to one copy per type in 1358, and derived from global excess in 1234. All use at-least coverage but record different answers. None completes later odd-count, sum-window or replacement source occurrences merely because a related practice solution exists.

## Visual explanation

![Diagram: Practise threshold crossing before changing the objective](../diagrams/cover-counter-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Understand required copies] --> B[1358 count valid starts]
 B --> C[1234 derive excess target]
 C --> D[76 return shortest substring]
 D --> E[Compare result types]
 E --> F[Keep later source rows unfinished]
```

</details>

[Diagram source](../diagrams/cover-counter-practice.mmd) | [Sliding Window](../README.md) | [Repository root](../../README.md)
