# Two-anchor scans or earlier pair frequencies

Both algorithms count the same original four-position selections. They avoid overlap in different ways. The sorted scan enforces first<second<left<right. The pair-prefix map stores only pairs whose second index is less than the current third. Neither needs a slow per-match overlap filter.

![Diagram: Two-anchor scans or earlier pair frequencies](../diagrams/two-anchor-scan-versus-pair-prefix.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need a total occurrence count"] --> B{"Can afford quadratic map entries?"}
 B -->|no| C["Sorted copy; two anchors; pair frontier"]
 B -->|yes| D["Original order; temporal pair-frequency map"]
 C --> E["General cubic scan; no pair storage"]
 D --> F["Expected quadratic hash work"]
 G["Need all unique value answers"] --> H["Use unique-output guide; do not substitute count"]
```

</details>

[Editable source](../diagrams/two-anchor-scan-versus-pair-prefix.mmd).

## Sorted scan

Two loops fix owners in a private sorted copy. The suffix frontier removes impossible rows or columns. Equality credits a run product or a choose count. It uses O(n) copied values, sorting workspace and count bits rather than O(n squared) pair entries. General pointer work is cubic. All-equal and impossible-bound shortcuts improve particular inputs but do not prove a better general bound.

Sorting is safe for total symmetric sum counts. It is unsafe for original-order constraints. If the caller needs original indices rather than a total, use an index-aware method instead of returning copy offsets.

## Earlier-pair frequencies

At current third, first add every pair ending at third-1. Older pairs remain. The map therefore contains exactly all first<second<third pairs, grouped by mathematical sum. For each fourth>third, query target-values [third]-values [fourth]. Its frequency is precisely the number of legal first/second choices. Every match is disjoint by construction. Every increasing quadruplet appears once, at its own third/fourth query.

The bucket frequency fits long because at most choose(n,2) pairs exist for a Java array. The final total uses BigInteger. Targets outside the four-int range return zero before complement subtraction. The method does not sort or change input.

There are O(n squared) insertions and queries. Expected hash performance assumes ordinary key dispersion. Let s count distinct stored sums; s<=choose(n,2), so map storage is O(s), with boxed key/value overhead. On equal arrays s=1, but insertions remain quadratic. Do not confuse a small bucket count with subquadratic loop work.

## Why all pairs first is a different algorithm

If every pair is inserted without a temporal boundary, two matches may reuse an index. Keeping only one arbitrary pair for a sum can hide a needed disjoint pair. Keeping every pair and crossing complementary buckets can perform O(n to the fourth) combinations on equal-valued input. A set used after that work does not undo the time spent.

Temporal frequency counting avoids the cross product. It asks how many already-certified earlier pairs match each later pair. It does not output those pairs. That is why a frequency is sufficient. An all-unique-values algorithm needs a different representation and output bound.

## Decision and practice

For the PDF's two-anchor technique, learn the scan and its proof first. Use the prefix-map alternative when expected quadratic work is worth quadratic space. For unique values, follow [Medium 18](../../problem-sets/four-sum-unique-values.md). For independent input roles, [Medium 454](../../problem-sets/four-array-zero-counts.md) has no shared-array overlap condition at all. For original-order inequalities, compare [Hard 2552](../solutions/increasing-2552.md), whose state is waiting triples rather than sum buckets.

The quartic enumerator is the common small-input oracle. It protects against a bug shared by both optimized methods. A second optimized implementation is useful evidence, not an independent proof by itself.

[Chapter](../README.md) | [Repository](../../README.md)
