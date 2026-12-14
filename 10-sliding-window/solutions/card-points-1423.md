# 1423: maximize picked cards by minimizing the untouched block

[Chapter](../README.md) | [Repository](../../README.md)

## Verified task and constraints

[1423, Maximum Points You Can Obtain from Cards](https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/) is Medium. Take exactly k cards, choosing an end each time. The official domain has n at most 10^5, card values from 1 through 10^4 and 1 <= k <= n. The return type is int. Its maximum possible score is 10^9, which fits that type; the implementation still uses long intermediate sums and checked narrowing.

## A direct baseline

Every legal sequence takes some count left from the left end and k-left from the right end. Enumerate left=0 through k and recompute those two edge sums. This takes O(k^2) time and constant storage. It is complete because any sequence has one such split, and every split is achievable. It is not necessary to enumerate all 2^k pick orders because order does not change the sum for a fixed split.

A second O(k) method can maintain the score while moving one chosen card from the right allocation to the left allocation. That is valid, but the implementation here uses a different reduction to practise fixed-width scanning. The tests independently enumerate splits.

## Prove the complement

After taking left cards from the front and k-left from the back, the untouched interval is [left,n-(k-left)). Its length is n-k. Conversely, every interval of length n-k has a start left between 0 and k, and choosing the cards outside it is legal. This is a two-way correspondence, so no legal outcome is lost by considering leftovers.

The total array sum is fixed. Chosen score equals total minus leftover sum. Maximizing the first therefore means minimizing the second. Build the first leftover block of width n-k, roll through all its starts and retain the smallest sum. When k=n, the complement is empty and the answer is the total. Handle this before positive-width initialization.

## Original native implementation

```java
class Solution {
    public int maxScore(int[] cardPoints, int k) {
        long total = 0;
        for (int value : cardPoints) total += value;
        int leftBehind = cardPoints.length - k;
        if (leftBehind == 0) return Math.toIntExact(total);
        long sum = 0;
        for (int i = 0; i < leftBehind; i++) sum += cardPoints[i];
        long smallest = sum;
        for (int right = leftBehind; right < cardPoints.length; right++) {
            sum -= cardPoints[right - leftBehind];
            sum += cardPoints[right];
            if (sum < smallest) smallest = sum;
        }
        return Math.toIntExact(total - smallest);
    }
}
```

## Trace the minimum, not the maximum

For [1,2,3,4,5,6,1], k=3, the total is 22 and four cards must remain. Leftover sums are 10,14,18 and 16. The minimum is 10 at [0,4), so the chosen score is 22-10=12 from the final three cards. Searching for the maximum leftover sum would reverse the intended objective.

For [2,2,2], k=2, each one-card leftover has sum two and the chosen score is four. For [9,7,7,9,7,7,9], k=7, the leftover length is zero and the explicit branch returns total 55. With k=1, minimizing n-1 leftovers is equivalent to selecting the better single end card.

## Costs and failure conditions

Summing the original array and scanning its leftover blocks takes O(n) time and O(1) auxiliary space. The alternative direct maintained split is O(k), which can be better when k is much smaller than n; the chosen complement implementation makes one O(n) bound explicit rather than claiming it is always the fastest parameterization.

The official input bound makes the final score fit int. Checked narrowing is justified by those verified bounds, unlike the current GFG direct stub. The reduction algebra also works for signed values, but the native method is specified against the official positive/fitting-k domain. No validation promise outside that domain is implied.

Choosing the k largest values anywhere is invalid because cards can only be removed from the ends. Choosing the maximum width-k subarray is also wrong because the chosen cards can occupy two separated edge blocks. The [comparison](../comparisons/maximum-sum-k-alternatives.md) separates these feasible sets, and the [practice tests](../src/test/java/atlas/window/MaximumSumKPracticeTest.java) use exhaustive split enumeration on small arrays.

## Visual explanation

![Diagram: 1423: maximize picked cards by minimizing the untouched block](../diagrams/maximum-sum-k-card-points-1423.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Take exactly k end cards] --> B[Untouched interval has width n minus k]
 B --> C{Width zero?}
 C -- Yes --> D[All cards chosen: total]
 C -- No --> E[Roll minimum leftover sum]
 E --> F[Score equals total minus minimum]
```

</details>
