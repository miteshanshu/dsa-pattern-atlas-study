# 541, reverse selected blocks without losing the short tail

## Official contract and recognition

[Reverse String II](https://leetcode.com/problems/reverse-string-ii/) is Easy 541. The current official statement gives lowercase English text of length 1..10000 and k 1..10000. For each group of 2k characters, reverse its first k. Fewer than k remaining means reverse all remaining. Between k and 2k remaining means reverse only the first k and preserve the rest. The return type is String; no caller-owned char array is supplied.

This is positional block selection followed by mirror placement. It is not sorting, a palindrome query or a sliding-window predicate. The [main note](../notes/08-reverse-array-string.md) explains why the unit and owner come before pointer movement. Lowercase ASCII constraints make one Java char one official item; the generalized library raw-unit method does not promise grapheme reversal.

## Baseline and optimized storage choice

A direct builder baseline visits each selected block's source positions backward, then each skipped block forward. Every original item is emitted once, so it is linear time with linear output storage. A char-array version copies the String once and swaps each selected interval in that working array before constructing the result. It is also linear time and uses linear working/output storage for the complete Java method.

The swap loop has constant scalar workspace, but calling the String-returning method O(1) space would ignore its array. There is no asymptotic time improvement over direct construction. The advantage is a reusable checked mirror operation and an explicit selected/skipped interval proof.

![Diagram: 541, reverse selected blocks without losing the short tail](../diagrams/block-reversal-541.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["abcdefg, k 2<br/>Next start 0"] --> B["Clamp selected count to 2<br/>Swap a and b"]
 B --> C["Skip c,d<br/>Next start 4"]
 C --> D["Swap e,f<br/>Skip last g"]
 D --> E["Return bacdfeg<br/>String result is newly constructed"]
```

</details>

[Editable source](../diagrams/block-reversal-541.mmd).

## Complete native Java 17

```java
class Solution {
    public String reverseStr(String s, int k) {
        java.util.Objects.requireNonNull(s, "s");
        if (k <= 0) throw new IllegalArgumentException("k must be positive");
        char[] items = s.toCharArray();
        int from = 0;
        while (from < items.length) {
            int count = Math.min(k, items.length - from);
            for (int left = from, right = from + count - 1; left < right; left++, right--) {
                char saved = items[left];
                items[left] = items[right];
                items[right] = saved;
            }
            from += count;
            from += Math.min(k, items.length - from);
        }
        return new String(items);
    }
}
```

Compile this native Solution separately from other judge classes. The [exact packaged adapter](../src/main/java/atlas/twopointers/adapters/reversal/Reversal541.java) adds only its package/class identity for [JUnit](../src/test/java/atlas/twopointers/ReversalPracticeTest.java). Empty input and huge positive k are local extensions, not official input requirements. Null and nonpositive k reject before any working mutation.

## Dry run and proof

For abcdefg,k 2, count 2 reverses ab to ba. Skip cd. Next count 2 reverses ef to fe, then skip the final g. Result bacdfeg. For official abcd,k 2, reverse ab and skip cd to return bacd. For cd,k 4, the selected count is two and output is dc. A guard requiring a full k-sized tail would be wrong.

At each outer entry, every earlier selected block has its required mirror order and every earlier skipped block retains its original order. No later source unit has changed. The clamped current selected interval is disjoint from earlier/later blocks. Its endpoint swaps preserve the standard mirror invariant and finalize it. Skipping the next clamped interval changes nothing. Positive k consumes at least one remaining unit, so the outer loop terminates.

The code never calculates `2*k`. Both count and skipped are bounded by the current remainder, so advancing from cannot exceed n or overflow. Official constraints alone make a simple `2*k` implementation safe, but the broader library contract explicitly handles Integer.MAX_VALUE and must not rely on those smaller bounds.

## Costs and checks

Each selected unit participates in at most one swap, and block-boundary work is at most linear in n. Time O(n+1), char-array working space O(n), returned String space O(n), scalar state O(1). k 1 can produce unchanged content; that does not turn all block-boundary visits into logarithmic work. A short selected block may perform zero swaps for a single unit.

Standalone checks pass 30000 seeded official-domain random strings against an independent original-index mapping, both official examples, short-tail fixtures and a generalized huge-k case. The exact adapter is exercised under JUnit. These are local results, not an online accepted-submission claim. Avoid reversing only the first block, skipping the short final block, returning a stale String reference or treating Python slice truncation as an explicit Java bound check.

[Increasing hints](../problem-sets/reversal-selection-practice.md) | [Pattern](../../patterns/opposite-direction-placement.md) | [Chapter](../README.md) | [Root](../../README.md)
