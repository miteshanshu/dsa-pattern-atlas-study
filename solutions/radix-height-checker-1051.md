# Height Checker with a Radix Reference

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

## Keep current positions available

[Official Easy 1051](https://leetcode.com/problems/height-checker/) compares current heights with the sorted expected arrangement. Length and heights are each bounded by 100. If I sort the only input array in place and then compare it with itself, the answer is always zero. Keep the original arrangement available.

![Diagram: radix-height-checker-1051](../07-sorting-algorithms/diagrams/radix-height-checker-1051.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Current: 1, 1, 4, 2, 1, 3"] --> B["Detached sorted reference: 1, 1, 1, 2, 3, 4"]
 B --> C["Compare original positions 2, 4, 5"]
 C --> D["Three mismatches, not three swaps"]
```

</details>

A brute-force stable insertion sort on a copy works in O(n squared) time. Counting the small height domain is even simpler than radix. This solution deliberately exercises the current lesson: stably order original indices with four byte passes, then compare each original current value with the value selected for that sorted position. Original indices are an ordering aid, not the requested answer.

For `[1,1,4,2,1,3]`, sorted reference values are `[1,1,1,2,3,4]`. Positions 2, 4, 5 differ, so the answer is 3. Duplicate heights do not require moves to be counted. `[5,1,2,3,4]` has five mismatches, while sorted `[1,2,3,4,5]` has zero.

## Correctness and complete native class

The four stable passes order every original occurrence by its full key. Gathering those keys therefore yields exactly the nondecreasing reference arrangement. Comparing the original position with that reference implements the statement's mismatch condition. Each mismatch contributes one and each matching position contributes zero. The method never changes the input.

```java
class Solution {
    public int heightChecker(int[] heights) {
        int[] indices = order(heights);
        int count = 0;
        for (int i = 0; i < heights.length; i++) if (heights[i] != heights[indices[i]]) count++;
        return count;
    }
    private int[] order(int[] keys) {
        int[] indices = new int[keys.length], buffer = new int[keys.length];
        for (int i = 0; i < indices.length; i++) indices[i] = i;
        for (int shift = 0; shift < 32; shift += 8) {
            int[] cursor = new int[256];
            for (int i : indices) cursor[((keys[i] ^ Integer.MIN_VALUE) >>> shift) & 255]++;
            int start = 0;
            for (int d = 0; d < 256; d++) { int count = cursor[d]; cursor[d] = start; start += count; }
            for (int i : indices) buffer[cursor[((keys[i] ^ Integer.MIN_VALUE) >>> shift) & 255]++] = i;
            int[] swap = indices; indices = buffer; buffer = swap;
        }
        return indices;
    }
}
```

## Cost and checks

There are four count/prefix/scatter passes with radix 256, then n comparisons. Time is O(4(n+256)+n), workspace O(n+256). The small official domain makes full counting a better practical baseline, but does not invalidate this result. No swap-minimization claim is made.

Three official examples and 12000 seeded official-domain arrays pass an independent comparison-sorted-copy oracle. Input preservation is checked. The same method body is compiled as a [repository adapter](../07-sorting-algorithms/src/main/java/atlas/sorting/adapters/radixheight/Solution.java) and as the standalone class. No online acceptance is claimed. Return to [practice](../problem-sets/radix-stable-digits-practice.md).
