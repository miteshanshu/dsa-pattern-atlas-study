# Exact witness versus historical length

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Two correct answers with different output promises

The exact method answers which earliest range works and which positions need editing. The historical method answers only how long an optimum can be. Both use occurrence counts and forward boundaries, but a retained maximum means different things after removals. This difference is part of correctness, not a naming preference.

The earlier [Strings comparison](../../comparisons/exact-vs-historical-window-maximum.md) remains unchanged. This page develops the proof for the new [ReplacementFrontier class](../src/main/java/atlas/window/ReplacementFrontier.java) and its edit-plan contract. The [actual ledger](../worked-examples/replacement-frontier-ledger.md) supplies concrete state.

![Diagram: Exact witness versus historical length](../diagrams/replacement-frontier-comparison.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Need a range or actual edits] --> B[Use exact live maximum]
 B --> C[Repair until feasible then save best]
 C --> D[Need only the optimum length instead]
 D --> E[Historical high permits stale live state]
 E --> F[Prove every width growth had a real witness]
 F --> G[Do not return lazy final positions]
```

</details>

[Editable diagram](../diagrams/replacement-frontier-comparison.mmd).

## Exact live state

A mode scan recomputes the maximum from all 26 current counts after every removal. The resulting deficit exactly measures the required edits. Shrink until it fits, then score. The live range is feasible and left is its earliest feasible start. A separate best Range survives even when later repaired ranges are shorter.

For `AABABBA`, budget 1, exact left values at ends 1 through 7 are `0,0,0,0,2,2,4`. At end 5, one removal leaves ABAB, which still needs two edits; a second removal is required. At end 7, two more removals leave BBA. Returning the final width three would be wrong. The stored best width four came from AABA at `[0,4)`.

Exact live range therefore supports original positions, a target letter and independently countable edits. Its O(26 n) work is linear for this fixed alphabet. The 26 factor is real, but it is not an unbounded map scan hidden as a constant.

## Historical state

```java
    public static int historicalLength(String text, int budget) {
        validate(text, budget);
        int[] counts = new int[26];
        int left = 0, high = 0;
        for (int right = 0; right < text.length(); right++) {
            high = Math.max(high, ++counts[text.charAt(right) - 'A']);
            if (right + 1 - left - high > budget) counts[text.charAt(left++) - 'A']--;
        }
        return text.length() - left;
    }
```

The high count never decreases. Counts themselves remain live; high can exceed their actual maximum after a removal. Overflow uses `width-high`, which is no greater than the true deficit. A single removal restores the relaxed bound because width grows by one and high grows by at most one. Retained width either increases by one or stays unchanged. It never decreases.

For the same example, historical left values are `0,0,0,0,1,2,3`. At end 5 the retained range is ABAB; at end 7 it is ABBA. Both width-four ranges need two edits, beyond budget 1. The final length four is nevertheless correct. Calling either final range a valid witness would be false.

## Soundness needs a real growth witness

Suppose high increases on an addition. Its new count is actually present in the pre-removal live range. If the retained width grows, the relaxed bound says width<=high+k, and that range really contains high equal letters, so the grown width is feasible.

Now keep high fixed. Before any overflow removal in that phase, its witnessed occurrences have not left, so any allowed growth still has those actual occurrences. After the first overflow removal at fixed high, retained width has reached high+k. Further additions with unchanged high must remove one position and cannot increase width. A later growth therefore needs a new high and a fresh real witness. Every newly reached record width had an actual feasible range somewhere in the scan's history. The reported length cannot exceed the true optimum.

This argument uses mathematical high+k only in the proof. Code subtracts high to avoid overflow with the library's allowed very large budgets. If high+k exceeds input length, no input window can overflow for that reason.

## Completeness needs a separate argument

Take an optimal range `[a,b)`. If the lazy left pointer were about to pass a by end b, then immediately before removing a the retained prefix of that optimum would still be genuinely feasible. Its exact deficit would be at most k. Historical high is at least the true live maximum, so relaxed deficit cannot be greater than exact deficit and cannot demand that removal. Contradiction. At end b, left<=a, so the retained width is at least the optimum. Soundness prevents it from being larger. Both inequalities are needed.

Neither inequality proves final positions are feasible. They prove the number is the optimum. An implementation that prints replacements from the final lazy range silently changes its output promise.

## Fixed-target, exact and historical choices

Use fixed-target scans to derive the pattern from binary invalid-unit counting. Each target has its own mismatch sum and exact feasible range. Across 26 targets it takes O(26 n), and the explicit comparator preserves earliest start despite target-first traversal order.

Use the combined exact histogram to return a witness without rereading the text once per target. It also takes O(26 n), but shares counts across targets. Use historical high when length alone is enough and the proof above matches the exact loop. It takes O(n) with O(26) extra space. All three include O(n) validation and none modifies input.

The quadratic running-count reference takes O(n²+26 n). Its maximum can safely increase without recomputation because that inner candidate never removes a letter. That condition does not carry over to an exact sliding range.

## Models that need different reasoning

No-repeat windows require counts<=1, not a small total minority count. A minimum occurrence-cover window shrinks while valid and scores before validity is lost; replacement windows repair invalidity and then maximize width. Fixed-width anagram matching compares exact multiplicities against a supplied target. These are not interchangeable uses of a frequency array.

With weighted edits, restricted destinations or swaps, keeping a most frequent letter may not minimize the operation count. Arbitrary symbols also change validation and maximum maintenance. Replacing an array with a map does not prove those broader contracts.

Revision question: can high be used to compute the number of edits in the final range? No. It may belong to a previous range. Recount the selected exact range instead. Question: does one removal restore exact validity? Not always, as ABAB at end 5 shows. Question: why does historical length need no best variable here? Retained width never decreases; exact width does, so exact must save its best separately.
