# Height Mismatches from Frequencies

![Diagram: height-mismatch-1051](../07-sorting-algorithms/diagrams/height-mismatch-1051.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original: 1, 1, 4, 2, 1, 3"] --> B["Counts: height 1 has 3, then 2, 3, 4 each 1"]
 B --> C["Emit expected: 1, 1, 1, 2, 3, 4"]
 C --> D["Compare at original positions 0 through 5"]
 D --> E["Mismatch at 2, 4, 5; answer 3"]
```

</details>

[LeetCode 1051: Height Checker](https://leetcode.com/problems/height-checker/) is Easy and free. The native Java method is `public int heightChecker(int[] heights)`. Input length and each height are from 1 through 100. Return how many original positions differ from a nondecreasing ordering. Do not return a swap count.

## Baseline and recognition

Sort a copy of heights, then compare the two arrays position by position. This is a simple independent reference, O(n log n) comparison work and O(n) copied values. Since heights belong to only 100 values, frequencies can generate the same expected sequence without allocating that expected array.

The original positional sequence must remain available. If it is overwritten by sorting first, comparison with itself always gives zero. This implementation validates bounds, builds a private counter array and never writes to heights.

## Count, emit and compare

Count each height. Walk height values from 1 through 100. For each of its copies, compare the current emitted height with heights[position], increment a mismatch when unequal and advance position. Before each comparison, the already-emitted prefix is exactly the corresponding prefix of the nondecreasing multiset ordering. Visiting keys in ascending order and emitting their full counts establishes that invariant.

For `[1,1,4,2,1,3]`, emit three 1s, then 2, then 3, then 4. Original indices 0 and 1 match, 2 does not, 3 matches, and 4 and 5 do not. Result is 3. Frequencies preserve duplicates, not just the set of heights.

## Original native-compatible implementation

```java
class Solution {
    public int heightChecker(int[] heights) {
        java.util.Objects.requireNonNull(heights);
        for (int height : heights) if (height < 1 || height > 100)
            throw new IllegalArgumentException("height outside native range");
        int[] frequency = new int[101];
        for (int height : heights) frequency[height]++;
        int position = 0, mismatches = 0;
        for (int height = 1; height <= 100; height++) {
            for (int copy = 0; copy < frequency[height]; copy++)
                if (heights[position++] != height) mismatches++;
        }
        return mismatches;
    }
}
```

## Actual examples, cost and boundaries

All three official examples are checked: `[1,1,4,2,1,3]` gives 3, `[5,1,2,3,4]` gives 5 and `[1,2,3,4,5]` gives 0. Equal heights may occur anywhere. Already sorted input needs no mismatches but still goes through counting and expected emission.

The validation and counting passes are O(n). The outer value scan is 100 steps, and all inner copies total exactly n rather than 100n. Time is O(n + 100), auxiliary storage O(100), which is constant under this native domain. The input stays unchanged. Empty input returns zero as a documented extension beyond native constraints; null or an out-of-domain height is rejected.

JUnit exhausts 9841 arrays over three heights through length 8 against an independent sorted-copy oracle, checking unchanged input. An isolated native harness compiles this exact class and passes 12000 seeded native-domain cases plus all three official examples. These are local results, not online acceptance.

Do not count only descending neighbors, discard the original order, use presence instead of frequency, or call this a stable record permutation. Compare [full stable counting sort](../07-sorting-algorithms/notes/07-counting-sort.md), [H-Index suffix counts](capped-citations-274.md) and the [practice set](../problem-sets/counting-destinations-practice.md). Explain why sorted-copy comparison and frequency emission must produce the same expected value at each index.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
