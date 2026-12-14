# 354. Russian Doll Envelopes

[Official problem](https://leetcode.com/problems/russian-doll-envelopes/) | Hard | [Practice route](../problem-sets/multiple-conditions-practice.md) | [Chapter](../README.md) | [Root](../../README.md)

## Strict growth in both dimensions

Envelope a fits in b only when a.width < b.width and a.height < b.height. Rotation is forbidden. The official input has 1..100000 envelopes, each with positive width and height through 100000. Equal width or equal height blocks nesting.

A direct reference treats envelopes as nodes of a strict-dominance DAG. The best chain ending at an envelope is one plus the maximum chain ending at a strictly smaller envelope, or 1 if none exists. Checking every possible predecessor takes O(n²) relation checks with memoization or a suitable topological order. A recursive reference can also use O(n) call-stack space. That is useful for small tests, not for the largest official input.

![Diagram: multiple-conditions-354](../diagrams/multiple-conditions-354.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Equal-width input<br/>(2,1), (2,2), (2,3)"] --> B["Width up, tied height down<br/>(2,3), (2,2), (2,1)"]
 B --> C["Strict height LIS<br/>3 then 2 then 1 replace one tail"]
 C --> D["Length 1, not 3<br/>Equal width cannot nest"]
 D --> E["General case: each height<br/>Replace first tail at least height"]
```

</details>

## The tie order makes the reduction valid

Sort widths ascending. For equal widths, sort heights descending. Then find a strictly increasing subsequence of heights. Width cannot decrease along the sorted order. A strict increasing-height subsequence cannot select two envelopes from one equal-width block because that block's heights are nonincreasing. Therefore every selected adjacent pair grows strictly in both dimensions.

If equal-width heights were ascending, `(2,1),(2,2),(2,3)` would yield a height LIS of length 3 even though no pair can nest. Descending ties give heights 3,2,1 and the correct answer 1. A stable sort alone does not fix this error. The secondary direction is part of the proof.

Conversely, every valid nesting chain has strictly increasing widths and heights, so its members appear in ascending-width order after sorting. They form a strict increasing-height subsequence. The longest valid nesting length and longest strict height-LIS length are therefore equal.

## Minimal tails, not an actual chain

`tails[i]` is the smallest ending height currently known for an increasing subsequence of length i+1 in the processed prefix. For each height h, find the first tail >=h. Replace it with h. A smaller or equal tail is at least as useful for future extensions. If no tail is >=h, append h and increase the best length.

For the official example, sorted pairs are `(2,3),(5,4),(6,7),(6,4)`, giving heights 3,4,7,4. Tails changes `[3]`, `[3,4]`, `[3,4,7]`, `[3,4,7]`. The last 4 replaces the existing tail at index 1; it does not extend the chain. Answer 3. The tails array is a set of best endings for different lengths, not necessarily one recoverable chain of envelope identities.

The binary search uses the first tail >=h, not the first >h. Equal heights must replace rather than extend because growth is strict. The half-open [lo,hi) search advances lo only when tails[mid]<h.

## Native Java 17


```java
import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        int[][] sorted = new int[envelopes.length][2];
        for (int i = 0; i < envelopes.length; i++) {
            sorted[i][0] = envelopes[i][0];
            sorted[i][1] = envelopes[i][1];
        }
        Arrays.sort(sorted, Comparator.<int[]>comparingInt(a -> a[0])
                .thenComparing((a, b) -> Integer.compare(b[1], a[1])));
        int[] tails = new int[sorted.length];
        int length = 0;
        for (int[] envelope : sorted) {
            int height = envelope[1], lo = 0, hi = length;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (tails[mid] < height) lo = mid + 1;
                else hi = mid;
            }
            tails[lo] = height;
            if (lo == length) length++;
        }
        return length;
    }
}
```


## Costs, ownership and limits

Sorting costs O(n log n) constant-size numeric comparisons. There are n lower-bound searches over at most n tails, also O(n log n). The copied pair array, object-array sorting workspace and tails use O(n) auxiliary storage. The method returns only a length, O(1) output. It copies both dimensions and does not reorder or edit the caller's matrix.

The [native code](../judge/multiple-conditions-354/Solution.java) assumes valid two-column input. It uses overflow-safe comparisons even though the official positive bounds would also avoid some subtraction failures. The library's broader null and signed-domain rules are separate. This application teaches why a tie rule enables a reduction; it does not mark a later full LIS source row complete.

## Hints, mistakes and checks

Start with strict dominance in both coordinates. Test equal widths before optimizing. Reverse height only inside a width tie. Then use strict LIS, not a nondecreasing subsequence. Do not rotate envelopes, return sorted count, or assume every sorted adjacent pair nests.

Tests compare 10000 seeded inputs against an independent unsorted dominance-DAG oracle. A separate isolated native verifier uses repeated relaxation over all strict-dominance edges. Both official examples pass. Two 100000-envelope cases check a full chain and equal width with increasing heights, which must return 1. Input preservation is checked independently.
