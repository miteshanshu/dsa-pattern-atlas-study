# Original solution for 1539

[Searching](../06-searching-algorithms/README.md) | [Repository](../README.md)

![Diagram: Original solution for 1539](diagrams/kth-missing-positive-1539.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["low 0 high length"] --> B["low less than high?"]
 B -->|yes| C["Read real middle
missing is arr middle minus middle minus 1"]
 C --> D["missing at least k?"]
 D -->|yes| E["high becomes middle"]
 D -->|no| F["low becomes middle plus 1"]
 E --> B
 F --> B
 B -->|no| G["return k plus low"]
```

</details>

The exact [official 1539 problem](https://leetcode.com/problems/kth-missing-positive-number/) gives strictly increasing positive values. This standalone program uses its official int signature and narrower limits. It does not import the repository's generic library or add validation that changes the query cost.

## Original Java solution

```java
class Solution {
    public int findKthPositive(int[] arr, int k) {
        int low = 0, high = arr.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            int missing = arr[middle] - middle - 1;
            if (missing >= k) high = middle;
            else low = middle + 1;
        }
        return k + low;
    }
}
```

[Exact judge file](../06-searching-algorithms/judge/kth-missing-1539/Solution.java). At every step, real indices below low have missing count below k and real indices at least high have count at least k. The middle lies in [0,n), so arr[middle] is safe. At least one candidate index is removed each round. The missing count can stay flat or jump over k; neither breaks the threshold predicate.

At the final boundary b, exactly b stored values precede the selected missing positive. The result is k+b. If the left neighbor exists, its count<k gives arr[b-1]<k+b. If the right neighbor exists, its count>=k gives arr[b]>k+b. Thus the result is absent and its count of missing positives is exactly k. The two absent-neighbor cases cover answers before the array and beyond its end.

## Cost and numeric bounds

Time is O(log(n+1)) and auxiliary space O(1). The official n, k<=1000 bound puts the result at most 2000, so int addition is safe here. The [generic library](../06-searching-algorithms/src/main/java/atlas/searching/MissingPositiveSearch.java) intentionally returns long for its wider positive-int rank and value domain. It also separates linear validation/copy from trusted query cost.

## Validation independent of the formula

The exact standalone was compiled separately and passed 108284 cases. Its harness enumerates actual missing positives rather than calling the binary formula or the library. It tests every nonempty subset of 1..12 for ranks 1..24, 10000 seeded official-domain arrays, official examples and maximum official boundaries. Each input array is checked unchanged.

The repository tests add all small subsets including empty input, 5000 seeded wide-value arrays, large long answers, exact probe replay, boundary/rank certificates, invalid snapshots and input ownership. The [trace](../worked-examples/kth-missing-five-probes.md) uses the program's own half-open convention. No online acceptance is claimed. Return to [practice](../problem-sets/kth-missing-positive.md), [pattern](../patterns/searching-missing-count-boundary.md) or [main lesson](../06-searching-algorithms/notes/15-find-kth-missing-positive.md).
