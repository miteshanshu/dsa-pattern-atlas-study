# 1337. The K Weakest Rows in a Matrix

[Official problem](https://leetcode.com/problems/the-k-weakest-rows-in-a-matrix/) | Easy | [Practice route](../problem-sets/multiple-conditions-practice.md) | [Chapter](../README.md) | [Root](../../README.md)

## Recognition and baseline

The output names a primary rank and an exact tie-breaker. Fewer soldiers wins; equal counts use smaller row index. The input has m,n between 2 and 100, and k between 1 and m. Within each row all ones precede zeros.

Scan every cell to count each row. To emit each next answer, scan unused rows and choose the smallest `(count,index)` pair. This direct reference costs O(m*n + k*m), uses O(m) counts and used flags, plus O(k) output. It is useful for verifying the sort and binary-search version independently.

![Diagram: multiple-conditions-1337](../diagrams/multiple-conditions-1337.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Soldier counts by row<br/>2, 4, 1, 2, 5"] --> B["Freeze count and source index<br/>(2,0), (4,1), (1,2), (2,3), (5,4)"]
 B --> C["Sort count up, index up<br/>(1,2), (2,0), (2,3), (4,1), (5,4)"]
 C --> D["First k = 3 indices<br/>2, 0, 3"]
```

</details>

## Find the boundary, freeze the pair

Binary search each row for its first zero. The half-open interval [lo,hi) contains the boundary. A one at mid puts the first zero after mid, so lo becomes mid+1. A zero keeps mid as a possible first zero, so hi becomes mid. When lo==hi, that index is the count of leading ones, including 0 for all-zero rows and n for all-one rows.

Store the count and original index before sorting. The comparator reads frozen pairs, not repeatedly rescanned matrix rows. Sort count ascending and index ascending, then copy the first k indices. No matrix row or outer-array position changes.

For counts `[2,4,1,2,5]`, pairs are `(2,0),(4,1),(1,2),(2,3),(5,4)`. Sorting gives `(1,2),(2,0),(2,3),(4,1),(5,4)`. With k=3 the answer is `[2,0,3]`. The count tie between rows 0 and 3 is decided by their original indices.

## Why it works and what it costs

Each boundary search returns the exact soldier count under the row-sorted promise. The comparator is exactly the problem's weakness relation. The first k sorted pairs therefore identify the first k rows in the required order. Distinct row indices make the final ordering deterministic even when every count ties.

Counting by binary search costs O(m log(n+1)), sorting costs O(m log m), and emitting results O(k). Pair storage and object-array sort workspace are O(m), with O(k) returned output. The matrix is borrowed read-only. Without the ones-before-zeros promise, binary search is invalid; scan each row instead. At these small bounds scanning can be simpler, even though the asymptotic row-search cost is higher.

## Native Java 17


```java
import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        int[][] ranked = new int[mat.length][2];
        for (int row = 0; row < mat.length; row++) {
            int lo = 0, hi = mat[row].length;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (mat[row][mid] == 1) lo = mid + 1;
                else hi = mid;
            }
            ranked[row][0] = lo;
            ranked[row][1] = row;
        }
        Arrays.sort(ranked, Comparator.<int[]>comparingInt(a -> a[0])
                .thenComparingInt(a -> a[1]));
        int[] result = new int[k];
        for (int i = 0; i < k; i++) result[i] = ranked[i][1];
        return result;
    }
}
```


## Hints, edges and checks

Start with the count, retain the row index, and compare the pair in that priority order. Do not return counts instead of indices. Do not compare row index first. Test all-zero and all-one rows, k=1 and k=m, and many equal counts. The native method assumes the valid rectangular binary matrix and k range from the official contract; it is not the general library's input validator.

The actual native file is [here](../judge/multiple-conditions-1337/Solution.java). Tests compare 7000 seeded matrices with independent cell counting and repeated direct selection, the two official examples, and a 100x100 all-zero boundary. Inputs are checked unchanged. The isolated native checker compiles this file separately rather than relying only on its package adapter.
