# At most K distinct means a budget on types

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Central idea and recognition

I can repeat a value many times without spending another distinct slot. For K=2, [1, 1, 1, 2] is valid and [1, 2, 3] is not. This differs from [no repeated tokens](08-longest-substring-without-repeating-characters.md), where even the second 1 is a conflict. The exact PDF page 7 row 10.09 maps to Frequency Map + Shrinking Window.

The useful clues are a contiguous range, an upper bound on distinct values, and a longest-length objective. Removing a prefix cannot add a type. Extending an invalid range cannot erase a type already inside it. These facts justify irreversible left movement. A subsequence has no single live contiguous range; an exact-K predicate is not hereditary under removal.

## Why keep frequencies

A set knows whether 1 is present but not whether removing one 1 removes the last copy. Counts distinguish [1, 1, 2] becoming [1, 2] from [1, 2] becoming [2]. Keep only positive counts, so map.size is exactly the live support size. Stale zero entries would consume budget for absent values.

## Prerequisites and route

Read [arrays](../../04-arrays/README.md), [hashing](../../08-hashing/README.md), [variable windows](07-variable-size-sliding-window.md) and [complexity](../../02-time-and-space-complexity/README.md). Derive the [per-start baseline](../patterns/distinct-budget-baseline.md), then the [frequency repair proof](../patterns/distinct-budget-shrink.md). The [symbol and result contract](../patterns/distinct-budget-contract.md) fixes what one token and one offset mean.

## Step-by-step working

For [1, 2, 1, 3, 3, 2, 2, 4], K 2, the first three reads keep left 0. Adding 3 creates three types. Removing the first 1 leaves another 1, so removing 2 is also needed; left becomes 2. At right 5, the incoming 2 forces the last 1 out, left 3. At right 6, [3, 3, 2, 2] gives the earliest best [3, 7). Adding 4 ultimately moves left 5. The [actual Java ledger](../worked-examples/distinct-budget-ledger.md) records every settled event and count.

## Runnable Java

The complete [tested core](../src/main/java/atlas/window/DistinctBudgetWindow.java) is below. The [standalone AtMostDistinct](../native/distinct-budget-template/AtMostDistinct.java) changes only package and class names.

