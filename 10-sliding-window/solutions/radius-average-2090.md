# 2090: a radius becomes one odd-width window

[Chapter](../README.md) | [Repository](../../README.md)

## Verified statement and output

[LeetCode 2090, K Radius Subarray Averages](https://leetcode.com/problems/k-radius-subarray-averages/) is currently Medium. Its full statement, all three examples, constraints and Java starter were checked. Return an int array with the average over [i - k, i + k] for each center i that has both sides. Other centers get -1. The average uses integer division, truncating toward zero.

The current domain is n from 1 through 100,000 and nums[i], k from 0 through 100,000. A fitting odd-width sum can be near 10^10, so int is not enough for the total even though every individual item and returned average fits int. The native source below is original and uses no repository imports or helpers.

## Derive the center geometry

Radius k includes k items to the left, the center itself and k to the right. Width is therefore 2 * k + 1. The first complete window starts at zero and ends at 2 * k inclusive. Its center is k. Each next complete window ending at right has left endpoint right - 2 * k and center right - k. Moving to the next end also moves the center by one.

If the odd width exceeds n, no center is complete and the all -1 array is already the answer. Radius zero gives one-item windows at every center, so the returned values equal the input values but live in a different array. Compute width in long before testing fit. Once it fits the int-length input, its conversion to int is safe.

## From repeated sums to one retained sum

A direct baseline visits each complete center and adds its 2 * k + 1 neighbors. It uses O((n - width + 1) * width) time when a window fits, plus O(n) to initialize the output. A prefix table reduces each sum to a difference but takes O(n) additional storage.

For the rolling method, build the first complete sum. On a slide, subtract the old left item and add the new right item. The represented indices change by exactly those two positions, so the sum remains exact. The center formula places each result once and visits every complete center. Nothing is maximized. The output array, rather than a best-so-far state, is the task's accumulated answer.

## Complete ordinary Java solution

```java
class Solution {
    public int[] getAverages(int[] nums, int k) {
        java.util.Objects.requireNonNull(nums, "nums");
        if (k < 0) throw new IllegalArgumentException("radius must be nonnegative");
        int[] result = new int[nums.length];
        java.util.Arrays.fill(result, -1);
        long width = 2L * k + 1;
        if (width > nums.length) return result;
        int length = (int) width;
        long sum = 0;
        for (int i = 0; i < length; i++) sum += nums[i];
        result[k] = (int) (sum / length);
        for (int right = length; right < nums.length; right++) {
            sum -= nums[right - length];
            sum += nums[right];
            result[right - k] = (int) (sum / length);
        }
        return result;
    }
}
```

The [native file](../native/radius-average-2090/Solution.java) is independently compiled. The exact package/class-only [adapter](../src/main/java/atlas/window/adapters/p2090/RadiusAverage2090.java) is used by JUnit. The input remains unchanged. The output is detached, including at radius zero. Invalid negative radii and null input are rejected as explicit extensions outside the official domain.

## Follow the official first example

For [7, 4, 3, 9, 1, 8, 5, 2, 6] with radius 3, width is 7. The first complete sum is 37 and belongs to center 3. Integer division gives 37/7 = 5. Remove 7 and add 2 to get 32 for center 4, then remove 4 and add 6 to get 34 for center 5. Both later means truncate to 4. The first three and last three centers stay -1. The answer is [-1, -1, -1, 5, 4, 4, -1, -1, -1].

The other official examples are [100000] with radius 0, returning [100000], and [8] with radius 100000, returning [-1]. The new [practice tests](../src/test/java/atlas/window/MaximumAveragePracticeTest.java) check all three, the largest complete total, input ownership and random independent direct sums.

## Complexity, rounding and boundaries

Filling the output costs O(n). If width fits, building its sum and sliding across the remaining items together cost O(n). Additional working storage is O(1), while the returned array is O(n). State both, rather than hiding output storage or calling the result free.

All official items are nonnegative, so truncation equals floor and a valid mean cannot be -1. The broader signed [core helper](../src/main/java/atlas/window/MaximumAverageWindow.java) permits negative items, for which -5/3 truncates to -1 rather than floors to -2. In that extension, -1 alone no longer indicates missing data. Validity comes from whether the full neighborhood fits. The [arithmetic guide](../patterns/average-exact-selection.md) keeps that extension separate from official requirements.

Do not confuse radius with width, place the first result at center zero, use a double when integer output is required, overflow 2 * k + 1 before checking fit or return the caller's input array for k = 0. The [main average lesson](../notes/03-maximum-average-subarray.md) uses the same exact sum but answers a different selection question. Local tests are not an online submission or accepted verdict.

## Visual explanation

![Diagram: 2090: a radius becomes one odd-width window](../diagrams/radius-average-2090.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Compute width in long
two times radius plus one] --> B[If width exceeds n
return all missing markers]
 B --> C[Otherwise build first sum
write center k]
 C --> D[Remove outgoing item
add incoming item]
 D --> E[Write truncated mean
at right minus k]
 E --> F[Visit each complete center
boundaries remain missing]
```

</details>
