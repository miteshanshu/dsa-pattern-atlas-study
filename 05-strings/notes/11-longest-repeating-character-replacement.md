# Longest Repeating Character Replacement

[Strings](../../05-strings/README.md) | [Repository root](../../README.md)

## Replace the minority, not the whole range

I need a contiguous range that can become one repeated letter with at most k edits. For `AABA`, changing its only B gives `AAAA`, so one edit is enough. Counting distinct letters would lose the difference between `AABA` and `AABB`: both have two distinct letters, but their best edit costs are one and two.

The source row maps this problem to **Sliding Window + Frequency Counting**. Frequency tells me the edit cost. The window is justified separately by how that cost changes when a boundary moves. This is not the previous no-repeat condition and it is not an exact anagram match.

Read [distinct windows](10-longest-substring-without-repeating-characters.md), [character counting](07-character-frequency.md) and the [Strings index](../README.md) first. The dedicated [pattern guide](../../patterns/replacement-frequency-window.md) proves this row's movement rule. The [comparison](../../comparisons/exact-vs-historical-window-maximum.md) separates a real witness from a length-only bound.

## Contract and scope

The Java library accepts only uppercase English A through Z. Every input unit is checked before any budget shortcut. Null throws `NullPointerException`; a negative budget or a different unit throws `IllegalArgumentException`. Empty input returns `[0,0)` or length zero. A budget larger than n is allowed. Those empty/large-budget rules are library extensions: official 424 promises nonempty uppercase input and 0 <= k <= n.

`exactRange` returns a half-open original range and keeps the earliest start on ties. `historicalLength` returns only a length, not live range positions. Neither changes the input. These are not Unicode/grapheme replacement helpers. The fixed alphabet is part of both the code and the complexity argument.

## Derive the cost

Choose a final letter c. Every other position must change, costing `width - count[c]`. Keeping a most frequent letter makes this number smallest, so the range's exact minimum cost is `width - maxCount`. This is a lower bound, since every non-c unit needs an edit, and achievable, by changing exactly those units. Ties between most frequent letters do not affect the cost.

![Diagram: Longest Repeating Character Replacement](../../05-strings/diagrams/11-longest-repeating-character-replacement.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Choose a contiguous range] --> B[Keep its most frequent letter]
 B --> C[Other positions need edits]
 C --> D[Cost equals width minus live maximum]
 D --> E[Remove left while cost exceeds budget]
 E --> F[Record an exact valid witness]
