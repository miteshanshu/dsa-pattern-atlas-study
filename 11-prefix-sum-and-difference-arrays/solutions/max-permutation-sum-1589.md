# Solution: Maximum Sum Obtained of Any Permutation (1589)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1589](../diagrams/diffarray-solution-1589.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Coverage frequency of each index"] --> B
 B["Sort frequencies and values"] --> C
 C["Pair largest with largest"] --> D
 D["Total modulo 1e9 + 7"]
```

</details>


## Problem and contract

[Problem 1589](https://leetcode.com/problems/maximum-sum-obtained-of-any-permutation/) gives an array and range requests, lets any permutation of the array be placed, and asks for the largest total of the request sums, modulo `10^9 + 7`. Official examples: `[1, 2, 3, 4, 5]` with requests `[[1, 3], [0, 1]]` gives 19, `[1, 2, 3, 4, 5, 6]` with requests `[[0, 1]]` gives 11, and `[1, 2, 3, 4, 5, 10]` with requests `[[0, 2], [1, 3], [1, 1]]` gives 47. Official constraints: `1 <= n <= 10^5`, `0 <= nums[i] <= 10^5`, `1 <= requests.length <= 10^5`, each request an inclusive `[start, end]` inside the array.

## Approach

The total regroups by index: index `i` contributes its placed value times the number of requests covering it. The coverage frequencies come from one difference-array batch, and the placement is then a pairing problem: a swap argument shows the largest value belongs at the largest frequency, so sorting both and pairing them in order is optimal. A product of a frequency and a value reaches 10^10, so the multiplication and the running total stay in `long`, and the modulo is applied to the final sum.

## Native code

```java
/** Standalone solution: coverage frequencies from a difference array, largest value paired with largest frequency. */
public final class MaxPermutationSum {
    public int maxSumRangeQuery(int[] nums, int[][] requests) {
        int n = nums.length;
        long[] diff = new long[n + 1];
        for (int[] r : requests) {
            diff[r[0]]++;
            diff[r[1] + 1]--;
        }
        long[] cover = new long[n];
        long run = 0;
        for (int i = 0; i < n; i++) {
            run += diff[i];
            cover[i] = run;
        }
        java.util.Arrays.sort(cover);
        int[] sorted = nums.clone();
        java.util.Arrays.sort(sorted);
        long total = 0;
        for (int i = 0; i < n; i++) total += cover[i] * sorted[i];
        return (int) (total % 1000000007L);
    }
}
```

## Complexity

O(n + q) time for the batch and the walk, O(n log n) for the two sorts, and O(n) space for the marks and the frequencies. The sort dominates.

## What was tested

The official examples above. Against a direct walk that counts coverage index by index and then applies the same proven pairing, on 30000 random cases from a separate harness and on 2000 random batches inside the module tests, and on a full input of length 10^5 with 10^5 requests against the main class. The oracle shares the pairing step with the class, since the pairing is the proven optimal answer, and differs in the coverage computation this row teaches.

## Mistakes to avoid

- Trying permutations: the placement never needs to be built, because only the pairing of values with frequencies matters.
- Reducing modulo before the products: frequencies and values reach 10^5, a product reaches 10^10, and the total reaches past 10^15, so everything before the final reduction lives in `long`.
- Pairing without sorting both sides: the largest value must meet the largest frequency, which needs the frequencies sorted, not just the values.
