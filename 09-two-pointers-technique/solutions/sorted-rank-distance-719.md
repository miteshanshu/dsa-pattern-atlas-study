# 719. Find K-th Smallest Pair Distance

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/20-pair-difference-problems.md)

![Diagram: pair-distance-719](../diagrams/sorted-rank-distance-719.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Index distances 0,2,2; rank 2"] --> B["Threshold 1 counts 1 pair"]
 B --> C["Count below rank; low 2"]
 C --> D["First true threshold 2"]
 D --> E["Return distance, not kth distinct gap"]
```

</details>

[Official problem](https://leetcode.com/problems/find-k-th-smallest-pair-distance/) | [Hints](../problem-sets/pair-difference-practice.md)

## Preserve multiplicity in the rank

The official problem is Hard. n is 2..10000, values 0..10^6 and k is 1..n(n-1)/2. Return the kth smallest absolute distance over i<j. Repeated distances appear repeatedly. The Java method returns int because the largest official distance is 10^6.

A baseline lists all n(n-1)/2 gaps, sorts them and takes index k-1. It costs O(n^2 logn) time and O(n^2) storage. The optimized method sorts only the original values, then binary searches a numeric threshold. Its [full boundary proof](../explanations/ranked-pair-distance-boundary.md) explains why cumulative count, rather than exact-gap count, is monotone.

For a fixed right, advance left while a[right]-a[left]>D. All positions[left,right) then give valid pairs, so add right-left. The left boundary never moves backward as right grows. Each pair is counted once at its right endpoint. If the count is at least k, move the high bound to D; otherwise move low to D+1. The initial spread accepts all pairs. Termination identifies the first accepting distance.

For [1,3,1],k 2, sorted values [1,1,3] give pair distances 0,2,2. Middle 1 accepts only one pair, so low becomes 2 and returns 2. Rank 3 also returns 2. A set of distances would lose that distinction.

## Complete ordinary Java

```java
import java.util.Arrays;

class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int low = 0, high = a[a.length - 1] - a[0];
        while (low < high) {
            int middle = low + (high - low) / 2;
            long count = 0;
            int left = 0;
            for (int right = 0; right < a.length; right++) {
                while ((long) a[right] - a[left] > middle) left++;
                count += right - left;
            }
            if (count >= k) high = middle;
            else low = middle + 1;
        }
        return low;
    }
}
```

The [adapter](../src/main/java/atlas/twopointers/adapters/p719/PairDistance719.java) differs only in package/outer class. Input is cloned and sorted once. Each threshold scan is O(n), so total time is O(n log n + n log(R+1)), where R<=10^6 is spread. Auxiliary storage is O(n) for the copy, not quadratic. A zero spread skips the binary loop. Counts use long even though the current official maximum pair count 49,995,000 fits int.

The ordinary class relies on valid official rank and nonempty length. The checked [core](../src/main/java/atlas/twopointers/PairDifferences.java) validates long rank and handles full-int spread safely. Independent tests enumerate every distance for small arrays, include duplicate zeros and check maximum official length/rank and no caller writes. No online verdict is claimed.
