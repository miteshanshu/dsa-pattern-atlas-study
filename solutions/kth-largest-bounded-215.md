# Use the key bounds instead of sorting every value

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: Use the key bounds instead of sorting every value](diagrams/kth-largest-bounded-215.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["3 2 3 1 2 4 5 5 6
k = 4"] --> B["Count each key
Offset signed values by 10000"]
 B --> C["6 occurs once: rank left 3
5 occurs twice: rank left 1"]
 C --> D["4 occurs once: rank covered
Return 4"]
```

</details>

[Editable diagram](diagrams/kth-largest-bounded-215.mmd) | [SVG](diagrams/kth-largest-bounded-215.svg)

[Official Medium 215](https://leetcode.com/problems/kth-largest-element-in-an-array/) asks for the kth largest occurrence, not the kth distinct key. The exact native starter is `public int findKthLargest(int[] nums, int k)` in `class Solution`. 1<=k<=n<=100000, with -10000<=nums[i]<=10000. It asks whether sorting can be avoided. No online acceptance is claimed.

## Why repeated selection is only a baseline

Repeatedly select the largest remaining value k times. The kth fixed maximum is the answer, but the scan cost is O(nk), quadratic when k is proportional to n. Fully sorting is also more work than the requested rank needs. A heap can retain k candidates, and partition-based selection can avoid full sorting with a different worst-case analysis. Neither is silently substituted for this lesson's simple selection sorter.

The verified bounded domain gives another complete approach: count all occurrences in 20001 buckets. Scan from the largest key down. If a bucket has fewer occurrences than the remaining rank, skip all of them and subtract its frequency. Otherwise the desired occurrence belongs to that bucket. This handles duplicate keys directly and does not modify nums.

## Exact original native Java

```java
class Solution {
    public int findKthLargest(int[] nums, int k) {
        int[] frequency = new int[20001];
        for (int value : nums) frequency[value + 10000]++;
        for (int bucket = frequency.length - 1; bucket >= 0; bucket--) {
            k -= frequency[bucket];
            if (k <= 0) return bucket - 10000;
        }
        throw new IllegalArgumentException("rank outside input");
    }
}
```

## Proof and dry run

Before inspecting a bucket, k is the desired rank among this key and all smaller keys. All strictly larger keys have already been removed from that rank by their exact counts. Subtracting the current frequency either leaves a positive rank among smaller keys or makes it nonpositive, meaning this bucket contains the desired occurrence. A valid official k is covered by the sum of all frequencies, so the loop must return.

For [3,2,3,1,2,4,5,5,6], k=4. The 6 bucket subtracts 1, leaving 3. The 5 bucket subtracts 2, leaving 1. The 4 bucket subtracts 1, reaching 0, so return 4. Asking for the fourth distinct key would instead mean another problem. For [2,2], k=2 returns 2. k=1 chooses the maximum; k=n chooses the minimum.

Counting takes O(n) time, the bucket scan O(U), where U=20001. Space is O(U). With the official fixed key range this is O(n+20001) time and fixed-domain auxiliary storage. It is not a constant-space comparison-based algorithm for arbitrary unbounded keys. Offset arithmetic is safe only because the verified key bounds keep every bucket index in 0..20000. The method rejects an impossible rank at the end as a defensive branch, but it does not claim general validation of out-of-contract arrays or values.

## Failure checks and related patterns

Do not deduplicate before selecting a rank. Do not claim this is Quickselect or selection sort. Do not allocate a full-int-domain array. Input values outside the official range require another method or a changed contract. See [practice](../problem-sets/selection-sort-practice.md) and [minimum selection](../patterns/minimum-selection-scan.md) for when O(nk) scanning is only an explanatory baseline. Later counting, heap and partition source rows remain unfinished.
