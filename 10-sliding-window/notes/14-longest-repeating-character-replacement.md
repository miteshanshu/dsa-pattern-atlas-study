# Longest Repeating Character Replacement

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Start with the positions I would actually change

For `AABABBA` with one replacement, `[0, 4)` is `AABA`. Keep its three A occurrences and change the B at index 2. That makes four equal letters. The same budget cannot make `ABBA` uniform. Two A and two B means at least two changes, whichever target I choose. This small check matters because a fast length-only scan can finish on those invalid positions and still report the correct answer 4.

This row maps the PDF's Frequency Counting + Window technique. The earlier [Strings lesson](../../05-strings/notes/11-longest-repeating-character-replacement.md) remains a separate reviewed source occurrence. Here I derive a target-first scan, collapse it into an exact live mode, then recover an actual edit plan. A related implementation elsewhere does not complete this row by itself.

## What the operation allows

One operation changes one position to any uppercase English letter. Each changed position costs one. I can use at most k operations, not exactly k. The chosen substring is contiguous. Its characters do not have to be equal before editing. I do not reorder positions, delete letters, insert letters or swap two occurrences.

For a fixed target A, every non-A position inside the range needs one edit. For an unfixed target, choose a most frequent live letter. If width is w and its largest occurrence count is f, every target needs at least w-f edits and changing the other w-f positions achieves it. So the exact minimum is `width - liveMaximum`.

Frequency is multiplicity, not distinct count. `AAAAB` has two distinct letters but costs one edit; `ABABB` also has two but costs two. The operation and output explain which state to keep.

## Prerequisites and recognition

Read [frequency counting](../../08-hashing/README.md), [variable windows](07-variable-size-sliding-window.md), [individual zero flips](13-longest-subarray-of-1s-after-flips.md) and [half-open ranges](../../09-two-pointers-technique/README.md). I need occurrence counters, original string offsets, a longest-range objective and unit changes to a freely chosen letter. The fixed-target method is the previous individual zero-flip idea with `text[i] != target` as an invalid unit.

Seeing the word substring is only the start. The boundary proof is the important part. Appending one character adds one to width and at most one to the largest count, so minimum edit cost never falls. Removing one character subtracts one from width and at most one from that largest count, so cost never rises. An invalid start cannot become valid by extending farther right. That is why left never needs to move backward.

![Diagram: Longest Repeating Character Replacement](../diagrams/14-longest-repeating-character-replacement.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Choose a contiguous range] --> B[Keep one target letter]
 B --> C[Cost is width minus target count]
 C --> D[Choose a live mode for minimum cost]
 D --> E[Discard starts whose exact deficit is too large]
 E --> F[Score a genuinely feasible range]
 F --> G[Return earliest best and actual edit indices]
```

</details>

[Editable diagram](../diagrams/14-longest-repeating-character-replacement.mmd).

## Build the straightforward reference

Enumerate each start, initialize 26 zero counts, then extend its end while maintaining the largest count. No removal happens in that inner scan, so `maximum = max(maximum, addedCount)` is exact there. Score any candidate within budget. Once a candidate is too expensive, later ends for this same start cannot repair it, so the reference can break early.

The [compiled quadratic method](../src/main/java/atlas/window/ReplacementFrontier.java) implements that process. Worst-case time is O(n²+26 n), including each fresh histogram, and live extra space is O(26). A large budget or equal-letter input forces all ranges to be considered. Upfront whole-string validation is O(n). Early stopping does not make this a generally linear method.

## Fix a target before finding the range

For each of 26 possible targets, count mismatches in one live range. Add right. While mismatches exceed budget, remove left and undo its mismatch contribution. Then score the retained range. Every discarded start has too many mismatches and stays too expensive on extension. This is O(26 n) time with constant scalar live state per target. Enumerating targets changes no input and preserves positions.

```java
    public static Range byFixedTargets(String text, int budget) {
        validate(text, budget);
        Range best = new Range(0, 0);
        for (char target = 'A'; target <= 'Z'; target++) {
            int left = 0, changes = 0;
            for (int right = 0; right < text.length(); right++) {
                if (text.charAt(right) != target) changes++;
                while (changes > budget) {
                    if (text.charAt(left++) != target) changes--;
                }
                int end = right + 1;
                if (improves(left, end, best)) best = new Range(left, end);
            }
        }
        return best;
    }
