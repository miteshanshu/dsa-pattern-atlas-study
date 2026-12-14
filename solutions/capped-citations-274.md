# H-Index from Capped Suffix Counts

![Diagram: capped-citations-274](../07-sorting-algorithms/diagrams/capped-citations-274.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Citations: 3, 0, 6, 1, 5; n is 5"] --> B["Cap at 5; counts: 1, 1, 0, 1, 0, 2"]
 B --> C["Threshold 5: qualifying papers 2, too few"]
 C --> D["Threshold 4: qualifying papers 2, too few"]
 D --> E["Threshold 3: qualifying papers 3, feasible"]
 E --> F["Return 3; larger thresholds already failed"]
```

</details>

[LeetCode 274: H-Index](https://leetcode.com/problems/h-index/) is Medium and free. The Java starter is `public int hIndex(int[] citations)`. There are 1 through 5000 papers, each with 0 through 1000 citations. Return the maximum h with at least h papers having at least h citations.

## Start by testing thresholds

Try every h from 0 through n. Count citations greater than or equal to h by scanning the full input. Keep the largest feasible h. That direct definition gives an O(n squared)-time, O(1)-space oracle. Sorting a copy also works in O(n log n) time but orders more information than the answer needs.

The output bound h <= n lets me cap every citation at n. For any candidate h <= n, an original citation above n and the capped value n both satisfy citation >= h. No feasibility decision changes. This proof is necessary; arbitrary capping would be invalid in a full sorting problem.

## Suffix count invariant

Create n+1 counters. Store each citation in bucket min(citation,n). Scan h from n down to zero. After adding frequency[h], atLeast equals the number of papers with capped citation at least h, which equals the number of original papers qualifying at h. If atLeast >= h, return h. Every larger candidate already failed, so this first feasible h is maximum.

Zero is always feasible, guaranteeing a return even for all-zero input. Do not require equality; five qualifying papers can satisfy h=3. Do not sum citations themselves; the answer counts papers crossing a threshold, not a citation budget.

## Original native-compatible implementation

```java
class Solution {
    public int hIndex(int[] citations) {
        java.util.Objects.requireNonNull(citations);
        int n = citations.length;
        if (n == Integer.MAX_VALUE) throw new IllegalArgumentException("array length");
        for (int citation : citations) if (citation < 0)
            throw new IllegalArgumentException("negative citation");
        int[] frequency = new int[n + 1];
        for (int citation : citations) frequency[Math.min(citation, n)]++;
        int atLeast = 0;
        for (int h = n; h >= 0; h--) {
            atLeast += frequency[h];
            if (atLeast >= h) return h;
        }
        throw new AssertionError("h=0 always works");
    }
}
```

## Dry run and actual examples

For `[3,0,6,1,5]`, n=5 and frequency is `[1,1,0,1,0,2]`. At h=5, atLeast=2. At h=4 it remains 2. At h=3 it becomes 3, so return 3. The 6-citation paper is in bucket 5 but still qualifies at threshold 3. `[1,3,1]` gives 1, the other official example.

A singleton with zero citations returns zero; a singleton with positive citations returns one. Duplicate citation counts increment frequency, not one presence bit. This implementation accepts nonnegative citations beyond the native 1000 bound because capping remains valid, and accepts an empty array with result zero as an extension. Null and negative citations are rejected. A numeric n+1 allocation overflow guard is not a promise that all smaller arrays fit available memory.

## Cost, tests and revision

Validation and histogram each scan n values. Allocation and descending threshold scan each touch n+1 buckets. Time is O(n), auxiliary space O(n), input unchanged. Even when native citations never exceed 1000, this implementation allocates by n; do not report O(1000) storage for code that does not use that bound.

JUnit compares 12000 arrays against the direct every-threshold oracle, checks unchanged input, 5000 papers at 1000 citations, signed-high citations and invalid values. Exact isolated native compilation passes 15000 further seeded native-domain cases plus both official examples. No online acceptance or personal solving claim is made.

Compare [prefix destinations](../patterns/exclusive-prefix-destinations.md), which count strictly smaller keys, with this descending suffix count of at-least keys. Neither counter can replace the other without a boundary conversion. Explain why n is a safe cap, why the first feasible descending threshold is maximum and why this is not full stable sorting. See the [domain comparison](../comparisons/counting-sort-and-domain-reduction.md) and [practice set](../problem-sets/counting-destinations-practice.md).

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
