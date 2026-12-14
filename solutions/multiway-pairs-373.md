# Find K Pairs with Smallest Sums from implicit rows

[Sorting chapter](../07-sorting-algorithms/README.md) · [Repository root](../README.md)

[Official Medium 373](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/). The answer contains pairs of values, including repeated value pairs from different index pairs. Here k means requested output count, not number of input arrays.

![Diagram: multiway-pairs-373](../07-sorting-algorithms/diagrams/multiway-pairs-373.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["nums1 = 1, 7, 11; nums2 = 2, 4, 6<br/>Requested pair count = 3"] --> B["Seed implicit row minima<br/>Sums 3 at 0,0; 9 at 1,0; 13 at 2,0"]
 B --> C["Emit pair 1,2 with sum 3<br/>Expose pair 1,4 with sum 5"]
 C --> D["Emit pair 1,4, then pair 1,6<br/>Only row zero advances"]
 D --> E["Three outputs reached, stop<br/>Unchosen heads remain outside answer"]
```

</details>

## Recognise sorted implicit rows

For fixed i, the sequence nums1[i]+nums2[0],nums1[i]+nums2[1],and so on is non-decreasing. Each iforms one sorted row without allocating it. Keep its first unconsumed pair in a min heap. After selecting (i,j), only (i,j+1) becomes eligible in that row.

## Why seed only min(k,m) rows

Let m=nums1.length. If m>k, every omitted i>=k has a minimum pair sum at least as large as the first k row heads. Those kheads are distinct index pairs. Therefore a valid set of k smallest pairs can be chosen entirely from the first k rows. The comparator orders ties by row and column, so its own deterministic prefix also chooses those earlier rows first. Both source arrays must be sorted for this argument.

## Correctness

For every seeded row, the current pair is its smallest unconsumed pair. The minimum heap entry is therefore the next safe pair among seeded rows. Omitting rows does not remove anything needed from the requested prefix by the preceding argument. Each removal outputs one index pair and advances only its row, so no pair is duplicated or skipped inside that prefix.

## Native Java

```java
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

class Solution {
    private record Candidate(int row, int column, long sum) { }
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> result = new ArrayList<>();
        if (k <= 0 || nums1.length == 0 || nums2.length == 0) return result;
        PriorityQueue<Candidate> heads = new PriorityQueue<>(Comparator.comparingLong(Candidate::sum)
                .thenComparingInt(Candidate::row).thenComparingInt(Candidate::column));
        for (int r = 0; r < Math.min(k, nums1.length); r++)
            heads.offer(new Candidate(r, 0, (long) nums1[r] + nums2[0]));
        while (result.size() < k && !heads.isEmpty()) {
            Candidate next = heads.remove(); int r = next.row(), c = next.column();
            result.add(List.of(nums1[r], nums2[c]));
            if (c + 1 < nums2.length)
                heads.offer(new Candidate(r, c + 1, (long) nums1[r] + nums2[c + 1]));
        }
        return result;
    }
}
```

[Standalone class](../07-sorting-algorithms/judge/multiway-373/Solution.java). [Compiled adapter](../07-sorting-algorithms/src/main/java/atlas/sorting/adapters/multiway373/Solution.java). Cast before addition so full-int sums are represented in long, rather than overflowing before conversion.

## Dry run

nums1=[1,7,11],nums2=[2,4,6],k=3. Seed sums 3 at (0,0),9 at (1,0),13 at (2,0). Remove 3 and expose 5 at (0,1). Remove 5 and expose 7 at (0,2). Remove 7 and row 0 is exhausted. Stop after 3 outputs, giving [[1,2],[1,4],[1,6]]. Heap entries 9 and 13 do not belong to the requested prefix.

## Complexity

Let h=min(k,m), with official k>=1 and nonempty arrays. Seeding takes O(h log(1+h)), and at most k outputs each use one removal and one replacement. Time is O((h+k) log(1+h)), often written O(k log(1+h)) because h<=k. Auxiliary heap space is O(h), returned pairs O(k). No O(mn) matrix is materialised. Native code trusts sorted input and does not scan the arrays to verify it.

## Edge cases and mistakes

Duplicates remain separate pair occurrences. For nums1=[1,1,2],nums2=[1,2,3],k=2,return [[1,1],[1,1]]. Do not use a set of value pairs. Do not seed every pair. Do not add both right and down neighbors without a visited scheme; this row-frontier method advances only right. The code harmlessly returns empty for empty input or nonpositive k, beyond official constraints, and stops if the queue exhausts. That is not permission to pass unsorted arrays.

## Verification and alternatives

The [tests](../07-sorting-algorithms/src/test/java/atlas/sorting/MultiwayNativeTest.java) enumerate the entire small product as an independent oracle, sort by long sum/row/column, and compare every returned pair. A full-product sort is useful as that oracle but expensive for official dimensions. [Practice hints](../07-sorting-algorithms/problem-sets/multiway-practice.md), [one-head guide](../07-sorting-algorithms/patterns/one-head-per-source.md) and [main note](../07-sorting-algorithms/notes/13-merge-k-sorted-arrays.md) explain the shared invariant.
