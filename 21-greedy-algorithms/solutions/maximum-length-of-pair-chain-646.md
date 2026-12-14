[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 646. Maximum Length of Pair Chain

## The statement

Every pair has a left and a right end with the left smaller. A pair may follow another only when its left end is strictly greater than the other's right end, and a chain is a sequence of pairs where each follows the one before. Return the length of the longest chain that can be built, using any of the pairs in any order.

## Hints

1. A pair contributes only the time it frees, so the pair that frees the most is the one that ends first.
2. Sorting by the right end and taking every pair whose left end is past the last taken gives the longest chain.
3. The comparison is strict here: a pair that starts exactly where another ends cannot follow it.

## The solution

```java
package atlas.greedy;

import java.util.Arrays;

/** LeetCode 646. Maximum Length of Pair Chain. */
public final class Q646 {

    private Q646() {
    }

    /**
     * Returns the longest chain of pairs, where a pair may follow another only when its left end is
     * strictly past the other's right end.
     *
     * <p>The reading is the row's: sorting by the right end and taking every pair whose left end is
     * past the right end of the last taken gives the longest chain, because a pair that ends earlier
     * leaves at least as much room for the rest as any pair that starts at the same point.</p>
     */
    public static int findLongestChain(int[][] pairs) {
        int[][] byRight = pairs.clone();
        Arrays.sort(byRight, (one, other) -> Integer.compare(one[1], other[1]));
        int last = Integer.MIN_VALUE;
        int chain = 0;
        for (int[] pair : byRight) {
            if (pair[0] > last) {
                chain++;
                last = pair[1];
            }
        }
        return chain;
    }
}
```

## What it costs

The sort costs the pairs times the logarithm of the pairs and the pass after it is one look per pair, so the reading is the sort. No table is needed, because the question is a count and every pair is worth the same.

## On the official examples

- The pairs 1 to 2, 2 to 3 and 3 to 4 give a chain of 2, because 2 to 3 cannot follow 1 to 2.
- The pairs 1 to 2, 7 to 8 and 4 to 5 give a chain of 3.

## Why this comparison is strict

This problem says a pair follows another only when its left end is strictly past the other's right end, so a shared boundary breaks the chain. The activity reading of this row allows an activity to start exactly when another ends, so the same sort is used with a different comparison, and that one character is the whole difference between the two problems.

![Diagram: sort by the right end and chain](../diagrams/asl-solution-646.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the pairs by their right end] --> B[Take a pair past the last right end]
  B[Take a pair past the last right end] --> C[The comparison is strict]
  C[The comparison is strict] --> D[Count the pairs taken]
```

</details>

## Where to read next

- [Sort by Ending Time](../../patterns/sort-by-ending-time.md)
- [Maximum Profit in Job Scheduling](maximum-profit-in-job-scheduling-1235.md)
- [The row that teaches the reading](../notes/02-activity-selection.md)
