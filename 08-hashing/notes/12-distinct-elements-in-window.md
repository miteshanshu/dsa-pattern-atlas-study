# Distinct Elements in Window

[Hashing](../README.md) | [Repository root](../../README.md)

## The overlap is the useful part

For `[1,2,1,3,4,2,3]` and width 4, the first window is `[1,2,1,3]`. There are four positions but only three different values. Moving one position right gives `[2,1,3,4]`, which has four different values. Most positions did not change. I want to update the information for that overlap instead of rebuilding it.

The required output is `[3,4,4,3]`, one count for each fixed-width contiguous range in left-to-right order. This is not a request for globally distinct elements, for elements occurring exactly once, or for the longest range without repeats. In `[1,2,1,3]`, distinct count is 3 while the count of values occurring exactly once is 2.

The source maps this entry to **Sliding Window + Frequency Map**. The window supplies expiry order; the map supplies multiplicity. Neither part replaces the other. A frequency map without left-boundary expiry describes the whole prefix. A moving set with unconditional deletion loses duplicates that are still present.

[Equality and hashing](01-hashmap-basics.md) and [frequency state](03-frequency-counting.md) are the prerequisites. The linked [pattern](../patterns/fixed-window-frequency-ledger.md) explains the reusable invariant. A variable-size unique-range guide already exists [separately](../../patterns/distinct-window-set.md); its repair rule is different.

