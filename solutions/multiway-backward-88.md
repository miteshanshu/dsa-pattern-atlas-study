# Merge Sorted Array by filling backwards

[Sorting chapter](../07-sorting-algorithms/README.md) · [Repository root](../README.md)

[Official Easy 88](https://leetcode.com/problems/merge-sorted-array/). The output belongs in nums1, not a fresh returned array. The valid nums1 prefix has m values; its trailing zeros are capacity, not data. A zero inside the valid prefix is ordinary data.

![Diagram: multiway-backward-88](../07-sorting-algorithms/diagrams/multiway-backward-88.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["nums1 valid prefix 1, 2, 3<br/>nums2 = 2, 5, 6"] --> B["Use free capacity at the back<br/>Write 6, then 5, then 3"]
 B --> C["Equal remaining values are 2 and 2<br/>Take nums2 value into the suffix"]
 C --> D["nums2 exhausted, prefix stays<br/>Result 1, 2, 2, 3, 5, 6"]
```

</details>

## Reasoning and correctness

Forward output can overwrite unread nums1 values. Working from the back uses capacity that is not needed by unread values. Let a=m-1, b=n-1 and write=m+n-1. The largest value still needed is at one of the two valid prefix ends. Write that larger value and reduce its cursor.

While b>=0, write=a+b+1. Therefore write>a, and writing cannot destroy an unread value in nums1. The filled suffix is already the correct largest suffix in sorted order. Each iteration reduces b or a, so it terminates. If nums2 is exhausted, any remaining nums1 prefix is already correctly placed. Ties can take nums2 at the back without changing sorted values.

## Native Java

```java
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int a = m - 1, b = n - 1, write = m + n - 1;
        while (b >= 0) {
            if (a >= 0 && nums1[a] > nums2[b]) nums1[write--] = nums1[a--];
            else nums1[write--] = nums2[b--];
        }
    }
}
```

[Standalone class](../07-sorting-algorithms/judge/multiway-88/Solution.java). [Compiled adapter](../07-sorting-algorithms/src/main/java/atlas/sorting/adapters/multiway88/Solution.java). The native class has no repository imports.

## Dry run

nums1=[1,2,3,0,0,0],m=3; nums2=[2,5,6],n=3. Compare 3 and 6, write 6 at 5. Compare 3 and 5, write 5 at 4. Compare 3 and 2, write 3 at 3. Compare 2 and 2, write nums2's2 at 2. nums2 is exhausted. The remaining nums1 prefix [1,2] stays. Result [1,2,2,3,5,6].

## Complexity and boundaries

At most m+nvalues are considered, so time is O(m+n), auxiliary space O(1). No extra output array is allocated. If m=0, copy nums2 backwards through the same loop. If n=0, do nothing. This native method trusts official capacities and valid lengths. It is not the checked ragged-array library. Invalid lengths, aliasing nums1 with nums2 and insufficient capacity are outside its contract.

## Mistakes and alternatives

Do not sort trailing capacity zeros as valid values. Do not read nums1[-1] when m=0. The guard a>=0 comes first. A fresh two-array merge is simpler when the destination has no capacity requirement, but it does not meet this in-place contract.

## Checks and related work

[MultiwayNativeTest](../07-sorting-algorithms/src/test/java/atlas/sorting/MultiwayNativeTest.java) compares random valid prefixes against an independent sort and confirms nums2 stays unchanged. [Practice hints](../07-sorting-algorithms/problem-sets/multiway-practice.md) and [balanced merge rounds](../comparisons/frontier-heap-vs-merge-rounds.md) show where this primitive fits.
