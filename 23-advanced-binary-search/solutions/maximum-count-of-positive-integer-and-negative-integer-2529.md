# 2529. Maximum Count of Positive Integer and Negative Integer

![Diagram: two boundaries around the zeros](../diagrams/bsb-solution-2529.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted array with zeros between"] --> B["First not negative counts the negatives"]
 B --> C["First positive counts the positives"]
 C --> D["The larger count is the answer"]
```

</details>

## The statement

A sorted array of integers. Return the larger of the number of negative entries and the number of positive entries. Zero is neither, so it counts for neither side.

## Hints

1. The array is sorted, so the negatives are a prefix and the positives are a suffix.
2. The count of negatives is the index of the first entry that is not negative.
3. The count of positives is the number of entries after the last entry that is not positive.

## The solution

```java
    public static int maximumCount(int[] nums) {
        int negatives = BoundarySearch.firstAtLeast(nums, 0);
        int firstPositive = BoundarySearch.firstTrue(0, nums.length - 1, i -> nums[i] > 0);
        int positives = nums.length - firstPositive;
        return Math.max(negatives, positives);
    }
```

The first walk uses the comparison at least zero, which stops at the first zero or the first positive. The second uses greater than zero, which skips the zeros. Both return the sentinel one past the end when no entry qualifies, and the subtraction turns that sentinel into a count of zero without a special case.

## What it costs

Two walks, each the logarithm of the array length, so the cost is logarithmic and the space is constant. A scan would also be fast enough for the stated limits, which is why the tests check the walk against a scan rather than the other way round.

## Why zero needs both comparisons

If both walks used at least zero, the positives would include the zeros and the answer would be wrong on any array with zeros. If both used greater than zero, the negatives would be the first entry strictly positive, so every zero would be counted as negative. The two strictnesses are the answer to the problem, not a detail of the walk.

## Where to read next

- [The practice route](../problem-sets/bsb-practice.md)
- [Strict and non-strict comparisons](../explanations/bsb-strictness.md)
- [Chapter 23](../README.md)
