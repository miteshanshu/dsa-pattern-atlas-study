# Practice exact counts without confusing their statistics

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Verified route

These free official statements, every example, bounds and Java starters were checked on 28 November 2026. There is no natural Easy direct match in this selected set; an unrelated Easy problem is not added to fill a label. No online verdict or personal solve history is claimed. Implementations and explanations are original.

### Medium: odd occurrences

[1248. Count Number of Nice Subarrays](https://leetcode.com/problems/count-number-of-nice-subarrays/) counts exactly K odd occurrences. Read the hints below before the [odd-budget solution](../solutions/odd-subarrays-1248.md).

### Medium: binary weight

[930. Binary Subarrays With Sum](https://leetcode.com/problems/binary-subarrays-with-sum/) counts exact binary sum, including zero goal. Use the [binary cumulative-sum solution](../solutions/binary-sum-930.md) after the hints.

### Hard: distinct types

[992. Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/) counts exactly K different types. Compare the [redundant-prefix alternate](../solutions/redundant-prefix-992.md) after solving it.

1248 has n at most 50,000, values 1 through 100,000 and positive K at most n. 930 has n at most 30,000, binary values and goal zero through n. 992 has n at most 20,000, values and K in 1 through n. Each judge answer fits int from its n(n+1)/2 bound; implementations still accumulate in long and use checked conversion. Natives follow official input assumptions, not the reusable core's validation extensions.

## 1248 hints

<details>
<summary>Hint 1: what repeats?</summary>

Two equal odd values count as two odd occurrences. A frequency-map support size would measure the wrong property.

</details>

<details>
<summary>Hint 2: find a nested family</summary>

Count ranges with at most K odd elements, then remove those with at most K-1. Even elements contribute zero and may extend many valid ranges.

</details>

<details>
<summary>Hint 3: repair and count</summary>

Add the incoming parity bit. While the odd count exceeds the limit, subtract outgoing parity bits. Add the number of valid suffix starts. A negative private limit contributes zero.

</details>

## 930 hints

<details>
<summary>Hint 1: use the domain</summary>

A binary value is nonnegative. Removing a prefix cannot increase the sum. This is not true for arbitrary signed input.

</details>

<details>
<summary>Hint 2: do not throw away zeros</summary>

At-most-zero includes every all-zero nonempty range. It is not always zero. Only a negative threshold immediately returns zero.

</details>

<details>
<summary>Hint 3: isolate equality</summary>

Use atMost(goal)-atMost(goal-1). Repair while sum is greater than the threshold, then add right-left+1. On five zeros and goal zero, contributions are 1, 2, 3, 4, 5.

</details>

## 992 hints

<details>
<summary>Hint 1: compare earlier variants</summary>

The earlier [two-frontier solution](../solutions/unique-exact-992.md) and [two-pass solution](../solutions/distinct-budget-two-pass-992.md) remain unchanged. This alternate uses one map and counts removable leading copies.

</details>

<details>
<summary>Hint 2: strip redundant copies</summary>

When the leftmost value has more than one copy, moving left loses no type. Count how many such leading starts were removed, rather than forgetting them.

</details>

<details>
<summary>Hint 3: reset after an excess type</summary>

After earlier duplicate stripping, the leftmost value has one copy. If a new type makes K+1, remove that singleton, advance left and reset the redundant count. Strip new redundant copies. With K types, add redundant+1.

</details>

## Checks before reading solutions

Trace [1, 1, 2, 1, 1] with odd target three, [0, 0, 0] with sum zero, and [1, 2, 1, 2, 3] with distinct target two. The first two count occurrences or additive weight, not distinct support. All three share a count partition, but their maintained state differs. These exercises do not complete later exact-sum source rows. Return to the [comparison](../comparisons/exact-distinct-counting-choices.md) for failure conditions.

## Visual explanation

![Diagram: Practice exact counts without confusing their statistics](../diagrams/exact-distinct-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the exact statistic"] --> B["1248: odd occurrences"]
 B --> C["Scalar odd budget, repeated values count twice"]
 C --> D["930: binary sum"]
 D --> E["Nonnegative weights, retain all-zero ranges"]
 E --> F["992: distinct types"]
 F --> G["Frequency support and redundant prefix"]
 G --> H["All outputs count positional ranges"]
```

</details>
