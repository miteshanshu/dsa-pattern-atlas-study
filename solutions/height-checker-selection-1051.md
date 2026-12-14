# Count expected-position mismatches after selection on a copy

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: Count expected-position mismatches after selection on a copy](diagrams/height-checker-selection-1051.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original: 1 1 4 2 1 3"] --> B["Clone, then selection sort
1 1 1 2 3 4"]
 B --> C["Compare original with expected
Indices 2, 4, 5 differ"]
 C --> D["Return 3
Original stays unchanged"]
```

</details>

[Editable diagram](diagrams/height-checker-selection-1051.mmd) | [SVG](diagrams/height-checker-selection-1051.svg)

[Official Easy 1051](https://leetcode.com/problems/height-checker/) asks for mismatched indices against the nondecreasing expected arrangement. Its exact native starter is `public int heightChecker(int[] heights)` in `class Solution`. Bounds are 1<=n<=100 and 1<=height<=100. The small limit makes a quadratic selection demonstration valid. No online acceptance is claimed.

## Straightforward and chosen approaches

Sort a clone and compare it with the untouched input. A standard library sort is a straightforward alternative. Here I implement suffix-minimum selection explicitly so the lesson's operation remains visible. Sorting the input first would destroy the current positions that the question asks me to compare.

Before each outer pass, the cloned prefix is final and sorted. The suffix scan selects the next minimum, and a guarded exchange extends that prefix without losing any occurrences. Once sorted, the clone is exactly the multiset's nondecreasing arrangement. Counting unequal corresponding positions therefore counts the requested indices. This is not a swap counter.

## Exact original native Java

```java
class Solution {
    public int heightChecker(int[] heights) {
        int[] expected = heights.clone();
        for (int i = 0; i < expected.length - 1; i++) {
            int minimum = i;
            for (int j = i + 1; j < expected.length; j++)
                if (expected[j] < expected[minimum]) minimum = j;
            if (minimum != i) {
                int old = expected[i]; expected[i] = expected[minimum]; expected[minimum] = old;
            }
        }
        int different = 0;
        for (int i = 0; i < heights.length; i++) if (heights[i] != expected[i]) different++;
        return different;
    }
}
```

## Dry run, costs and boundaries

[1,1,4,2,1,3] clones unchanged. The first two 1s are already minimum. At i=2 select the 1 at index 4, giving [1,1,1,2,4,3]. i=3 keeps 2. i=4 exchanges 3 into place, giving [1,1,1,2,3,4]. Compare against the original: positions 2, 4 and 5 differ, so return 3. The input remains [1,1,4,2,1,3].

Selection makes n(n-1)/2 comparisons and at most n-1 swaps. Cloning and final comparison take linear time. Total time is O(n^2), auxiliary space O(n) for the clone. Empty and null inputs are outside the official contract; the standalone adds no invented judge behavior. A singleton and an already sorted array return zero. Equal heights can occupy several identities, but only values at positions matter here. The function never uses height subtraction, so comparison has no overflow risk within or beyond the official value domain.

For the bounded 1..100 domain, frequencies can generate expected order in O(n+100) time and O(100) space. This file does not need that alternative to fit n<=100. Practice [hints](../problem-sets/selection-sort-practice.md), the [minimum-selection guide](../patterns/minimum-selection-scan.md) and [scan/write comparison](../comparisons/selection-scans-swaps-and-stability.md) explain why the answer is not a movement count.
