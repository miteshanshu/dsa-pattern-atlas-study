# Keep the current line before building expected order

[Sorting Algorithms](../07-sorting-algorithms/README.md) | [Repository](../README.md)

![Diagram: Keep the current line before building expected order](diagrams/height-checker-1051.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original heights
1 1 4 2 1 3"] --> B["Clone before sorting
Keep original unchanged"]
 B --> C["Bubble-sort the copy
1 1 1 2 3 4"]
 C --> D["Compare corresponding indices"]
 D --> E["Indices 2 4 5 differ
Return 3 not swap count"]
```

</details>

[Editable diagram](diagrams/height-checker-1051.mmd) | [SVG](diagrams/height-checker-1051.svg)

[Official 1051, Height Checker](https://leetcode.com/problems/height-checker/) asks for indices different from nondecreasing height order. Its native Java entry is `public int heightChecker(int[] heights)`. Length is 1 through 100 and heights are 1 through 100, so a small quadratic demonstration fits.

## Reason from the output

I need the current line and sorted sequence at the same time. Clone the array, bubble-sort the clone, then compare corresponding indices. A swap count measures something else. Sorting the original and comparing it with itself would incorrectly return zero.

For [1,1,4,2,1,3], expected order is [1,1,1,2,3,4]. Positions 2, 4 and 5 differ, giving 3. [5,1,2,3,4] differs everywhere, giving 5. Already ordered input gives 0.

## Exact standalone

```java
/** Official valid inputs: 1..100 heights, length 1..100. */
class Solution {
    public int heightChecker(int[] heights) {
        int[] expected = heights.clone();
        int bound = expected.length - 1;
        while (bound > 0) {
            int lastExchange = 0;
            for (int j = 0; j < bound; j++) {
                if (expected[j] > expected[j + 1]) {
                    int value = expected[j];
                    expected[j] = expected[j + 1];
                    expected[j + 1] = value;
                    lastExchange = j;
                }
            }
            bound = lastExchange;
        }
        int mismatches = 0;
        for (int i = 0; i < heights.length; i++) {
            if (heights[i] != expected[i]) mismatches++;
        }
        return mismatches;
    }
}
```

The [judge file](../07-sorting-algorithms/judge/height-checker-1051/Solution.java) is exactly this class. It compiles independently with the official signature. The solution uses no built-in sorting.

## Proof and cost

Adjacent exchanges preserve the copy's multiset. The pass invariant sorts that copy. Numeric heights have one unique nondecreasing sequence, even if equal-height students have different identities. Comparing the current and expected values counts exactly the requested mismatching indices.

Worst-case sorting takes O(n squared), plus O(n) copying and comparison work. Sorted input takes O(n) total time. The copy requires O(n) extra space. Sorting the copy in place does not remove that allocation. The input stays unchanged.

## Independent checks

The exact standalone passed 102658 local cases against an independently sorted-copy/mismatch oracle. These include exhaustive lengths 1 through 7 over heights 1 through 5, 5000 seeded arrays throughout official limits, and all three official examples. Every case also checks the input stayed unchanged. This is not an online acceptance claim.

This practises [repeated adjacent passes](../patterns/repeated-sorting-passes.md) and preserving input for a positional answer. See [practice](../problem-sets/bubble-sort-practice.md) for limits requiring another algorithm, and the [main note](../07-sorting-algorithms/notes/01-bubble-sort.md) for the full library and trace.
