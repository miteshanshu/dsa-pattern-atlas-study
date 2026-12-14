# Sliding Window + Frequency Counting

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Recognition starts with the edit operation

This source label belongs to Atlas 05.11. The operation changes one uppercase English letter to any other letter at unit cost. A candidate is a contiguous substring, and the goal is its maximum possible width after at most k changes. Contiguity alone is not a sliding-window proof. The count-based validity rule supplies that proof.

The cheapest target is a most frequent letter. For width w and maximum occurrence count f, at least w-f letters differ from any best target, and changing exactly those letters is enough. Therefore `w-f <= k` is exact. This fails for weighted edits, restricted target choices or position-dependent costs unless a new cost argument is supplied.

![Diagram: Sliding Window + Frequency Counting](../05-strings/diagrams/replacement-frequency-window.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[One edit changes one unit] --> B[Keep a most frequent letter]
 B --> C[Prove width minus count is exact]
 C --> D[Extension cannot lower edit cost]
 D --> E[An invalid start can be retired]
 E --> F[Exact counts produce a witness]
```

</details>

[Editable source](../05-strings/diagrams/replacement-frequency-window.mmd).

## Exact movement and correctness

Extend by one unit. Width rises by one; f rises by at most one. Cost cannot fall. Remove one unit. Width falls by one; f falls by at most one. Cost cannot rise. An invalid start stays invalid if only the right endpoint moves. Retiring it loses no future valid range with that start.

Maintain counts for the current range. Add right, shrink while exact cost is too large, then score. Induction gives a valid live range at every score point. The left frontier is the earliest start not yet ruled out for that right endpoint. Every optimum ending there is no longer than the scored valid range, or its earlier start was already proved invalid. Strict length improvement retains the earliest original start across right endpoints.

The [exact template](../templates/replacement-window-template.md) and [compiled implementation](../05-strings/src/main/java/atlas/strings/ReplacementWindows.java) show the code. The actual 26-count maximum is recomputed after removals, not decremented by guessing whether a departed value was the only maximum.

This is the compiled library method. `validate`, `maximum` and the immutable `Range` record are in the linked implementation. The [template page](../templates/replacement-window-template.md) explains those dependencies and boundaries.

## Template implementation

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

## Historical high needs a record-growth proof

For length only, keep a nondecreasing high count and allow one removal when the relaxed cost exceeds k. Candidate width never decreases. Before an iteration w <= high+k. Adding one unit changes w by one and high by zero or one, so at most one removal restores that bound. Arithmetic in code subtracts high rather than adding k.

When high increases, its occurrences are genuinely present in the pre-removal live range. A new width at that moment is valid because it is at most the new high+k. While high is fixed and no removals occur, those occurrences stay in the range, so every growing width up to high+k is also valid. Once a removal occurs at a fixed high, retained width is high+k and cannot grow further before high increases. Every newly recorded width therefore has an actual feasible witness in the scan's history. This proves the reported length cannot exceed the optimum.

For the other direction, high is always at least the true live maximum. If a candidate with fixed start is genuinely valid through its ending point, the relaxed cost cannot demand removal of that start while the whole candidate is retained. The frontier cannot cross the candidate's start before its end is scored. Thus an optimum length is not missed. This does not make the final live range valid; the witness may have occurred earlier. See the [stale trace](../worked-examples/replacement-stale-maximum-trace.md).

## Selection, variants and failure cases

Use exact live maximum when returning a real range, explaining a concrete change plan or supporting a downstream consumer that checks validity. Use historical high only when the output is length and the record-growth argument applies unchanged. The [comparison](../comparisons/exact-vs-historical-window-maximum.md) keeps those contracts separate.

An independent target-letter reference enumerates starts and ends and counts mismatches, using O(26n²) time and O(1) extra space. Exact scanning takes O(26n), historical scanning O(n), both O(26) extra state. Fixed 26 is not an unbounded dictionary. Supporting arbitrary symbols changes validation, storage and maximum maintenance; UTF-16 units also do not automatically mean user-perceived characters.

Do not count distinct symbols, delete multiplicity, sort away original positions, return a stale final range, or claim an exact witness after only a relaxed check. At k=0, runs matter. Empty input and budgets above n are explicit library extensions. For null, negatives and non-A-Z inputs see the [source note](../05-strings/notes/11-longest-repeating-character-replacement.md).

Revision: derive the cost, prove both boundary monotonicities, then explain why stale high needs two inequalities about the optimum instead of a valid-live-window invariant. Practice is [424](../problem-sets/replacement-window-practice.md). Earlier [distinct windows](distinct-window-set.md) remove repeats, not minority counts. Later source occurrences of this technique do not become complete because this guide exists.