```java
package atlas.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Contiguous full-int token ranges with a cap on distinct support. */
public final class DistinctBudgetWindow {
    private DistinctBudgetWindow() { }

    public record Range(int start, int end) {
        public Range {
            if (start < 0 || end < start) throw new IllegalArgumentException("Invalid range");
        }
        public int length() { return end - start; }
    }

    /** Settled valid suffix and cumulative nonempty at-most count. */
    public record Step(int right, int token, int beforeLeft, int left,
                       int distinct, Range best, long count) {
        public Step {
            Objects.requireNonNull(best, "best");
            if (right < 0 || beforeLeft < 0 || left < beforeLeft || left > right + 1
                    || distinct < 0 || count < 0) throw new IllegalArgumentException("Invalid step");
        }
    }

    public record TextRange(Range tokens, Range utf16) {
        public TextRange {
            Objects.requireNonNull(tokens, "tokens");
            Objects.requireNonNull(utf16, "utf16");
        }
    }

    private record Scan(Range best, long count, List<Step> steps) { }

    private static void check(int[] values, int k) {
        Objects.requireNonNull(values, "values");
        if (k < 0) throw new IllegalArgumentException("Negative distinct budget");
    }

    public static Range longest(int[] values, int k) {
        check(values, k);
        return scan(values, k, 0).best;
    }

    public static long countAtMost(int[] values, int k) {
        check(values, k);
        return scan(values, k, 0).count;
    }

    /** Copies input before scanning; cap limits retained events, not work. */
    public static List<Step> trace(int[] values, int k, int cap) {
        check(values, k);
        if (cap < 0) throw new IllegalArgumentException("Negative trace cap");
        return scan(values.clone(), k, cap).steps;
    }

    private static Scan scan(int[] a, int k, int cap) {
        Map<Integer,Integer> counts = new HashMap<>();
        List<Step> steps = new ArrayList<>();
        int left = 0;
        Range best = new Range(0, 0);
        long total = 0;
        for (int right = 0; right < a.length; right++) {
            int before = left;
            counts.put(a[right], counts.getOrDefault(a[right], 0) + 1);
            while (counts.size() > k) {
                int old = a[left++], next = counts.get(old) - 1;
                if (next == 0) counts.remove(old);
                else counts.put(old, next);
            }
            int length = right - left + 1;
            if (length > best.length()) best = new Range(left, right + 1);
            total += length;
            if (steps.size() < cap) steps.add(new Step(right, a[right], before,
                    left, counts.size(), best, total));
        }
        return new Scan(best, total, List.copyOf(steps));
    }

    /** Independent maintained-per-start reference, expected quadratic time. */
    public static Range quadratic(int[] values, int k) {
        check(values, k);
        Range best = new Range(0, 0);
        for (int start = 0; start < values.length; start++) {
            Map<Integer,Integer> counts = new HashMap<>();
            for (int end = start; end < values.length; end++) {
                counts.put(values[end], counts.getOrDefault(values[end], 0) + 1);
                if (counts.size() > k) break;
                if (end + 1 - start > best.length()) best = new Range(start, end + 1);
            }
        }
        return best;
    }

    /** Slower comparison: binary-search feasible lengths, then earliest witness. */
    public static Range binarySearch(int[] values, int k) {
        check(values, k);
        int lo = 0, hi = values.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2 + 1;
            if (firstFixed(values, k, mid) >= 0) lo = mid;
            else hi = mid - 1;
        }
        int start = firstFixed(values, k, lo);
        return new Range(start, start + lo);
    }

    private static int firstFixed(int[] a, int k, int width) {
        if (width == 0) return 0;
        Map<Integer,Integer> counts = new HashMap<>();
        for (int right = 0; right < a.length; right++) {
            counts.put(a[right], counts.getOrDefault(a[right], 0) + 1);
            if (right >= width) {
                int old = a[right - width], next = counts.get(old) - 1;
                if (next == 0) counts.remove(old);
                else counts.put(old, next);
            }
            if (right + 1 >= width && counts.size() <= k) return right + 1 - width;
        }
        return -1;
    }

    /** Valid Unicode scalar tokens with original UTF-16 offsets, not graphemes. */
    public static TextRange longestScalars(String text, int k) {
        Objects.requireNonNull(text, "text");
        if (k < 0) throw new IllegalArgumentException("Negative distinct budget");
        int size = 0;
        for (int i = 0; i < text.length(); i++, size++) {
            char c = text.charAt(i);
            if (Character.isHighSurrogate(c)) {
                if (i + 1 == text.length() || !Character.isLowSurrogate(text.charAt(i + 1)))
                    throw new IllegalArgumentException("Unpaired high surrogate");
                i++;
            } else if (Character.isLowSurrogate(c)) {
                throw new IllegalArgumentException("Unpaired low surrogate");
            }
        }
        int[] tokens = new int[size], offsets = new int[size + 1];
        for (int i = 0, p = 0; i < text.length(); p++) {
            offsets[p] = i;
            int value = text.codePointAt(i);
            tokens[p] = value;
            i += Character.charCount(value);
        }
        offsets[size] = text.length();
        Range r = longest(tokens, k);
        return new TextRange(r, new Range(offsets[r.start], offsets[r.end]));
    }
}
```

## Costs, edges and mistakes

Both boundaries move only forward. Expected hashing gives O(n) scan time. Fully repaired support uses at most min (n, K+1) keys transiently; at K 0, one incoming key is removed and the empty suffix is valid. A range result is constant space. Scalar projection, copied trace input and retained events have separate costs in the contract.

Null is rejected, negative K is rejected, empty input and K 0 give earliest [0, 0). Full int tokens include negative values. Equal maximum lengths keep the earlier start. A capped trace still processes the complete input. The core is not a concurrent mutable stream service.

Do not use map.size as maximum multiplicity. Do not subtract one distinct type for each expired copy. Do not return the final suffix as the best. Do not claim an invalid length-only scan can supply every valid suffix or its count.

## Practice and revision

The [practice route](../problem-sets/distinct-budget-practice.md) has increasing hints and separate original 904, 2958 and 992 solutions. No unrelated Easy filler is added. Current official 340 identity is Medium and paid-only; its full official statement and starter were unavailable, so no full-contract verification or online acceptance is claimed. This source lesson does not depend on that paid problem.

Why are invalid starts permanently useless? Why must the last copy disappear before support shrinks? Why is K 0 safe with a correct while loop? Why can the best witness differ from the final suffix? Explain expected hashing, transient support, projection and long counting separately. Compare [valid witnesses and length-only state](../comparisons/distinct-budget-state-contracts.md).

## Visual explanation

![Diagram: At most K distinct means a budget on types](../diagrams/09-longest-substring-with-at-most-k-distinct.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep one live contiguous token range"] --> B
 B["Count copies of each live token"] --> C
 C["Incoming token may exceed type budget"] --> D
 D["Expire copies until positive support fits"] --> E
 E["Measure earliest valid suffix"] --> F
 F["Keep earliest best witness"]
```

</details>

[Editable diagram source](../diagrams/09-longest-substring-with-at-most-k-distinct.mmd).
