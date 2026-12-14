# Exact replacement window template

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Prefer a witness when the caller needs positions

This template keeps an exact live maximum and returns the earliest longest half-open range for uppercase English text. It is not the historical high template. The [source note](../05-strings/notes/11-longest-repeating-character-replacement.md) gives the full contract, validation and examples; [ReplacementWindows.java](../05-strings/src/main/java/atlas/strings/ReplacementWindows.java) is the runnable source.

![Diagram: Exact replacement window template](../05-strings/diagrams/replacement-window-template.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Validate uppercase text and budget] --> B[Add the next occurrence]
 B --> C[Recompute exact live maximum]
 C --> D[Shrink until cost fits]
 D --> E[Score this valid range]
 E --> F[Keep earliest equal-length witness]
```

</details>

[Editable source](../05-strings/diagrams/replacement-window-template.mmd).

## Template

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

`Range` is an immutable record with start/end and a derived length. `validate` rejects null, negative budget and every non-A-Z input before scanning. `maximum` returns the largest of exactly 26 live counters. Keep these helpers from the compiled source rather than assuming the excerpt alone is a standalone class.

Add the incoming occurrence before testing cost. Remove left while `width - maximum(counts) > budget`. Score only after exact validity is restored. Update only on a strict increase so the first equal-length witness stays. The empty string leaves the initial `[0,0)` answer. A budget above n is accepted by the library without adding large integers in the condition.

## Why it is safe to reuse

The optimum target letter gives edit cost width minus maximum. Extension cannot lower that cost, so an invalid start cannot recover by extending right. Removal cannot raise it, so shrinking eventually restores validity. Each boundary moves at most n times and each maximum check scans 26 entries: O(26n) time and O(26) extra space. Validation adds O(n), not another alphabet factor.

For `AABABBA`, k=1, the answer is `[0,4)`. For `ABAA`, k=0, it is `[2,4)`. For empty input it is `[0,0)`. Null, negatives, lowercase, punctuation, NUL and surrogate units are rejected; this is not a Unicode normalization operation. If the operation, alphabet, cost model or output changes, re-prove those parts instead of treating this loop as universal.

The [historical comparison](../comparisons/exact-vs-historical-window-maximum.md) explains the cheaper length-only alternative. Its final live positions cannot replace this exact witness. The [practice guide](../problem-sets/replacement-window-practice.md) includes the ordinary 424 signature and verified examples.
