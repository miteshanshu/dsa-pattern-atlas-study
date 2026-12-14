# Wave Array: sorted input and the tie-breaking contract

[Practice](../07-sorting-algorithms/problem-sets/wave-practice.md) | [Wave note](../07-sorting-algorithms/notes/16-wave-zigzag-sorting.md) | [Repository](../README.md)

[Official practice](https://www.geeksforgeeks.org/problems/wave-array-1587115621/1), currently Medium, checked 25 November 2026. The current Java starter is `void sortInWave(int[] arr)`. The input is already sorted ascending. The statement requests in-place peak-first non-strict order and calls for the lexicographically smallest answer. Three current examples are `[1,2,3,4,5]`, `[2,4,7,8,9,10]` and `[1]`. Older excerpts name Easy and `convertToWave(n,arr)`; they are not the current starter.

For distinct sorted values, the smallest feasible first value is the second-smallest: it needs a smaller right neighbor, and the smallest value cannot be a peak over a distinct neighbor. The second position can then use the smallest. Remove those two ranks and repeat. This yields adjacent pair swapping. Previous peaks remain valid because later pairs contain larger ranks. Its time is O(n) and state O(1).

The current statement no longer excludes duplicates, so the proof must include equality. Let the two smallest remaining values be x and y, with x <= y. If x < y, a first peak equal to x has no available value at most x for its right neighbor, so y is the smallest feasible first value. Its smallest right neighbor is x. If x == y, x is itself the smallest feasible first value and another x is the smallest second value. In both cases, the smallest feasible first pair is [y,x]. Every value left for the suffix is at least x, so the boundary from this pair's valley to the suffix's first peak is safe. The same argument repeats on the sorted remaining multiset. A final singleton is harmless. This proves adjacent pair swapping is lexicographically smallest even with duplicates.

For [1,1,2,3], the first pair stays [1,1], then the remaining pair becomes [3,2], giving [1,1,3,2]. Keeping [1,1,2,3] would fail its final downward edge. Equal values do not justify skipping the later pair. An independent exhaustive check over all sorted multisets through length eight on four distinct values compared the construction with every valid distinct permutation, including equality-heavy cases.

![Diagram: Sorted pair construction](../07-sorting-algorithms/diagrams/wave-gfg.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted input: 1, 1, 2, 3"] --> B["Smallest feasible first pair<br/>Second-smallest then smallest: 1, 1"]
 B --> C["Repeat on remaining sorted values<br/>Next pair: 3, 2"]
 C --> D["Peak-first wave: 1, 1, 3, 2<br/>Smallest lexicographic result"]
```

</details>

```java
class Solution {
    public void sortInWave(int[] arr) {
        for (int i = 0; i < arr.length - 1; i += 2) {
            int held = arr[i]; arr[i] = arr[i + 1]; arr[i + 1] = held;
        }
    }
}
```

The three official examples and seeded sorted inputs verify wave shape, multiset preservation and the exact pair-swap transformation. The exchange proof above settles lexicographic minimality with duplicates; the exhaustive independent oracle checks it on bounded cases. No online judge acceptance is claimed.
