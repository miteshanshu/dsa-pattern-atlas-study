# Longest Unique Substring

[Hashing](../README.md) | [Repository root](../../README.md)

## The boundary matters more than a global seen set

In `abba`, the longest substring with no repeated character has length 2. The earliest answer is ` ab`. After the second ` b`, the live range must start at index 2. The final ` a` was seen earlier, but that old occurrence is already outside the range. Moving left back to index 1 would create ` bba`, which is not distinct.

This source row maps **Sliding Window + HashMap**. I use the window to express a contiguous candidate and the map to remember enough about repeats to repair it. A substring is contiguous. A subsequence can skip positions, so solving one does not solve the other. Sorting the characters also loses the original contiguous order.

Read [HashMap basics](01-hashmap-basics.md), [frequency counting](03-frequency-counting.md) and the earlier [Strings unique-window note](../../05-strings/notes/10-longest-substring-without-repeating-characters.md) first. That earlier note and its UTF-16 implementation stay unchanged. This note develops the hashing-specific state contracts and adds integer-token ranges plus decoded-code-point slice boundaries. It is a new source-row review, not credit borrowed from an earlier filename.

![Diagram: Longest Unique Substring](../diagrams/13-longest-unique-substring.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Before final a in abba<br/>left 2, live b"]
 A --> B["Historical a is at 0<br/>already outside live range"]
 B --> C["Keep left at max of 2 and 1<br/>live range becomes ba"]
 C --> D["Length 2 ties earlier ab<br/>keep earliest answer"]
```

</details>

[Editable source](../diagrams/13-longest-unique-substring.mmd).

## Recognise when the window proof applies

The request says longest, contiguous and no repeated token. Extending can create a duplicate. Removing a prefix cannot create a new duplicate. Once a pair of equal positions is included, extending farther right cannot repair that pair without moving the start. These facts make a one-way left boundary possible.

That argument does not apply merely because a problem says subarray. For `[3,-2]` and sum at most 2, the first prefix is invalid but extending makes it valid. Removing starts when the sum first exceeds the bound can discard the later best answer. For arbitrary signed sums, inspect prefix-state methods instead. For an at-most-k-distinct budget, keep multiplicities and repair the distinct count rather than insisting every frequency is 1.

## Start with independent candidates

For every start, build a fresh set. Extend until insertion finds a duplicate. Every shorter candidate ending before that conflict is distinct. Every longer candidate from this same start still contains the conflict, so stopping is safe. There are O(n²) candidate insertions in the all-distinct case and expected constant-time hash operations. Extra membership is O(d), where d is the number of different tokens retained for one candidate. The returned range needs O(1) space.

For all-equal input, every start stops after at most two examined positions, so the baseline takes O(n) expected time on that input. The worst-case quadratic bound is not a claim that every input is quadratic. The test oracle is even simpler: inspect every candidate and every pair in it, without sharing hash logic with the optimised methods.

## Two useful maps with different meanings

A live frequency map describes exactly the current range. Add the incoming token and shrink until its count returns to 1. Before arrival the range was distinct, so no other token can be the new conflict. Delete a key when its count reaches 0. A single ` if` may remove an unrelated token and leave the duplicate behind. The [frequency repair pattern](../patterns/live-frequency-repair.md) proves the loop.

A latest-position map describes the entire processed prefix. For token x at right r, let p be its previous position. If p is inside the live range, every start through p includes both copies. Jump to p+1. If p is outside the range, keep the current left boundary. Written together this is ` left = max(left,p+1)`. The [latest-occurrence pattern](../patterns/latest-occurrence-boundary.md) proves that this is the earliest valid suffix, not just some valid suffix.

The [state comparison](../comparisons/historical-vs-live-window-state.md) explains why latest-position keys may remain after expiry, while live-frequency zero keys must leave. Do not use latest-position map size as the current range length.

## Dry run without moving left backwards

1. At index 0, read a. It is absent, so left stays 0. Live a has length 1.
2. At index 1, read b. It is absent, so left stays 0. Live ab reaches length 2.
3. At index 2, read b. Previous position 1 is inside the range. Left becomes 2. Live b has length 1, so best stays 2.
4. At index 3, read a. Previous position 0 is already expired. Left stays 2. Live ba ties length 2, so earliest ab stays best.

Strictly greater length updates keep the earliest tied answer. The later ` ba` does not replace ` ab`. The [tmmzuxt ledger](../worked-examples/unique-window-tmmzuxt.md) follows a longer range after a stale repeat.

## Runnable Java 17 library

` Range` uses half-open integer-token offsets. ` CodePointRange` uses UTF-16 slice offsets but stores length in decoded points. Null is rejected. Empty input returns zero offsets and zero length. Inputs are not changed. Negative and extreme integer tokens are ordinary keys. No value arithmetic can overflow because the algorithm only compares token equality and positions.

```java
package atlas.hashing;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/** Distinct contiguous ranges over integer tokens or decoded Java code points. */
public final class UniqueRanges {
    private UniqueRanges() { }

    /** Half-open token offsets. Equal lengths retain the earliest start. */
    public record Range(int start, int end) {
        public int length() { return end - start; }
    }

    /** UTF-16 slice boundaries plus the number of decoded code points in it. */
    public record CodePointRange(int startUtf16, int endUtf16, int codePoints) { }

    private record Occurrence(int ordinal, int endUtf16) { }

    /** Fresh membership per start, with no state shared between candidates. */
    public static Range byFreshSets(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        int bestStart = 0, bestLength = 0;
        for (int start = 0; start < tokens.length; start++) {
            Set<Integer> live = new HashSet<>();
            for (int end = start; end < tokens.length; end++) {
                if (!live.add(tokens[end])) break;
                if (end - start + 1 > bestLength) {
                    bestStart = start;
                    bestLength = end - start + 1;
                }
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }

    /** The map describes only live multiplicities, never expired history. */
    public static Range byFrequencies(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        Map<Integer, Integer> live = new HashMap<>();
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < tokens.length; right++) {
            int incoming = tokens[right];
            live.merge(incoming, 1, Integer::sum);
            // Before this arrival the range was distinct. Only incoming can repeat.
            while (live.get(incoming) > 1) {
                int outgoing = tokens[left++];
                int remaining = live.get(outgoing) - 1;
                if (remaining == 0) live.remove(outgoing);
                else live.put(outgoing, remaining);
            }
            if (right - left + 1 > bestLength) {
                bestStart = left;
                bestLength = right - left + 1;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }

    /** The map retains latest positions across the entire processed prefix. */
    public static Range byLastSeen(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        Map<Integer, Integer> last = new HashMap<>();
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < tokens.length; right++) {
            Integer previous = last.put(tokens[right], right);
            if (previous != null) left = Math.max(left, previous + 1);
            if (right - left + 1 > bestLength) {
                bestStart = left;
                bestLength = right - left + 1;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }

    /**
     * Uses String.codePointAt semantics, including isolated surrogate units.
     * Does not normalize text or combine multiple points into graphemes.
     * No decoded array or copied candidate substring is retained.
     */
    public static CodePointRange byDecodedCodePoints(String text) {
        Objects.requireNonNull(text, "text");
        Map<Integer, Occurrence> last = new HashMap<>();
        int leftOrdinal = 0, leftUtf16 = 0, bestStart = 0, bestEnd = 0, bestLength = 0;
        int ordinal = 0;
        for (int offset = 0; offset < text.length(); ordinal++) {
            int point = text.codePointAt(offset);
            int end = offset + Character.charCount(point);
            Occurrence previous = last.put(point, new Occurrence(ordinal, end));
            if (previous != null && previous.ordinal() >= leftOrdinal) {
                leftOrdinal = previous.ordinal() + 1;
                leftUtf16 = previous.endUtf16();
            }
            int length = ordinal - leftOrdinal + 1;
            if (length > bestLength) {
                bestStart = leftUtf16;
                bestEnd = end;
                bestLength = length;
            }
            offset = end;
        }
        return new CodePointRange(bestStart, bestEnd, bestLength);
    }
}
```

The source is [UniqueRanges.java](../src/main/java/atlas/hashing/UniqueRanges.java). The [demo](../src/main/java/atlas/hashing/UniqueRangesDemo.java) prints ` Range[start=0, end=2]`, then ` Range[start=2, end=7]`, then ` CodePointRange[startUtf16=0, endUtf16=4, codePoints=2]`, then 4. Run ` mvn -pl 08-hashing -am clean verify`, followed by ` java -cp 08-hashing/target/classes atlas.hashing.UniqueRangesDemo`.

## Why each endpoint is enough

Before each arrival the current suffix is distinct and its left boundary is the earliest still-valid start. An old discarded start already contains an earlier conflict. A newly discarded start contains the incoming token and its previous in-window copy. Neither can become valid merely by extending right. The jump or repeated expiry therefore removes exactly the starts that cannot work. The remaining earliest start gives the longest distinct candidate at this right endpoint. Comparing one such candidate at every endpoint covers a global optimum.

Both boundaries only move forward. Frequency repair expires each position at most once. Latest-position repair updates each right endpoint once. Expected time is O(n) under the usual hash-operation assumption, with O(min(n, U)) keys for domain size U. Historical map size depends on the processed prefix, not just the current suffix. An ordered map changes time to O(n log(d+1)). A fixed 65536-entry array is a UTF-16-only alternative with a domain-sized memory cost, not a general integer-token or decoded-point solution.

## Text units, boundaries and edge cases

Two supplementary faces can occupy four UTF-16 units but only two decoded points. The decoded method compares ordinal lengths while tracking UTF-16 boundaries for the final slice. Its map stores the previous point's ordinal and ending UTF-16 offset. A valid pair is consumed together; an isolated surrogate follows Java's ` codePointAt` behaviour and is one returned value. Grapheme clusters, case folding and Unicode normalization are not performed. See the [offset guide](../comparisons/decoded-window-boundaries.md).

Empty, all-equal, all-distinct, repeated old history, multiple equal best ranges, NUL, combining marks, supplementary points and isolated surrogates have different failure risks. Copying a substring every time the best improves can add quadratic total copied character data. Return offsets and copy once if needed. The core does not allocate a decoded array or a copied candidate substring.

## Practice, mistakes and revision

The [practice route](../problem-sets/unique-range-practice.md) compares Easy 1876, Medium 3 and Hard 76 with verified current statements, increasing hints and separate explanations. The Hard problem deliberately reverses the objective: shrink while coverage is valid, not while uniqueness is invalid. Their native classes are checked locally; no online acceptance is claimed and no later source row is completed through this practice.

Check yourself: Why must left never decrease? Why can an old latest-position key stay? Why must a zero live-frequency key leave? What changes for two allowed copies per token? Why does sorting fail to preserve the question? Why can decoded lengths not be used as ` substring` offsets? Explain ` abba` and ` tmmzuxt` without running code before revising the loops.

## Sources checked

Oracle 17 HashMap defines its normal lookup assumptions. Oracle 17 String defines UTF-16 indices and decoded-point methods. The [USACO Guide sliding-window explanation](https://usaco.guide/gold/sliding-window) supplies an independent two-pointer learning reference. The [practice route](../problem-sets/unique-range-practice.md) links the three current official problem statements. The correctness proof and implementations above are original, not copied editorials. Sources and signatures were checked November 26, 2026.
