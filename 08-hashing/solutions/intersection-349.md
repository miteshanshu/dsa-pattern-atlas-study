# Intersection of Two Arrays 349

[Hashing](../README.md) | [Repository](../../README.md)

## Official contract and recognition

[Official statement](https://leetcode.com/problems/intersection-of-two-arrays/) | [Ordinary native source](../judge/intersection-349/Solution.java)

This Easy problem takes two nonempty arrays of lengths 1..1000 and values 0..1000. Return each common value once, in any order. It does not ask for pair counts, original indices or repeated quantities. Our [general library](../notes/15-find-common-elements.md) separately accepts empty arrays and all int values with explicit null rejection.

![Diagram: intersection 349](../diagrams/intersection-349.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["nums 1:1,2,2,1<br/>nums 2:2,2"] --> B["Store shorter input<br/>set 2"]
 B --> C["Scan 1:absent"]
 C --> D["Scan 2:remove success<br/>answer 2"]
 D --> E["Repeated 2:no eligibility<br/>last 1:absent"]
 E --> F["Return 2 once"]
```

</details>

[Editable source](../diagrams/intersection-349.mmd).

## Baseline and improvement

A nested search checks every value against the other input and checks earlier output to avoid duplicates. Its O(nm+nk+n) upper bound includes uniqueness checks for k output values. A range-frequency array could exploit 0..1000, but that storage depends on the bounded official domain. The chosen HashSet method applies without allocating by numeric range.

Store the shorter input's unique values. Scan the longer input and emit only when removal succeeds. Before each scan step, the set contains exactly the stored values not yet emitted. Successful removal proves presence on both sides and consumes the only permission to emit that value. Therefore every common value appears exactly once.

## Exact native Java

The local adapter only changes package and class name. The ordinary judge source compiles independently.

```java
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int[] stored = nums1.length <= nums2.length ? nums1 : nums2;
        int[] scanned = nums1.length <= nums2.length ? nums2 : nums1;
        Set<Integer> remaining = new HashSet<>();
        for (int value : stored) remaining.add(value);
        List<Integer> common = new ArrayList<>();
        for (int value : scanned) if (remaining.remove(value)) common.add(value);
        int[] result = new int[common.size()];
        for (int i = 0; i < result.length; i++) result[i] = common.get(i);
        return result;
    }
}
```

## Dry run and costs

For nums 1=[1,2,2,1] and nums 2=[2,2], store{2}. The first 1 fails. The first 2 succeeds and removes 2. The second 2 fails. The final 1 fails. Answer[2] satisfies uniqueness without a second emitted set.

Under proper hash dispersion, expected time is O(n+m). Lookup storage is O(min(n, m)), and output/conversion uses O(k). The method preserves scan order, although the judge accepts any order. It never depends on HashSet iteration order. Hashing is not an unconditional worst-case constant-time promise.

## Edge cases, tests and revision

Check repeated values on both sides, disjoint arrays, one shared value, all shared values and the endpoints 0 and 1000. The independent local probe checks 24641 array pairs plus integer-extreme cases outside the official domain, uniqueness, exact method order, unchanged inputs and detached output. Each native assembly compiles separately. No online acceptance or personal solve is claimed.

Do not emit on contains alone, expect sorted output or confuse retainAll's Boolean change result with a returned collection. Explain why a repeated 2 cannot emit twice, then compare [prefix counts](prefix-common-2657.md), [suffix choices](naming-company-2306.md) and [the practice route](../problem-sets/common-elements-practice.md).