```

</details>

[Editable source](../../05-strings/diagrams/11-longest-repeating-character-replacement.mmd).

## Start with an independent reference

For each original start and each of the 26 possible final letters, extend an end while counting mismatches to that letter. Stop that extension once mismatches exceed k. Record each valid length. This enumerates every final-letter choice without using a live frequency maximum. It takes O(26n²) time in the worst case and O(1) extra state apart from the immutable input/result. The fixed target-letter enumeration is deliberately different from the optimized frequency updates, so it can catch a shared update mistake.

## Exact live maximum gives a valid witness

Adding one unit increases width by one and the live maximum by zero or one, so edit cost never decreases under extension. Removing a unit reduces width by one and reduces the maximum by zero or one, so cost cannot increase under removal. When a range is invalid, keeping its start and extending it cannot fix it. This lets the left frontier retire that start.

After adding a right unit, recompute the maximum among the 26 live counts. Remove left units while the exact edit cost exceeds k, then score the restored valid range. The returned record is a real witness. A retired start cannot become useful later. Any longer range with that start still contains the earlier invalid prefix, and extension cannot lower its edit cost.

```java
    public static Range exactRange(String text, int budget) {
        validate(text, budget);
        int[] counts = new int[26];
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < text.length(); right++) {
            counts[text.charAt(right) - 'A']++;
            while (right - left + 1 - maximum(counts) > budget) {
                counts[text.charAt(left++) - 'A']--;
            }
            int length = right - left + 1;
            if (length > bestLength) {
                bestStart = left;
                bestLength = length;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }
```

`validate` checks the whole string and budget. `maximum` scans the 26 counters. Both helpers are in [ReplacementWindows.java](../src/main/java/atlas/strings/ReplacementWindows.java), separate from Markdown.

## Historical maximum is a different contract

The length-only variant keeps the largest count ever reached by one letter during the scan. It does not lower that high when left units leave. A stale high can make the final live range look cheaper than it really is. Do not claim every scored range is valid, or return its positions as a witness.

```java
    public static int historicalLength(String text, int budget) {
        validate(text, budget);
        int[] counts = new int[26];
        int left = 0, high = 0, best = 0;
        for (int right = 0; right < text.length(); right++) {
            high = Math.max(high, ++counts[text.charAt(right) - 'A']);
            if (right - left + 1 - high > budget) {
                counts[text.charAt(left++) - 'A']--;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
```

Only one left unit is removed on an overflow. This version keeps candidate width nondecreasing: it either grows by one or stays the same. At the start of an iteration the retained width is at most `high + k`, so one removal restores that relaxed bound without adding budget and high in code. The subtraction also avoids overflow for an allowed `Integer.MAX_VALUE` budget.

For soundness, consider a new record width. If high just increased, it is an actual count and the new width is at most high + k, hence valid. With high fixed, width can grow until high + k without removals, retaining the occurrences that established high. After a removal at that high, width is already high + k and cannot grow again until high increases. Thus every growth record has a valid witness, though a later same-width live range may not. For completeness, historical high is at least the true live maximum. A truly valid candidate cannot be rejected by the relaxed cost while fully retained. Its start cannot be crossed before its end is considered. The [pattern proof](../../patterns/replacement-frequency-window.md) spells out this distinction.

## Trace the stale state

For `AABABBA`, k=1, both methods find length four, with exact earliest witness `[0,4)`, `AABA`. The historical version later ends with `[3,7)`, `ABBA`, whose true cost is two even though its stale high is three. Returning that final live range would be wrong. The [full trace](../../worked-examples/replacement-stale-maximum-trace.md) shows every count and removal.

## Complexity and boundaries

Both methods validate O(n) input units first. Exact scanning uses at most n additions and n removals; scanning 26 counters after updates gives O(26n), which is O(n) for this fixed alphabet. Historical scanning does O(1) work per unit after validation. Both use 26 counters and a fixed number of scalars, so auxiliary space is O(26), constant for this contract. The returned range/length uses O(1) space. The ordinary judge returns length and does not copy a substring.

With k=0 the answer is a longest equal run, not a no-repeat range. All-equal input needs zero edits. Huge budgets can cover the whole string but do not skip alphabet validation. For `ABAA`, k=0, the witness is `[2,4)`, not a prefix. Tie updates must use strict improvement. Do not mix a stale high with a loop whose comments promise exact validity.

## Practice, revision and questions

[Verified practice](../../problem-sets/replacement-window-practice.md) contains official Medium 424, increasing hints, an original solution and a separate ordinary Java assembly. No Easy/Hard problem is invented to fill a label. No online acceptance or personal solve is claimed.

Run `mvn -pl 05-strings -am test`, then `java -cp 05-strings/target/classes atlas.strings.ReplacementWindowDemo`. The demo prints `Range[start=0, end=4]`, `4` and `Range[start=2, end=4]`. Tests compare the exact range and length against independent target-letter enumeration, and verify the returned witness's actual edit cost.

Explain why width minus maximum is both necessary and sufficient. Why is distinct-count insufficient? Which monotonicity justifies removing left? Why can high stay stale for length but not a final range witness? Where is fixed alphabet size used? Can a single removal replace a while loop in the exact method? Not in general under that method's valid-live-range contract. Reconstruct the stale trace without running code.

The [template](../../templates/replacement-window-template.md) is deliberately the exact variant when callers need positions. Later substring search, subsequence and advanced string source rows remain unfinished.