```

The code depends on `validate`, `improves` and `Range` in the linked compiled class. It compares both length and start. The start tie check matters here because targets are scanned in alphabetic order, not candidate-position order. For `BAAAB` with budget 1, the earliest maximum must win regardless of which target discovered another equal-length range first.

## Keep all target counts in one live histogram

Instead of rereading the text 26 times, maintain 26 live counters together. A scan of these counters finds the exact mode. Add right, recompute mode, and remove left while the exact deficit is too high. Recompute mode after every removal. A departing modal letter might tie another letter, lose its lead or remain the mode, so decrementing one scalar maximum blindly is unsafe.

At the score point, the live range is genuinely feasible. It also has the earliest feasible start for that end. Any earlier start was discarded when it was invalid; extension cannot restore it. Thus this retained range is at least as long as every valid range ending there. Taking the best over all ends finds the global optimum. [The proof page](../explanations/replacement-frontier-proof.md) separates state accuracy, safe deletion, completeness and tie handling.

`exact(text, budget)` calls the same scanner with zero retained diagnostics. This saves trace output, not validation or scanning. Use [the complete standalone class](../native/replacement-frontier-template/ReplacementWindow.java) if a plain Java 17 compiler is preferable to Maven. The [template guide](../explanations/replacement-frontier-contract.md) states every helper and output rule.

## Walk the real scan

The demo uses `AABABBA`, budget 1. End is exclusive. Ends 1, 2, 3, 4 retain left 0, with exact mode counts 1, 2, 2, 3 and deficits 0, 0, 1, 1. The best grows through `[0, 4)`.

Adding the B at end 5 produces A count 3 and B count 2 across five positions, deficit 2. Removing the first A leaves A count 2 and B count 2 across four positions, still deficit 2. Remove the next A too. The live range is now `[2, 5)`, `BAB`, mode B count 2, deficit 1. A single removal was not enough for exact validity.

End 6 retains `[2, 6)`, `BABB`, mode B count 3, deficit 1. It ties width 4 but starts later, so best stays `[0, 4)`. End 7 first adds A, then needs two removals to reach `[4, 7)`, `BBA`, deficit 1. The complete seven [actual stdout steps](../worked-examples/replacement-frontier-ledger.md) explain those transitions. The returned plan targets A and edits original index 2 only.

## Why a historical maximum is a different promise

The length-only method keeps a nondecreasing high count and removes at most one position on relaxed overflow. Its final live range can fail exact feasibility. It is not an approximate algorithm for the length; it needs a different proof showing that every width growth had some real witness and no optimum was missed. [The comparison](../comparisons/replacement-frontier-versus-historical.md) gives both directions of that argument.

Do not use its final left pointer as a returned witness. Do not choose edit positions from its stale count. If the caller asks which range and which letters to replace, the exact method is the simpler contract even though it rescans 26 counters.

## Contract, complexity and boundaries

The checked core accepts empty input, which returns `[0, 0)`, no target and no edits. Nonempty text must consist entirely of A through Z. Null, negative budget, non-A-Z code units and negative diagnostic caps are rejected. A budget above length is valid, including Integer.MAX_VALUE. Comparisons subtract the count from the width instead of adding the budget to a count, avoiding overflow in a `maximum+k` expression. Input String is immutable and never changed.

The selected range is longest, then earliest start. Its target is the alphabetically first tied mode, and its ascending edit list contains exactly the positions not already that target. The plan minimizes edits within the selected range; choosing earliest start has priority over minimizing edits across all equally long ranges. [Contract details](../explanations/replacement-frontier-contract.md) distinguish verified method results from manually constructed record shapes.

Exact scanning takes O(26 n) time. There are n additions and at most n removals; each rescans at most 26 counters. Live scan state is O(26). Trace output retains O(min(cap, n)) immutable snapshots. Planning makes two more passes over the selected range and retains one index per actual edit. That output space can be O(n). Historical length takes O(n) time and O(26) space. These statements include validation and do not treat an unbounded alphabet as 26.

At k=0, only equal runs survive. One letter needs zero edits. All-equal input works with zero budget. All-distinct input gives at most k+1 positions until input length is reached. These examples are reasoning checks, not separate hard-coded branches.

## Failure cases and comparisons

Weighted replacement costs break the simple mode formula. With three A and two B, if replacing A by B costs 1 but B by A costs 10, the most frequent target is not cheapest. Restricted targets, swaps and edits that change positions need new cost arguments. Arbitrary Unicode text also needs a defined unit: a UTF-16 code unit is not necessarily a visible character. This library rejects those cases instead of quietly changing the model.

A cover window has the opposite movement objective. It shrinks while all required occurrences are present to minimize length. A no-repeat window caps each live multiplicity at one. A fixed-width anagram window requires a supplied target histogram. Similar loops do not make these conditions interchangeable.

## Practice, revision and interview reasoning

[Practice](../problem-sets/replacement-frontier-practice.md) builds from Easy 1446 Consecutive Characters to Medium 424 Longest Repeating Character Replacement and Hard 76 Minimum Window Substring. Each has hints, its own original native solution and independently checked cases. 76 is a contrast, not the same replacement algorithm. No online acceptance or personal solve history is claimed.

For revision, derive w-f before writing the loop. Then prove extension cannot lower it and removal cannot raise it. Decide whether the output is a length or a verifiable witness. Recompute the live mode for a witness. Keep a separate best range rather than returning the final range.

Interview question: why not decrement maximum when a modal letter leaves? Because another letter may still share the same count, or may become the new maximum. The frequency array is enough to recover the answer safely across 26 letters.

Interview question: why can exact shrinking remove more than one position? At end 5 of the example, the first removal lowers width and maximum together, leaving deficit unchanged. Only the second removal lowers the deficit.

Interview question: does zero trace retention imply early return? No. An invalid final code unit must still be rejected, and every candidate must still be processed. A cap controls saved output only.

Return to [Sliding Window](../README.md) or continue through the exact PDF index. This occurrence does not finish later monotonic deque, odd-count or median rows.
