# Height Checker, sort ranges before comparing positions

[Sorting chapter](../README.md) | [Repository root](../../README.md) | [Practice](../problem-sets/bucket-contract-practice.md)

[LeetCode 1051](https://leetcode.com/problems/height-checker/) is Easy. The required method returns the number of positions different from the nondecreasing height order. Native height and length ranges are both 1 through 100.

## Baseline and choice

Sort a detached copy with a comparison sort, then count mismatches against the input. This gives O(n log n) sorting time with a typical comparison sort and O(n) copied storage. Exact counting costs O(n+100) and is a simpler native-domain alternative. Here I deliberately use ten ordered ranges to exercise both Value Distribution and Per-Bucket Sorting.

Bucket ID `(height-1)/10` groups 1 through 10, then 11 through 20, and so on. Count, prefix-sum and left-to-right scatter into a new expected array. Insertion-sort each slice with a strict-greater shift. Compare the completed expected array with unchanged original heights.

## Why it works and a dry run

Every height in an earlier interval is below every height in a later interval. Sorting each interval and concatenating therefore produces the same nondecreasing sequence as a full sort. Duplicates are retained and the original input stays available for mismatch counting.

For `[1,1,4,2,1,3]`, all values enter the first bucket. Local insertion produces `[1,1,1,2,3,4]`. Positions 2, 4 and 5 differ, so the answer is three. This example also shows why distribution does not guarantee local order. For `[5,1,2,3,4]`, all five positions differ. Already sorted input returns zero.

## Cost, edges and mistakes

The bound is O(n+10+sum m_j squared), O(n squared) worst case with insertion sorting. Native size is small, but that does not justify relabeling a fixed-ten-bucket algorithm linear for growing n. Extra storage is O(n+10). A crowded reverse bucket demonstrates the worst case. Empty ranges need no local insertions. Subtract one before dividing so height 100 maps to bucket nine, not ten. Never compare against an intermediate distributed array. The full original class below needs no library outside Java.


![Diagram: bucket-height-checker-1051](../diagrams/bucket-height-checker-1051.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Heights: 1, 1, 4, 2, 1, 3"] --> B["All enter height range 1 to 10<br/>Distribution alone leaves inversions"]
 B --> C["Locally sort slice<br/>1, 1, 1, 2, 3, 4"]
 C --> D["Compare with unchanged input<br/>Positions 2, 4, 5 differ"]
 D --> E["Return 3"]
```

</details>

## Java implementation

```java
class Solution {
    public int heightChecker(int[] heights) {
        int n = heights.length, buckets = 10;
        int[] starts = new int[buckets + 1];
        for (int height : heights) starts[(height - 1) / 10 + 1]++;
        for (int b = 1; b <= buckets; b++) starts[b] += starts[b - 1];
        int[] next = starts.clone(), expected = new int[n];
        for (int height : heights) expected[next[(height - 1) / 10]++] = height;
        for (int b = 0; b < buckets; b++) {
            for (int i = starts[b] + 1; i < starts[b + 1]; i++) {
                int key = expected[i], j = i;
                while (j > starts[b] && expected[j - 1] > key) {
                    expected[j] = expected[j - 1]; j--;
                }
                expected[j] = key;
            }
        }
        int mismatches = 0;
        for (int i = 0; i < n; i++) if (heights[i] != expected[i]) mismatches++;
        return mismatches;
    }
}
```

Read the [main note](../notes/09-bucket-sort.md) for the complete distribution and local-sort pipeline. Local oracle checks establish behavior within the tested domains, not online judge acceptance.
