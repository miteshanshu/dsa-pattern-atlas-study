# Practice the remembered fact before changing the window

[Chapter](../README.md) | [Repository](../../README.md)

These three current official problems ask different questions. Their statements, examples, constraints, difficulties and Java starters were retrieved on 28 November 2026. All three were seen earlier elsewhere in this repository. This occurrence adds original alternate implementations and new teaching; it does not overwrite earlier solutions or imply a new personal solve. No online acceptance is claimed.

- Medium [3, Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) is the direct uniqueness task.
- Easy [219, Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/) changes the question to whether equal values have distinct nearby indices.
- Hard [992, Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/) allows repeats and counts exactly-K distinct ranges. It is a contrast, not completion of source row 10.10.

<details>
<summary>Hint 1, name the geometry</summary>

A substring is contiguous. A subsequence can skip positions. For 3, state which ending-here candidate is longest after repair before thinking about a global best.

</details>

<details>
<summary>Hint 2, repair live uniqueness</summary>

If [9, 4, 6] receives 4, removing only 9 is not enough. Keep expiring until the old 4 leaves. Then add the incoming 4 and record a candidate.

</details>

<details>
<summary>Hint 3, keep earlier constraints</summary>

In abba, the second b forces left 2. The last a was at 0, so its new bound is only 1. Combine bounds with a maximum rather than undoing the old one.

</details>

<details>
<summary>Hint 4, distance needs a position</summary>

For 219, the nearest previous equal value is the only one that can give the smallest distance to the current index. If even that distance exceeds K, all earlier equal values are farther away.

</details>

<details>
<summary>Hint 5, exactly K permits duplicates</summary>

A set cannot correctly decrement an outgoing repeated value. Use positive frequencies. At the same right endpoint, compare earliest valid starts for at most K and at most K-1 distinct keys.

</details>

<details>
<summary>Hint 6, count starts rather than one range</summary>

The starts accepted by at most K but not at most K-1 form [leftK, leftFewer). Add its width. For K=1, the at-most-zero window becomes empty after every read, which is a valid boundary state.

</details>

Read the separate [3 solution](../solutions/unique-direct-3.md), [219 solution](../solutions/unique-nearby-219.md) and [992 solution](../solutions/unique-exact-992.md) after trying the hints. Each includes a complete native class and exact packaged test adapter. The source ledger will be installed during registration and is explicitly pending in this isolated draft.


## Visual explanation

![Diagram: Practice the remembered fact before changing the window](../diagrams/unique-substring-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Medium 3 forbids repeated units] --> B[Keep exact live set]
 B --> C[Easy 219 asks about nearest equal distance]
 C --> D[Keep last equal index]
 D --> E[Hard 992 allows repeated values]
 E --> F[Keep two positive-frequency windows]

```

</details>

[Editable diagram source](../diagrams/unique-substring-practice.mmd).
