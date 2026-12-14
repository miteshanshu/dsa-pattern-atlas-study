# Radix and Stable Digit Practice

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

## Solve the requested relation

All native titles, difficulty labels, free status, constraints and Java starters were read from the official statements and current native metadata on November 25, 2026. The three original standalone classes compile without repository dependencies. Independent local tests are evidence of local correctness checks, not an online submission or acceptance.

![Diagram: radix-stable-digits-practice](../07-sorting-algorithms/diagrams/radix-stable-digits-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Easy 1051: sorted reference positions"] --> B["Medium 2191: mapped key and original payload"]
 B --> C["Hard 493: prior arrivals and rank counts"]
 C --> D["493 total time: O(n log n), not radix alone"]
 D --- E["Optional separate exercise 164: adjacent gaps, Medium"]
```

</details>

## Easy 1051 Height Checker

[Statement](https://leetcode.com/problems/height-checker/). Length 1..100, heights 1..100. Return the number of positions that differ from the nondecreasing arrangement. It does not ask for swaps or stable student identities.

Hint 1: preserve the current arrangement before deriving expected heights. Hint 2: a detached stable index order can give the expected value at each position without mutating input. Hint 3: count `heights[i] != heights[order[i]]`. Radix supplies an ordered reference, but full counting over 1..100 is simpler and should be considered in an interview.

[Separate solution](../solutions/radix-height-checker-1051.md) and [ordinary native Java](../07-sorting-algorithms/judge/radix-height-checker-1051/Solution.java). Three official examples and 12000 seeded native-domain cases are checked against an independent comparison-sorted copy.

## Medium 2191 Sort the Jumbled Numbers

[Statement](https://leetcode.com/problems/sort-the-jumbled-numbers/). The mapping is a permutation of digits 0..9. There are 1..30000 numbers, each 0<=value<1e9. Sort original numbers by their mapped numeric values, preserving input order for equal mapped values.

Hint 1: keep ordering keys separate from returned payloads. Hint 2: zero has one digit and leading mapped zeros do not add numeric magnitude. Hint 3: compute each mapped key, stably radix-sort original indices by those keys, then gather the untouched original numbers.

[Separate solution](../solutions/stable-mapped-radix-2191.md) and [ordinary native Java](../07-sorting-algorithms/judge/stable-mapped-radix-2191/Solution.java). Two official examples, 12000 seeded random permutations/numbers and the 30000-input boundary pass. The independent oracle maps strings left-to-right and comparison-sorts indices with explicit original-index tie breaking.

## Hard 493 Reverse Pairs

[Statement](https://leetcode.com/problems/reverse-pairs/). Length 1..50000, every signed int is allowed. Count i<j with nums[i]>2*nums[j]. This is not the usual strict inversion condition.

Hint 1: scan j in original order, so the state contains exactly earlier values. Hint 2: count earlier values <=2*nums[j], then subtract from j. Hint 3: radix-order a detached coordinate copy, binary-search an upper bound for the widened doubled threshold, query a one-based frequency tree, and only then insert the current value at its lower-bound coordinate.

[Separate solution](../solutions/radix-ranked-pairs-493.md) and [ordinary native Java](../07-sorting-algorithms/judge/radix-ranked-pairs-493/Solution.java). Two official examples, 15000 seeded full-width/tied arrays and 50000 equal negative values pass independent quadratic counting or a closed-form boundary expectation. Total time is O(n log n), not linear radix time.

## Optional Medium 164 Maximum Gap

[Statement](https://leetcode.com/problems/maximum-gap/). Current native difficulty is Medium. The statement requires linear time and linear extra space, with nonnegative values up to 1e9. A fixed-width radix sort followed by one adjacent-difference scan is a suitable extension. Fewer than two values return 0. This checkpoint does not include a separately claimed native implementation or verification for 164, and does not relabel it Hard based on older references.

## Explain before coding

For 1051 distinguish a mismatched position from a swap. For 2191 show why 338 and 38 can tie after mapping and why the output remains original numbers. For 493 demonstrate why negative equal values can form valid pairs and why doubling in int fails at signed extremes. Derive each whole solution's time and storage rather than assigning the preprocessing cost to every later step.

Return to [Radix Sort](../07-sorting-algorithms/notes/08-radix-sort.md) or [the pattern](../patterns/stable-digit-composition.md). No personal solving history or online acceptance is claimed.
