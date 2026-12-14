# Practice for sorted-source merging

[Sorting chapter](../README.md) · [Repository root](../../README.md)

These are real related contracts, not three names for the same array method. Official statements and Java signatures were checked. Each solution is original and has native standalone code plus a Maven adapter. Local testing is not an online accepted submission.

![Diagram: multiway-practice](../diagrams/multiway-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Separate practice contracts"]
 space
 B["Easy 88<br/>Two valid array prefixes<br/>Fill destination backwards"]
 space
 C["Medium 373<br/>Implicit sorted pair-sum rows<br/>Return a requested prefix"]
 space
 D["Hard 23<br/>Sorted linked-list heads<br/>Copy nodes, preserve input links"]
```

</details>

## Easy 88 Merge Sorted Array

[Official problem](https://leetcode.com/problems/merge-sorted-array/). nums1 has capacity m+n, but only its first m values are valid. nums2 contains nvalid values. Both prefixes are sorted. Modify nums1 in place and return void. Official bounds allow m=0 or n=0, with at least one total value and at most 200 total. Values can be negative.

This practises two-way merging and safe write direction. A heap would add overhead to a two-cursor contract.

Hint 1. Where is unused capacity? At the end of nums1.

Hint 2. Select the larger remaining value, not the smaller one.

Hint 3. Fill backwards. Once nums2 is exhausted, remaining nums1 values are already in place.

[Separate solution and dry run](../../solutions/multiway-backward-88.md).

## Medium 373 Find K Pairs with Smallest Sums

[Official problem](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/). Both arrays are non-decreasing. Return kvalue pairs with smallest sums, keeping duplicate occurrences. The official arrays are nonempty, each length at most 100000; requested k is at most 10000 and no larger than the pair count. Values lie between minus 10^9 and 10^9. Use long for keys so the implementation is safe over the full signed-int test domain too.

This practises a heap over implicit sorted rows. Fixing i makes nums1[i]+nums2[j] non-decreasing as j grows.

Hint 1. Do not materialise the entire product.

Hint 2. Each i contributes one row of pair sums. Store its current j.

Hint 3. Seed only min(k,nums1.length) rows. At most k outputs are needed, and every omitted row has at least kearlier row heads no larger than its own minimum.

[Separate solution and proof](../../solutions/multiway-pairs-373.md).

## Hard 23 Merge k Sorted Lists

[Official problem](https://leetcode.com/problems/merge-k-sorted-lists/). lists may be empty and individual heads may be null. Each list is sorted. The official total node count is at most 10000, source count at most 10000 and values between minus 10000 and 10000. Return the head of one sorted list.

This practises one-head-per-source without array indexing. The solution here copies output nodes. It keeps input links unchanged and spends O(N) result nodes. This is intentionally different from an in-place relinking variant elsewhere in the repository.

Hint 1. A non-null head is the smallest remaining node in its list.

Hint 2. Store its source index for a deterministic equal-value policy.

Hint 3. Emit a new result node and offer the removed node's successor. Cyclic sources are outside the contract.

[Separate solution and ownership notes](../../solutions/multiway-list-copy-23.md).

## Revision and test plan

For 88, test zero valid values in nums1, empty nums2, equal values and prefixes containing negative numbers. For 373, test duplicate pairs, requested count one, count equal to the product, unequal source lengths and extreme signed values. For 23, test null heads, all-empty input, equal nodes, copying ownership and shared acyclic input tails.

The [native JUnit tests](../src/test/java/atlas/sorting/MultiwayNativeTest.java) use 8000 seeded cases per problem. The [main note](../notes/13-merge-k-sorted-arrays.md) explains the broader checked ragged-row API and its separate complexity.