![Diagram: Distinct Elements in Window](../diagrams/12-distinct-elements-in-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Window 1 2 1 3<br/>counts 1:2 2:1 3:1<br/>3 distinct"]
 A --> B["Expire one 1<br/>1 remains with count 1"]
 B --> C["Add 4<br/>counts 1:1 2:1 3:1 4:1<br/>4 distinct"]
```

</details>

[Editable source](../diagrams/12-distinct-elements-in-window.mmd).

## First make the slow answer precise

For every start from 0 through `n-width`, inspect exactly `width` positions. A pair-scan baseline counts a value only if no earlier position inside this same window equals it. It uses no hash state. There are `w=n-width+1` candidate windows when width fits. Each can require quadratic work in width, so worst-case time is O(w*width²), with O(1) auxiliary storage beyond the O(w) output. For all-equal values, each later position finds its earlier match quickly, so the pair work is smaller. The upper bound is not an assertion that every input takes quadratic work per window.

Rebuilding a fresh set per window is the more practical baseline: insert the `width` values and use set size. Expected time is O(w*width), auxiliary membership is O(width), and output storage is O(w). This fixes repeated comparisons but still repeats the overlap work. It is a useful reference implementation and may be enough for tiny inputs.

## Keep only live positive counts

For the current window, map each value to its number of occurrences. A key exists if and only if that value occurs at least once in the window. Therefore map size is the number of distinct values. This equality depends on deleting zero counts. A map containing `{1:0,2:1,3:1}` has three keys but only two live values.

Build the first window explicitly and emit its map size. For each later right endpoint:

1. Find the position `right-width` leaving the range.
2. Subtract one from that value's count. Delete the key only when the new count is 0.
3. Add the incoming value at `right`.
4. Emit map size into result index `right-width+1`.

Removing before adding keeps live membership bounded by width even during the update. Adding first can also work if both updates are exact and output happens after both, but it can briefly represent width+1 positions. Do not mix either ordering with an observation halfway through the transition.

## Trace the duplicate that must survive

| Start | Transition | Positive counts, then answer |
| --- | --- | --- |
| 0 | Build first four positions | 1:2, 2:1, 3:1. Answer 3 |
| 1 | Expire 1, add 4 | 1:1, 2:1, 3:1, 4:1. Answer 4 |
| 2 | Expire 2, add 2 | Same four keys. Answer 4 |
| 3 | Expire 1, add 3 | 2:1, 3:2, 4:1. Answer 3 |

The first outgoing 1 reduces 2 to 1. It must remain in the map. In the next transition, outgoing and incoming are both 2. Removing then reinserting restores the same state. There is no special-case shortcut needed. The [worked trace](../worked-examples/window-distinct-ledger.md) also shows what fails with a set and with stale zero keys.

## Why every result is correct

After building the first window, each map frequency is exactly its multiplicity in positions `[0,width)`. Suppose that is true for `[s,s+width)`. Removing one occurrence of `values[s]` produces exactly the overlap `[s+1,s+width)`. Adding `values[s+width]` produces exactly `[s+1,s+width+1)`. No other positions change. The positive-only rule preserves key membership, so map size remains the distinct count.

Induction covers every emitted window. There is one result for start 0 and one for each right endpoint from width through n-1. That is `n-width+1` results with no skipped or duplicated start. This proof does not use numeric ordering, positivity or sums. Negative values and full-range ints work because only equality is tested.

## Java 17 implementation and contract

`width` must be positive. Null is rejected. If a positive width exceeds input length, including empty input, there is no full window and the result is empty. The input is unchanged. Every call returns fresh result storage and has fresh local maps. These local extensions are separate from CSES, where `1<=width<=n` is guaranteed.

```java
package atlas.hashing;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/** Counts equality classes in each fixed-width window without changing input. */
public final class WindowDistinct {
    private WindowDistinct() {}

    private static int outputLength(int[] values, int width) {
        Objects.requireNonNull(values, "values");
        if (width <= 0) throw new IllegalArgumentException("width must be positive");
        return width > values.length ? 0 : values.length - width + 1;
    }

    /** Independent baseline: only the first occurrence inside each window counts. */
    public static int[] byPairScan(int[] values, int width) {
        int[] answer = new int[outputLength(values, width)];
        for (int start = 0; start < answer.length; start++) {
            for (int at = start; at < start + width; at++) {
                boolean first = true;
                for (int previous = start; previous < at; previous++) {
                    if (values[previous] == values[at]) {
                        first = false;
                        break;
                    }
                }
                if (first) answer[start]++;
            }
        }
        return answer;
    }

    /** Rebuild a set for every candidate instead of retaining overlap. */
    public static int[] byRebuiltSet(int[] values, int width) {
        int[] answer = new int[outputLength(values, width)];
        for (int start = 0; start < answer.length; start++) {
            Set<Integer> seen = new HashSet<>();
            for (int at = start; at < start + width; at++) seen.add(values[at]);
            answer[start] = seen.size();
        }
        return answer;
    }

    /** Expected linear time under normal hash dispersion; map stores positive counts only. */
    public static int[] byFrequency(int[] values, int width) {
        return slide(values, width, new HashMap<>());
    }

    /** Deterministic O(n log(width + 1)) upper bound using ordered-map operations. */
    public static int[] byOrderedFrequency(int[] values, int width) {
        return slide(values, width, new TreeMap<>());
    }

    private static int[] slide(int[] values, int width, Map<Integer, Integer> live) {
        int[] answer = new int[outputLength(values, width)];
        if (answer.length == 0) return answer;
        for (int at = 0; at < width; at++) {
            int value = values[at];
            live.put(value, live.getOrDefault(value, 0) + 1);
        }
        answer[0] = live.size();
        for (int right = width; right < values.length; right++) {
            int outgoing = values[right - width];
            int remaining = live.get(outgoing) - 1;
            if (remaining == 0) live.remove(outgoing);
            else live.put(outgoing, remaining);
            int incoming = values[right];
            live.put(incoming, live.getOrDefault(incoming, 0) + 1);
            answer[right - width + 1] = live.size();
        }
        return answer;
    }
}
```

The same slide is available with a HashMap or TreeMap. They are alternatives, not consecutive processing steps. See [the comparison](../comparisons/fixed-width-and-distinct-budget.md) before choosing a variable-width loop instead.

## Time and space come from what moves

For a fitting width, initialization performs width increments. Every remaining element causes one decrement and one increment. There are O(n) total map operations and O(w) output writes. Under proper hash dispersion and amortized resize costs, HashMap gives expected O(n) time. This is not a promise of worst-case constant time per operation. The Oracle 17 contract explicitly qualifies its basic-operation performance.

TreeMap gives a deterministic O(n*log(width+1)) upper bound for the same updates. At most width positive keys are live. Both sliding methods use O(width) auxiliary membership in the worst case, plus O(w) output. If no window fits, this implementation returns without scanning values, so that case has O(1) work and empty output. Repeated values can reduce actual key count but do not change the general upper bound.

## Boundaries and wrong shortcuts

Width 1 always emits 1 per position. Width n emits one global distinct count. All-equal windows emit 1; all-distinct windows emit width. A huge positive width returns empty without calculating a negative array length. Counts fit int because no value occurs more times than there are input positions. We never allocate an array indexed by the value, so negative values and a sparse integer domain are safe.

A global set cannot expire values correctly. Sorting the whole input changes which values share a contiguous window. Prefix sums of values cannot recover distinct counts: `[1,1,4]` and `[1,2,3]` have the same length and sum but different distinct counts. A frequency array is a useful alternative only when a checked small domain makes its storage reasonable; coordinate compression adds preprocessing and storage rather than making that cost disappear.

For arbitrary query intervals arriving out of order, there may be no one-out/one-in sequence. Offline sweeps, last-occurrence structures or Mo-style ordering are different problems. The present linear scan does not silently solve them.

## Practice and questions worth answering

The [practice ladder](../problem-sets/window-distinct-practice.md) includes Easy 219, Medium 2461 and Hard 992, plus the exact CSES fixed-window task. Each has its own explanation. Practice is deliberately broader than this source row, but it does not complete later syllabus entries.

Why is map size the answer? Only positive live frequencies are keys. Why not remove every outgoing key? Another copy may remain. Does a negative value break the window? No, equality counting is independent of sign. Is this the same k as exactly-k-distinct? No, fixed width counts positions; a distinct budget counts value classes and needs a different left-boundary rule. What happens when outgoing equals incoming? The count is restored before output.

For revision, state the live interval first, then its map invariant, then the expiry index, then the output index. The correctness argument is a two-position state change, not a claim that sliding windows are always linear.
