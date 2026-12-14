# Inversion counts and right-smaller practice

[Arrays](../04-arrays/README.md) | [Count Inversions](../04-arrays/notes/32-count-inversions.md) | [Root](../README.md)

The first task is the direct total-count problem. The second keeps each earlier endpoint's contribution instead of summing it. Their input and output shapes are different, even though both use the strict relation i < j and a[i] > a[j]. Statements and metadata were checked on 24 November 2026. Difficulty is only stated where the judge supplies it.

## Direct practice, SPOJ INVCNT: Inversion Count

[Official problem](https://www.spoj.com/problems/INVCNT/). SPOJ did not display an Easy/Medium/Hard label in the fetched statement. I do not assign it one. The input has test cases and an array of distinct positive integers, n at most 200000 and each value at most 10^7. Output one inversion count per test case. Blank lines are whitespace, not data records.

This practises Modified Merge Sort and Fenwick Tree counting. The standalone solution uses merge counting. General helpers also support duplicate and negative values, which is a broader contract than this statement requires. The count can reach 19999900000 when n=200000, so a long total is necessary. The maximum array value is not the bound on the answer.

### Hints in increasing detail

1. First count pairs with nested loops and use it to check small examples.
2. Split by original positions. Count left-only, right-only and crossing pairs separately.
3. When sorted right's front is strictly smaller than sorted left's front, add every unmerged left value. Then consume that right front.

### Original solution and dry run

Input [3,1,2] has pairs (3,1) and (3,2), so output 2. Input [2,3,8,6,1] has five inversions. The merge helper returns a long and does not mutate the supplied array. The parser ignores whitespace, checks premature EOF and accepts the nonnegative integers in this judge contract. It is not a general signed-integer parser. The complete [ordinary Main.java](../04-arrays/judge/inversion-spoj/Main.java) includes the helper and standard-library imports, so it can compile independently. The repository entry point below uses the compiled helper class.

```java
package atlas.arrays;

import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;

/** Complete SPOJ INVCNT stdin/stdout shape. Whitespace, including blank lines, is ignored. */
public final class InversionCountInput {
    private InversionCountInput() { }

    public static void main(String[] args) throws IOException {
        FastInput in = new FastInput();
        int tests = in.nextInt();
        StringBuilder output = new StringBuilder();
        for (int t = 0; t < tests; t++) {
            int n = in.nextInt();
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = in.nextInt();
            output.append(InversionCounts.byMergeSort(values)).append('\n');
        }
        System.out.print(output);
    }

    private static final class FastInput {
        private final BufferedInputStream input = new BufferedInputStream(System.in);

        private int nextInt() throws IOException {
            int c;
            do {
                c = input.read();
                if (c < 0) throw new EOFException("Expected another integer");
            } while (c <= ' ');
            int value = 0;
            while (c > ' ') {
                if (c < '0' || c > '9') throw new IOException("Expected nonnegative integer");
                value = Math.addExact(Math.multiplyExact(value, 10), c - '0');
                c = input.read();
            }
            return value;
        }
    }
}
```

The merge work uses O(n log(n+1)) time and O(n) auxiliary arrays per test. The output builder retains O(t) count strings across t test cases, in addition to those arrays. A streaming writer could avoid that accumulation; this version does not claim constant output storage. Integer parse arithmetic is checked, though official values are within int. The test count and array length are trusted to meet the problem's bounds, not a hostile-input allocation protocol.

## Hard, LeetCode 315: Count of Smaller Numbers After Self

[Official problem](https://leetcode.com/problems/count-of-smaller-numbers-after-self/). Current metadata identifies 315, Hard, not paid-only. The signature is `public List<Integer> countSmaller(int[] nums)`. The length is 1 through 100000 and values range from -10000 through 10000. Return counts[i], the number of strictly smaller elements at later indices. The result is not the scalar sum.

### Hints in increasing detail

1. Start from the last item. It has no later positions.
2. Retain frequencies of the already-read suffix, preserving repeated values as repeated events.
3. Compress equal values to one rank. Query strictly below the current rank, store the answer at the original index, then update the current rank.

### Original solution and dry run

For [5,2,6,1], suffix contributions in reverse processing order are 0,1,1,2. Put them back in original positions to return [2,1,1,0]. For [-1,-1], both counts are zero. The equal value must not be included in the strict prefix. The helper accepts the full int range without relying on these narrower judge bounds.

The repository adapter is below. The complete [ordinary Solution.java](../04-arrays/judge/inversion-315/Solution.java) includes the helper and imports, and uses the judge's class name. Neither standalone file depends on another repository file when compiled alone.

```java
package atlas.arrays;

import java.util.ArrayList;
import java.util.List;

/** LeetCode 315 output shape, backed by the strict suffix-count routine. */
public final class CountSmallerFenwick {
    public List<Integer> countSmaller(int[] nums) {
        int[] counts = InversionCounts.smallerToRight(nums);
        List<Integer> result = new ArrayList<>(counts.length);
        for (int count : counts) result.add(count);
        return result;
    }
}
```

The helper's coordinate sort, rank searches and Fenwick operations take O(n log(n+1)) worst-case time. It uses O(n) auxiliary storage and returns an O(n) boxed list through the adapter. The temporary int counts also consume O(n). No online acceptance is claimed.

## Output-contract diagram

![Diagram: inversion-practice-contracts](../04-arrays/diagrams/inversion-practice-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the requested output"] --> B["SPOJ INVCNT<br/>One long total per test case"]
 A --> C["LeetCode 315<br/>One right-smaller count per original index"]
 B --> D["Input adapter ignores blank lines<br/>Merge count; print one line"]
 C --> E["Fenwick suffix counts<br/>Return List of Integer"]
 D --> F["Examples checked locally<br/>No online acceptance claimed"]
 E --> F
```

</details>

[Editable source](../04-arrays/diagrams/inversion-practice-contracts.mmd).

## Verification and related concepts

Official examples are checked locally, not submitted online. Tests compare both total methods and every per-position count with a separate nested-loop oracle, use exhaustive duplicate-bearing arrays and seeded full-int random data, and check a descending answer beyond int. The [merge guide](../patterns/modified-merge-sort-inversions.md), [Fenwick guide](../patterns/fenwick-inversion-counting.md), [worked trace](../worked-examples/inversions-halves-and-ranks.md) and [comparison](../comparisons/merge-count-vs-fenwick.md) explain the proof rather than copied editorial text.

There is no invented Easy or Medium task added to fill a difficulty bucket. CSES Inversion Sorting is interactive and is not a direct replacement for INVCNT. CSES Sorting Methods asks four separate metrics, so printing only inversions would be an incomplete solution there.
