# 1343, Count fixed-width average thresholds

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/01-fixed-size-sliding-window.md)

## Contract and recognition

[Official Medium problem](https://leetcode.com/problems/number-of-sub-arrays-of-size-k-and-average-greater-than-or-equal-to-threshold/) asks how many blocks of exactly k elements have average at least threshold. n is at most 100,000, values are positive and at most 10,000, k fits the input, and threshold lies from 0 through 10,000. The native `numOfSubarrays(int[] arr,int k,int threshold)` returns int.

The width is fixed, so every block can be visited by one remove/add transition. The word average does not require repeated floating-point division. Because k is positive, average>=threshold is equivalent to sum>=k&#42;threshold over exact arithmetic.

## Straightforward baseline

For every start from 0 through n-k, rebuild its k-value sum and compare it with the required total. Every legal block is examined once, so counting passing blocks is correct. Rebuilding uses Theta((n-k+1)&#42;k) time and constant working state. There is no need to store a list of all qualifying blocks when only their count is requested.

The optimization removes repeated additions over the shared k-1 positions. Build the first sum once, test it, then update and test each next block. The count changes only at full-window observations.

## Why integer comparison is enough

Multiplication by positive k preserves the inequality direction. The threshold total is fixed for the whole scan. Each rolling sum is exact in long, so comparison has no rounding error. The number of passing observations is the desired count because the scan visits all n-k+1 candidates and none twice.

The multiplication widens before computing the product. Casting a product afterward would be too late if the product overflowed as int. Although the official bound fits common int sums, the widened code also makes the intended numerical behavior explicit.

## Native Java 17

The method rejects null and invalid width. Input values follow the judge contract. The [ordinary file](../native/average-threshold-1343/Solution.java) and [packaged adapter](../src/main/java/atlas/window/adapters/p1343/AverageThreshold1343.java) have the same method bytes, differing only in package/class declarations.

```java
class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        java.util.Objects.requireNonNull(arr, "arr");
        if (k <= 0 || k > arr.length) throw new IllegalArgumentException("invalid width");
        long required = (long) k * threshold;
        long sum = 0;
        for (int i = 0; i < k; i++) sum += arr[i];
        int count = sum >= required ? 1 : 0;
        for (int right = k; right < arr.length; right++) {
            sum -= arr[right - k];
            sum += arr[right];
            if (sum >= required) count++;
        }
        return count;
    }
}
```

## Complete dry run

For [2,2,2,2,5,5,5,8], k=3 and threshold=4, required sum is 12. Start 0 has sum 6 and fails. Start 1 removes 2 and adds 2, staying 6. Start 2 removes 2 and adds 5, reaching 9. Start 3 reaches 12 and qualifies. Start 4 reaches 15 and qualifies. Start 5 reaches 18 and qualifies. Six blocks were inspected and three passed.

The boundary comparison is inclusive. Sum 12 must pass a required total of 12. For [1,2] with k=2 and threshold=2, sum 3 fails required total 4. The result is zero. Threshold zero with positive values makes every full block qualify, but the code still follows the same enumeration rather than changing its indexing rules.

## Complexity and mistakes

The scan builds k contributions and performs n-k constant-time slides, giving Theta(n) time and O(1) working/output storage. The number of candidates is at most n, so the returned count fits int. The array is not changed.

Do not compare sum directly with threshold, forgetting the width factor. Do not replace >= with >. Do not emit before the first block is complete. Do not use width as a validity budget and shrink until a threshold passes; that would count a different set of candidates.

The native program and adapter were locally checked against a nested-loop baseline. Tests include official examples, threshold equality and widened multiplication. There is no online judge verdict here. For revision, derive the exact comparison before writing the loop, then explain why counting observations does not need an O(n) output sequence. [2461](distinct-sum-2461.md) adds a second state to the same fixed geometry.

## Visual reasoning

![Diagram: 1343, Count fixed-width average thresholds](../diagrams/average-threshold-1343.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["k 3, threshold 4<br/>required total 12"] --> B["Start sums: 6,6,9<br/>all below 12"]
 B --> C["Next sum 12<br/>equality qualifies, count 1"]
 C --> D["Next sums 15 and 18<br/>count becomes 3"]
 D --> E["Six full windows inspected<br/>return count 3"]
```

</details>

[Editable diagram](../diagrams/average-threshold-1343.mmd).
