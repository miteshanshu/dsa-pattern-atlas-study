# Practice the output contract before choosing bucket contents

[Sorting chapter](../README.md) | [Repository root](../../README.md) | [Bucket Sort](../notes/09-bucket-sort.md)

## Three independent problems, three information needs

These are alternatives for practice, not consecutive stages. Native titles, difficulties, constraints and Java signatures were checked from the problem pages and current question metadata. Maximum Gap is currently Medium. The solutions are original and have local tests; no online acceptance or personal solving record is claimed.

![Diagram: bucket-contract-practice](../diagrams/bucket-contract-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Independent practice contracts"] ~~~ B["1051 Easy, Height Checker<br/>Distribute and locally sort<br/>Compare expected positions"]
 B ~~~ C["164 Medium, Maximum Gap<br/>Width excludes internal winners<br/>Keep min and max summaries"]
 C ~~~ D["220 Hard, Contains Duplicate III<br/>Active window and neighbor cells<br/>No local sorting needed"]
```

</details>

## Easy, Height Checker 1051

[Height Checker](https://leetcode.com/problems/height-checker/) asks how many original positions differ from the nondecreasing order. Its method is `int heightChecker(int[] heights)`. Length and heights are each 1 through 100. I use ten ordered height ranges, stable scatter and per-bucket insertion. This exercises the complete pipeline, though exact counting is a simpler competing choice for such a small domain.

First hint, sort a copy and compare corresponding positions. Second hint, range buckets still contain different heights, so concatenation alone is insufficient. Third hint, use `(height-1)/10` and sort each half-open slice. For `[1,1,4,2,1,3]`, sorted heights are `[1,1,1,2,3,4]` and three positions differ. Read the [separate solution](../solutions/bucket-height-checker-1051.md).

## Medium, Maximum Gap 164

[Maximum Gap](https://leetcode.com/problems/maximum-gap/) asks for the largest difference between consecutive sorted values, or zero for fewer than two values. The method is `int maximumGap(int[] nums)`. Length is 1 through 100000 and values are 0 through 1000000000. It explicitly requires linear time and linear extra space.

First hint, do not sort every bucket unless you can preserve the required bound. Second hint, n-1 sorted gaps sum to max-min, so one is at least their average. Third hint, choose integer width ceil((max-min)/(n-1)). Every pair inside one bucket differs by less than width, so only cross-bucket minima and maxima can win. For `[3,6,9,1]`, the answer is three. Read the [summary proof](../solutions/range-gap-164.md), including the equal-input case and widened width arithmetic.

## Hard, Contains Duplicate III 220

[Contains Duplicate III](https://leetcode.com/problems/contains-duplicate-iii/) asks whether two distinct positions are close enough in both index and value. The method is `boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff)`. Length is 2 through 100000. Values are -1000000000 through 1000000000. Index distance is 1 through input length; value distance is 0 through 1000000000.

First hint, keep only earlier values inside the allowed index distance. Second hint, buckets of width valueDiff+1 make two values in one bucket automatically close enough. Third hint, inspect the same bucket and the two neighboring buckets, then evict the oldest position after its last legal comparison. Signed floor division matters. With valueDiff=1, truncating -1/2 toward zero would put -1 and 1 together even though their distance is two.

This is a bucketing application, not a sorting algorithm. It deliberately skips Per-Bucket Sorting because existence, not order, is required. Read the [window proof and original solution](../solutions/window-buckets-220.md). A HashMap's expected lookup cost is separate from a uniform input distribution assumption.

## Revision route

Trace the Easy scatter before coding. Prove the Medium width bound before allocating arrays. Prove the Hard active window before changing eviction order. Test endpoints, repeated values, a single occupied bucket, empty intermediate buckets and negative values where allowed. Do not import a domain restriction from one problem into another.
