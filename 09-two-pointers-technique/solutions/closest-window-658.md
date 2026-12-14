# 658: remove the worst endpoint

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Contract and baseline

The [official problem](https://leetcode.com/problems/find-k-closest-elements/) supplies a sorted array, valid k between 1 and n, and target x. Rank values by absolute distance to x, then by their value. Return the chosen occurrences in ascending order. Example `[1,2,3,4,5]`, k 4, x 3 returns `[1,2,3,4]`. Current second example `[1,1,2,3,4,5]`, k 4, x-1 returns `[1,1,2,3]`.

A direct baseline ranks a copy by `(distance,value)`, takes k entries, then sorts those chosen values. It takes O(n log(n+1)) time and linear storage, including the copy and output. It works without sorted input, unlike endpoint trimming.

## Eliminate one worst candidate

In any sorted interval, distance from x has no strict interior maximum above both endpoints. A farthest occurrence is at an endpoint. If endpoint distances differ, remove the farther one. At least k other candidates remain while the interval is too large, so discarding a worst candidate cannot worsen the best k values. If the endpoint distances tie, discard the right value because the official rank prefers the smaller value. When values themselves tie, either occurrence gives the same returned value.

Repeat until exactly k occurrences remain. This establishes existence of a contiguous optimal value window, not uniqueness of selected indices among identical duplicates. The survivor interval is already sorted. Copying it gives the required output without sorting again. Each removal shrinks its size by one, so termination takes n-k removals.

## Native implementation

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int left = 0, right = arr.length - 1;
        while (right - left + 1 > k) {
            long a = Math.abs((long) arr[left] - x);
            long b = Math.abs((long) arr[right] - x);
            if (a > b) left++;
            else right--;
        }
        List<Integer> result = new ArrayList<>(k);
        for (int i = left; i <= right; i++) result.add(arr[i]);
        return result;
    }
}
```

[Native source](../judge/closest-window-658/Solution.java) and [exact test adapter](../src/main/java/atlas/twopointers/adapters/magnitudes/ClosestWindowSolution.java) differ only in package and outer class name. Arithmetic widens before subtraction/abs. Official bounds would fit int differences, but widening keeps the comparison safe if reused with larger int values. The native class trusts the official preconditions. The checked library also validates sortedness, accepts k 0 and empty input, and rejects k outside 0..n.

## Dry run and costs

At x 3, ends 1 and 5 both have distance 2. Remove 5 and stop at four values. Changing `>` to `>=` would remove 1 and violate the value tie-break. With all equal values, removals preserve the required occurrence count. If x lies outside the array, the farther end is repeatedly removed and the nearest edge survives. If k=n, there are no removals, but writing n returned values still costs Theta(n).

The native method takes Theta(n-k+k)=Theta(n) time, k boxed output values and constant workspace beyond the result. The checked library has an additional linear validation pass and an int-array result. A binary-search-window alternative can use O(log(n-k+1)+k) time under trusted sortedness; it is a different search proof, not a claimed property of this loop.

Tests compare distance/value ranking against endpoint removal, exercise current examples, duplicates, targets beyond the ends, every kfor many arrays, full-int differences in the checked API and input preservation. Do not transfer this rule to unsorted data or to a task asking for squared values of every element.

## Diagram

![Diagram: 658: remove the worst endpoint](../diagrams/closest-window-658.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["1 2 3 4 5<br/>target 3 keep 4"] --> B["Endpoint distances<br/>2 equals 2"]
 B --> C["Tie prefers smaller value<br/>discard right 5"]
 C --> D["Four survivors<br/>1 2 3 4"]
 D --> E["Copy surviving interval<br/>already sorted"]
```

</details>

[Diagram source](../diagrams/closest-window-658.mmd) | [Practice](../problem-sets/magnitude-practice.md)
