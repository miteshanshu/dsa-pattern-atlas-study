# 805 Split Array With Same Average

![Diagram: equal average 805 complements](../diagrams/equal-average-805-complements.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 1, 2, 3, 4<br/>n = 4; total = 10"] --> B["Transform n*x minus total<br/>-6, -2, 2, 6"]
 B --> C["Enumerate two halves<br/>Left sums; right sum-to-size bits"]
 C --> D["Left -6 needs right 6<br/>Select original 1 and 4"]
 D --> E["Reject empty and complete unions<br/>This union has size 2, so valid"]
 E --> F["Both side averages are 2.5"]
```

</details>

[Official problem](https://leetcode.com/problems/split-array-with-same-average/) | [Practice](../problem-sets/two-sum-practice.md) | [Complement Lookup](../../patterns/two-sum-complement-lookup.md) | [Repository](../../README.md)

The current Hard statement asks whether all input elements can be split between two nonempty arrays with equal averages. Length is at most 30, and values lie from 0 through 10000. This is a complement-state transfer, not a request for two original indices. Equal values at different positions remain separate selections.

## Exact arithmetic first

Let n be the length and S the total. A selected side with k elements and sum T has the same average as its complement exactly when T*(n-k)=(S-T)*k, which simplifies to n*T=S*k. Therefore transform each value x to n*x-S. A selected subset has transformed sum zero exactly when its average equals S/n. It must contain at least one and fewer than n elements.

No division or floating point is needed. Equal averages can be compared by integer cross products in the oracle, independently of the transformed-state implementation. Current bounds fit comfortably in long, which the implementation uses before multiplication and summation.

## Exhaustive baseline

Enumerate every nonempty proper subset. Scan its selected positions, compute its sum and size, then check the rational equality. This takes O(n*2^n) time and O(1) scalar working state with an integer mask under this bounded n. It is useful for small test inputs but too expensive at n=30. Recording subset sums incrementally can remove the n factor, but still leaves roughly one billion masks.

## Split the search, then match complements

Divide the array into halves of at most 15 values. For each half, enumerate all subset sums of transformed values. Sum[0] is zero. For a nonzero mask, remove its lowest set bit, use that smaller mask's sum and add the one transformed element. The smaller mask has already been computed, so each new sum takes constant arithmetic work.

A left transformed sum L needs right sum -L. Build a right map keyed by sum, with a bitset of attainable subset sizes as its value. Bit k means some right subset of size k has that sum. Multiple masks with the same sum merge their size bits rather than overwrite each other. At most 16 size bits are needed.

For each left mask, retrieve the size bits at its opposite sum. If the left mask is empty, remove the right size-zero bit. If the left mask is complete, remove the right complete-size bit. These are exactly the two unions that select no elements or all elements. Any remaining bit represents a nonempty proper union and therefore a valid partition.

Storing one arbitrary right subset would be unsafe. Its sum might match while its size produces a forbidden union, even though another subset with the same sum is valid. Retaining all attainable sizes is enough because validity depends only on total selected size, not the internal identity of a right subset. No actual partition needs to be returned.

## Why a match is complete and sound

Every subset of the original array has a unique left-mask/right-mask decomposition. Its transformed sum is the sum of those two half sums. If a valid subset exists, its left iteration looks up its right sum, that size bit is present and neither forbidden filter removes it. Conversely, a surviving size bit certifies a real right subset with opposite sum, so the union has sum zero and a permitted size. The transformation then proves equal averages on both nonempty sides.

For [1,2,3,4], the transformed values are [-6,-2,2,6]. The left subset {-6} and right subset {6} match. Their original values are 1 and 4, with average 2.5; remaining 2 and 3 also average 2.5. Empty/empty and complete/complete also have zero sum but are excluded. For [3,1], transformed values are [2,-2]. Only the complete two-element selection reaches zero, so the answer is false. For [0,0], a one-element side is valid and must not be discarded merely because its sum equals the empty subset's sum.

## Complexity and limits

With half sizes a and b, work is O(n+2^a+2^b) expected under hashing, and space is O(2^a+2^b), including both sum arrays and distinct right-map states. At most 2^b distinct sums exist. With balanced halves this is O(2^ceil(n/2)) expected time and space. State collisions may reduce the map size but do not change the worst-case storage bound. BitCount and trailing-zero operations use fixed Java int masks.

The implementation refuses null, returns false for fewer than two elements and refuses lengths over 30 rather than overflowing shifts or attempting unsupported storage. Inputs within the official bounds are not mutated. It does not validate each official value bound because long arithmetic also supports signed int values under the same length limit. Empty and full subsets are generated deliberately and filtered at matching time, not mistaken for valid sides.

Tests compare 3000 random cases with independent exhaustive rational-average enumeration, plus singleton, all-zero length 30, two-element true/false and refusal cases. A separately compiled native class passed another 15000 independent exhaustive-subset oracle cases. This is local validation, not an online acceptance claim. The adapter changes only package and class names.

Revision: derive n*T=S*k, prove the half-mask recurrence, explain why size bits survive equal-sum collisions, and name the two forbidden unions exactly.

## Complete Java implementation

```java
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
class Solution {
    public boolean splitArraySameAverage(int[] nums) {
        Objects.requireNonNull(nums, "nums");
        if (nums.length<2) return false;
        if (nums.length>30) throw new IllegalArgumentException("at most 30 values");
        int n=nums.length, leftSize=n/2, rightSize=n-leftSize;
        long total=0;
        for (int x:nums) total+=x;
        long[] left = sums(nums,0,leftSize,n,total);
        long[] right = sums(nums,leftSize,rightSize,n,total);
        Map<Long,Integer> rightCounts = new HashMap<>();
        for (int mask=0;mask<right.length;mask++) {
            int bit=1<<Integer.bitCount(mask);
            rightCounts.merge(right[mask],bit,(a,b)->a|b);
        }
        for (int mask=0;mask<left.length;mask++) {
            int counts=rightCounts.getOrDefault(-left[mask],0);
            // The empty subset and the complete array are not valid sides.
            if (mask==0) counts &= ~1;
            if (mask==left.length-1) counts &= ~(1<<rightSize);
            if (counts!=0) return true;
        }
        return false;
    }
    private long[] sums(int[] nums,int start,int length,int n,long total) {
        long[] result=new long[1<<length];
        for (int mask=1;mask<result.length;mask++) {
            int bit=Integer.numberOfTrailingZeros(mask);
            result[mask]=result[mask&(mask-1)]+(long)n*nums[start+bit]-total;
        }
        return result;
    }
}
```
