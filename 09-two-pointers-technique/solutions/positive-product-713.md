# 713: count positive-product suffixes

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/19-count-subarrays-under-valid-constraints.md)

## Contract and recognition

[Subarray Product Less Than K](https://leetcode.com/problems/subarray-product-less-than-k/) is Medium. The official array is nonempty, its length is at most 30,000, every value is a positive integer at most 1,000, and 0<=k<=1,000,000. The required Java signature is numSubarrayProductLessThanK(int[] nums,int k), returning int. The answer counts nonempty contiguous index ranges, with a strict product bound.

For one right endpoint, every suffix of a valid positive-integer product range stays valid. Removing a factor at least one cannot increase its product. A range that is already invalid cannot become valid after another factor at least one is appended. These facts establish both contribution and forward-only boundary movement. Zero, negative and fractional factors are not allowed by this proof.

## Baseline and what is removed

Enumerate every left and extend right while maintaining a product. With arbitrary-size integers this tests O(n squared) ranges but has multiplication costs that grow with the number of bits. On the official domain, an early break once product>=k is valid because further positive integer factors cannot reduce it. A fixed-width baseline still needs an overflow argument or a guard before multiplication. Saying brute force uses long does not automatically make it correct.

The optimized scan shares work between neighboring left endpoints. Keep one exact retained-window product. Insert the next factor and divide out left factors until product<k. Then count every valid suffix, rather than trying each start separately.

## Complete ordinary Java source

```java
class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 1) return 0;
        int left = 0;
        long product = 1, total = 0;
        for (int right = 0; right < nums.length; right++) {
            product *= nums[right];
            while (product >= k) product /= nums[left++];
            total += (long) right - left + 1;
        }
        return Math.toIntExact(total);
    }
}
```

The [native file](../native/positive-product-713/Solution.java) is an ordinary Solution with no project imports. The compiled [adapter](../src/main/java/atlas/twopointers/adapters/p713/PositiveProduct713.java) changes only its package and outer class declaration. This native source trusts the official domain and does not scan for invalid payloads. Use [productBelow](../explanations/valid-suffix-contract.md) for the separately checked full-int/long-threshold contract.

## Correctness and the impossible bound

Every nonempty product is at least one, so k<=1 gives zero. For k>1 the empty product one is below k, which ensures the shrink loop can stop even after removing the incoming singleton. Division is exact because every divisor is an actual nonzero factor of the retained product.

After repair, left is the smallest valid start. Earlier discarded starts were invalid when removed and cannot improve under right extension. Every later start gives a smaller or equal product. Thus there are right-left+1 valid ranges ending here. Different right endpoints identify disjoint answers, so their sum is correct.

## Dry run with the strict boundary

For [10,5,2,6] and k=100, right 0 retains [10], product 10, adds 1. Right 1 retains [10,5], product 50, adds 2, total 3. At right 2 the temporary product is 100, which is invalid because equality is excluded. Divide out 10, leaving [5,2] with product 10 and left 1. Add 2, total 5. At right 3 the product becomes 60 for [5,2,6]. Add 3, total 8.

The endpoint-two answers are [5,2] and [2]. The endpoint-three answers are [5,2,6], [2,6] and [6]. The earlier [10,5,2] is not counted. This partition is a better dry-run check than watching only the final product.

## Arithmetic and complexity

Before insertion, retained product<k<=1,000,000. The next factor<=1,000, so the temporary product is below 1,000,000,000. It fits long. The return count is at most 30000*30001/2=450,015,000, which fits int. Math.toIntExact states that narrowing explicitly instead of silently wrapping if this code is misused outside its official length promise.

Each value is multiplied once and divided out at most once. Time is O(n), with O(1) auxiliary space. This fixed-width complexity statement uses the proven official bounds. The generalized [core](../explanations/valid-suffix-contract.md) keeps O(n) movement but prevents a multiplication from ever exceeding its long threshold by testing division first. It cannot use the official billion-sized temporary-product argument for an arbitrary long threshold.

## Mistakes, validation and revision

Using product>k instead of product>=k admits equal products. Resetting on zero and claiming the same solution works loses zero-containing later ranges and does not establish suffix closure. Using floating logs introduces rounding near exact thresholds and changes a simple integer proof into a numerical one. Sorting the input changes contiguity and is wrong for this query.

The native file is compiled independently and checked on 30,000 generated official-domain cases against endpoint enumeration with BigInteger products. The exact adapter is also tested with official examples and independent enumeration in JUnit. These local checks do not claim an online accepted submission. Full-int overflow tests belong to the broader checked core, not a changed official contract.

For revision, derive why the empty product is one, explain the k<=1 guard, and prove both pointer and arithmetic bounds. What changes if factors can be zero? Why is the generalized pre-multiplication guard needed even though this particular native file can safely multiply first? Continue to [score counting](positive-score-2302.md) only after you can name the entire family represented by each endpoint contribution.


## Visual reasoning

![Diagram: 713: count positive-product suffixes](../diagrams/positive-product-713.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Official positive integer factors
k greater than one] --> B[Multiply incoming factor]
 B --> C{Product at least k?}
 C -->|yes| D[Divide outgoing left factor
Advance left]
 D --> C
 C -->|no| E[Add right minus left plus one]
 E --> F[Next endpoint
Retained product stays below k]
```

</details>
