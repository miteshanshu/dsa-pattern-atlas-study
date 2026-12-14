# Interval List Intersections, expire the earlier end

[Chapter](../README.md) | [Repository](../../README.md)

[Official 986](https://leetcode.com/problems/interval-list-intersections/) is Medium and free. The Java starter returns int[][] from intervalIntersection(int[][] firstList,int[][] secondList). Each list has at most 1000 closed intervals, sorted and pairwise disjoint within that list, with starts strictly below ends and coordinates up to 10^9. At least one input list is nonempty. The native class trusts these official conditions.

## Start with every pair

Compare every first interval with every second interval. Let lo=max(starts),hi=min(ends). If lo<=hi, emit [lo,hi]. The input promises make each emitted overlap a valid component. This is O(mn+m+n) including handling empty inputs, with O(r) returned rows. It is the independent test oracle, not the optimized algorithm.

## Why an endpoint can expire

For current intervals A and B, suppose A.end<B.end. Every later B interval starts strictly after B.end, so it starts after A.end. A cannot overlap any future B. Advancing A loses nothing, even when current overlap was empty. Symmetrically advance B when its end is earlier. When ends match, neither can overlap any later counterpart, so both can advance.

The unprocessed suffixes contain all possible remaining overlaps. Every iteration retires at least one interval, so there are at most m+n-1 pair comparisons while both lists are nonempty. Internal disjointness matters. With overlapping intervals inside a list, duplicate/overlapping output components and missed combinations need a different specification or normalization first.

## Java 17

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<int[]> result = new ArrayList<>();
        int i = 0, j = 0;
        while (i < firstList.length && j < secondList.length) {
            int lo = Math.max(firstList[i][0], secondList[j][0]);
            int hi = Math.min(firstList[i][1], secondList[j][1]);
            if (lo <= hi) result.add(new int[] {lo, hi});
            if (firstList[i][1] < secondList[j][1]) i++;
            else if (firstList[i][1] > secondList[j][1]) j++;
            else { i++; j++; }
        }
        return result.toArray(new int[result.size()][]);
    }
}
```

## Trace one official input

A=[[0,2],[5,10],[13,23],[24,25]], B=[[1,5],[8,12],[15,24],[25,26]]. Start with [0,2] and [1,5], emit [1,2] and retire A. Next [5,10] and [1,5] touch at 5, emit [5,5] and retire B. The next pairs emit [8,10],[15,23],[24,24],[25,25]. Note that singleton output intervals are valid even though official input intervals have positive length.

The second official example has a nonempty A and empty B, returning [] without entering the loop. Equal-end cases advance both; no duplicate intersection is created. Every emitted row is newly allocated and inputs remain unchanged.

## Complexity and common mistakes

O(m+n) time and O(r) result storage plus O(r) temporary row references in the ArrayList. The conversion creates the outer int[][] reference array; do not describe this implementation as O(1) total extra memory when output can grow. Scalar cursor state is constant. Coordinates are compared and bounded with min/max, never subtracted, so no arithmetic overflow is introduced.

Using lo<hi would drop closed endpoint touches. Advancing by smaller start does not prove an interval expired. Merging overlapping ranges inside one input is a different operation. [The practice hints](../problem-sets/merge-frontier-practice.md) and [comparison](../comparisons/merge-frontiers-versus-other-pointers.md) make these distinctions explicit. No online verdict is claimed.


## Diagram

![Diagram: interval-overlap-986](../diagrams/interval-overlap-986.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A interval and B interval"] --> B["lo = later start<br/>hi = earlier end"]
 B --> C["If lo <= hi<br/>Emit fresh overlap row"]
 C --> D["Expire earlier-ending interval<br/>Equal ends expire both"]
 D --> E["Continue while both lists remain"]
```

</details>
