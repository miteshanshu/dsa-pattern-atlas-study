# 719: rank a multiset without listing it

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## This is not endpoint square selection

The [official problem](https://leetcode.com/problems/find-k-th-smallest-pair-distance/) asks for the kth smallest distance among index pairs i<j. It does not ask for the kth distinct distance. Input is not promised sorted. Examples `[1,3,1]`, rank 1 returns 0; `[1,1,1]`, rank 2 returns 0; `[1,6,1]`, rank 3 returns 5.

The direct baseline enumerates all n(n-1)/2 distances, sorts them, and reads rank-1. It is a useful small-input oracle, but uses Theta(n²) storage and O(n² log(n+1)) time. This is why the Hard exercise changes state rather than forcing the square-emission loop onto pairs.

## Count at a distance threshold

Sort a private copy. For a fixed right index and nonnegative distance d, move left until `sorted[right]-sorted[left] <= d`. Every earlier index from left through right-1 is a valid partner. Earlier indices below left are too far. Add right-left, not 1 and not right-left+1. That counts each unordered index pair once and excludes self-pairs.

As right increases, the first valid partner cannot move left: a larger right value cannot make a previously-too-small value close enough. Both boundaries move at most n times in one count sweep. The nested while loop therefore gives linear total movement, not quadratic rescanning. Duplicate values produce distance 0 pairs normally. A long accumulator also supports the larger checked library's pair counts.

## Search a value, not an array index

Let count(d) be the number of pair distances at most d. Increasing d can only add qualifying pairs, so `count(d) >= k` is monotone. The distance range is 0 through the sorted spread. At the upper bound every pair qualifies. Binary search the smallest passing distance: on a passing mid keep it with high=mid; otherwise low=mid+1.

The first passing integer is a real pair distance. If it were not, moving one step lower would not remove any pair and would still pass, contradicting minimality. This also handles gaps and repeated distances. With zero spread, low equals high and no count sweep is needed after sorting. There is still copy/sort work.

## Native implementation

```java
import java.util.Arrays;

class Solution {
    public int smallestDistancePair(int[] nums, int k) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int low = 0, high = sorted[sorted.length - 1] - sorted[0];
        while (low < high) {
            int middle = low + (high - low) / 2;
            long count = 0;
            int left = 0;
            for (int right = 0; right < sorted.length; right++) {
                while (sorted[right] - sorted[left] > middle) left++;
                count += right - left;
            }
            if (count >= k) high = middle;
            else low = middle + 1;
        }
        return low;
    }
}
```

[Native source](../judge/pair-distance-719/Solution.java), [exact adapter](../src/main/java/atlas/twopointers/adapters/magnitudes/PairDistanceSolution.java) and [full-int library](../src/main/java/atlas/twopointers/PairDistanceRanks.java) are separate. The native implementation uses int differences under the official 0..1000000 value bounds. The library widens before subtracting, returns long distance, accepts long rank, validates rank against the index-pair count, and preserves the input by cloning before sorting. Full-int spread can reach 4294967295, too large for int.

## Dry run and accounting

For sorted `[1,1,6]` and rank 3, search 0..5. At mid 2, the duplicate pair qualifies, but neither pair to 6 does, so count 1 moves low to 3. Mid 4 still counts 1, moving low to 5. Return 5. At distance 5, the contributions for right 0,1,2 are 0,1,2, giving all three pairs.

Let W be the nonnegative spread. Sorting and copying plus repeated sweeps cost O(n log(n+1)+n log(W+1)) time. The clone takes Theta(n) storage; sorting may add implementation workspace. Do not call this version constant-space because only the counter uses a few scalars. On the full-int library domain there are at most 32 distance-search iterations, but that numeric bound does not remove sorting or allocation costs.

Tests enumerate every pair distance for tiny/random inputs, check every rank, compare threshold counts, cover duplicates and full-int endpoints, reject invalid ranks, and test 4999950000 equal-value pairs in a 100000 element array without materializing them. Native official examples and valid-range random checks pass locally. No online verdict is claimed.

This exercise connects ordered distances, windows and answer search. It does not complete their later source rows. The [comparison](../comparisons/magnitude-or-count.md) keeps that distinction visible.

## Diagram

![Diagram: 719: rank a multiset without listing it](../diagrams/pair-distance-719.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Private sorted copy<br/>1 1 6"] --> B["Threshold 0<br/>right contributions 0 1 0"]
 B --> C["Count 1<br/>not enough for rank 3"]
 C --> D["Threshold 5<br/>right contributions 0 1 2"]
 D --> E["Count 3<br/>first passing distance 5"]
```

</details>

[Diagram source](../diagrams/pair-distance-719.mmd) | [Practice](../problem-sets/magnitude-practice.md)
