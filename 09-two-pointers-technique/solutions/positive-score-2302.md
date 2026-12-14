# 2302: count suffixes by sum times length

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/19-count-subarrays-under-valid-constraints.md)

## The score changes the predicate, not the answer partition

[Count Subarrays With Score Less Than K](https://leetcode.com/problems/count-subarrays-with-score-less-than-k/solutions/) is Hard. Its score is the sum of a range multiplied by its length. The official input has 1<=n<=100,000, 1<=nums[i]<=100,000 and 1<=k<=10 to the fifteenth power. It returns a long count of nonempty contiguous ranges with score strictly below k.

The word score is not enough to justify a window. Here positive values make both sum and length increase when right expands. Removing the leftmost positive value decreases sum and length. For positive quantities, decreasing both cannot increase their product. Therefore valid starts form a suffix, and an invalid range cannot improve by extension. Those are the facts needed by the [contribution pattern](../patterns/valid-suffix-contribution.md).

## Baseline and the useful state

A quadratic baseline chooses left and extends right, keeping a running sum. It computes score=sum*length for each range and counts those below k. Under the official bounds that score fits long. There are O(n squared) endpoint pairs and O(1) state. Recomputing each range sum from scratch adds another factor and is unnecessary even in a baseline.

The optimized version keeps only the current sum and left. Length is right-left+1, so it does not need another stored variable that could drift out of sync. Insert the incoming value, shrink while the composite score is invalid, and add the number of valid starts.

## Complete ordinary Java source

```java
class Solution {
    public long countSubarrays(int[] nums, long k) {
        int left = 0;
        long sum = 0, total = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum * ((long) right - left + 1) >= k) sum -= nums[left++];
            total += (long) right - left + 1;
        }
        return total;
    }
}
```

The [native source](../native/positive-score-2302/Solution.java) has the exact ordinary Java signature from the current official starter. Its compiled [adapter](../src/main/java/atlas/twopointers/adapters/p2302/PositiveScore2302.java) adds only a package and public outer-class name. No helper from another module supplies the missing algorithm. The [checked generalized core](../explanations/valid-suffix-contract.md) has its own wider arithmetic contract.

## Why the loop stops and counts the right family

The empty retained range has sum zero and length zero. Since official k>=1, its score zero is valid for loop termination, though it is never counted as an answer. A singleton with score>=k is removed like any other leftmost value. After it is removed, left=right+1 and the contribution is zero.

At the first valid nonempty retained range, all shorter suffixes have no larger sum and smaller length, so all are valid. Any earlier start was removed while invalid, and adding later positive values cannot make it valid. The retained left is therefore exactly the earliest valid start. Summing right-left+1 over endpoints counts each valid nonempty range once.

## Trace the equality case

For [2,1,4,3,5] with k=10, right 0 gives sum 2, length 1, score 2 and contribution 1. Right 1 gives sum 3, length 2, score 6 and contribution 2, total 3.

At right 2, sum becomes 7 and length 3 gives score 21. Remove 2, leaving sum 5 and length 2, score 10. Equality is still invalid. Remove 1, leaving singleton [4] with score 4. Add 1, total 4.

At right 3, [4,3] has sum 7 and length 2, score 14. Remove 4, leaving [3]. Add 1, total 5. At right 4, [3,5] has score 16, so remove 3 and retain [5]. Add 1, total 6. The six answers are the five singletons plus [2,1]. The range [1,4] has score exactly 10 and is excluded.

For [1,1,1] and k=5, endpoint contributions are 1,2,2, total 5. The length-three range has score 9 and fails. This checks that the answer is not simply the longest retained length and that earlier valid ranges are counted at their own endpoints.

## Two independent long proofs

Official sum is at most 100000*100000=10,000,000,000. Multiplying by a length at most 100,000 gives at most 1,000,000,000,000,000. This fits long. The code has a long sum and explicitly promotes the length expression before multiplication. Assigning an int multiplication to a long afterward would be too late.

The answer is at most n(n+1)/2. For n=100,000 this is 5,000,050,000, which exceeds int but fits long. Safe score arithmetic does not imply the answer type can be int; these are separate quantities and separate bounds.

For arbitrary full-int values in a Java array, the sum still fits long, but sum*length may not. The checked core compares sum>(k-1)/length for positive k and positive current length. This is equivalent to score>=k without multiplying the score. It guards the empty state separately. Do not transplant the native multiplication into that broader API without a new proof.

## Complexity, limits and revision

Each right value enters once and each left value leaves at most once. The native algorithm takes O(n) time and O(1) auxiliary space with fixed-width arithmetic. It trusts the official positive input and k>=1; it does not validate null or nonpositive payloads. The generalized checked method performs a complete positive-domain pass first, even for an answer-zero threshold.

The native solution compiles separately and passes 30,000 official-domain cases checked by independent endpoint enumeration. JUnit tests the exact adapter with official examples and random enumeration. Full-int/long-threshold stress uses BigInteger expectations against the generalized core. No online accepted verdict or personal solve claim follows from these local checks.

For revision, prove that multiplying two decreasing positive quantities cannot increase the score. Explain the empty-window stopping case and the exact-equality exclusion. Derive the maximum possible official score and answer separately. Compare [product counting](positive-product-713.md): both use a valid suffix, but outgoing removal divides a factor in one and subtracts a value in the other. The state proof changes even though the contribution formula stays the same.


## Visual reasoning

![Diagram: 2302: count suffixes by sum times length](../diagrams/positive-score-2302.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Positive values
Score equals sum times length] --> B[Insert right value into sum]
 B --> C{Score at least k?}
 C -->|yes| D[Subtract value at left
Advance left and reduce length]
 D --> C
 C -->|no| E[All starts from left through right valid]
 E --> F[Add their count
Empty retained range adds zero]
```

</details>
