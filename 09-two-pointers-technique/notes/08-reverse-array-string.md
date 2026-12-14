# Reverse array or string, choose the destinations before moving pointers

## The two ends need a reason to move

Reversal is a positional promise. For n items, original position i belongs at n-1-i. In [9,2,7,4,5], nine belongs at the far right and five belongs at the far left. One swap settles both destinations. That is why both pointers can move. No sortedness, value comparison or search target is needed.

The source maps this row to Opposite-Direction Pointers. I separate placement from elimination because both use a left and right index but justify movement differently. [Sorted pair sum](03-pair-sum-in-sorted-array.md) discards an endpoint only after an inequality proves its partners impossible. Reversal already knows both destinations. [The pattern guide](../../patterns/opposite-direction-placement.md) gives the reusable interval proof. [The comparison](../comparisons/reversal-placement-versus-elimination.md) explains why seeing two indices is not enough to choose the method.

This is a fresh pattern-selection lesson. Earlier [array reversal](../../04-arrays/notes/05-reverse-an-array.md), [string reversal](../../05-strings/notes/02-string-reversal.md) and [opposite-end basics](01-opposite-direction-two-pointers.md) remain unchanged. Their existing code and practice are prerequisites, not automatic completion of this source row. The new implementation adds alternating selected blocks and word-order restoration, where selecting the interval matters as much as swapping it.

## Unit, owner and interval

Read [same-direction pointers](02-same-direction-two-pointers.md), the earlier array/string notes and [linear complexity](../../02-time-and-space-complexity/notes/07-linear-complexity-o-n.md). A char is one UTF-16 unit. It is not necessarily a full code point or displayed character. The new raw-unit range method may split a surrogate pair. The official 344 and 541 ASCII inputs avoid that issue. No new grapheme segmentation is claimed.

ReversalSelection rejects null. A positive k is required for alternating blocks, including on empty input. Its int copy method returns a fresh array, even for empty input; its int mutator changes the supplied array. Both accept every int payload and never perform arithmetic on payloads. The String block wrapper allocates a char array and a returned String. Calling its inner swap loop constant-space does not make that whole wrapper constant-space.

reverseUnits changes exactly a checked half-open [from,to) range in the caller's char array. Validate 0<=from<=to<=length before any write. Empty ranges are valid. The int block methods reverse up to k items, skip up to k, then repeat. They permit k larger than length, including Integer.MAX_VALUE, as a library extension beyond official 541's k<=10000. Methods do not promise rollback after concurrent modification; input must not be changed by another thread during a call.

## A direct construction baseline

For a range of length m, a new result offset j reads original[from+m-1-j]. Every source remains unchanged, so the proof is direct: the first j output slots already match the mapping, and the next assignment establishes one more. This is linear time with m new output slots.

copiedBlocks applies that mapping separately inside each selected block. It copies skipped blocks without changing their order. reverseBlocks performs the same permutation on the original array with scalar state. This removes result allocation when mutation is allowed, not an asymptotic time factor. Both are linear in input length. Do not call a fresh output buffer an invalid algorithm when the caller asked for a copy; it is invalid only for a different ownership or space contract.

## Settle mirror partners without losing the old left value

For a selected interval set left=from and right=to-1. Save the old left value, copy the old right into left, then copy saved into right. Only then move both boundaries. Saving an index instead of the payload does not preserve the overwritten value. At equality the center maps to itself. When the pointers cross there is no unresolved item.

![Diagram: Reverse array or string, choose the destinations before moving pointers](../diagrams/08-reverse-array-string.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 9,2,7,4,5<br/>Reverse first 3, skip next 3"] --> B["Selected interval 0 to 3<br/>Mirror partners 0 and 2"]
 B --> C["Save 9; move 7 then 9<br/>7,2,9,4,5"]
 C --> D["Center 2 stays<br/>Skipped 4,5 stays<br/>All selected destinations final"]
```

</details>

[Editable source](../diagrams/08-reverse-array-string.mmd).

Before each body, positions outside the current live interval but inside the selected range already contain their required original mirror values. The live interval still holds the original values needed for the remaining swaps. Positions outside the selected range are untouched. A swap settles its two endpoints and changes no interior source. This preserves all three facts. The number of unresolved mirror pairs decreases by one each time, proving termination.

For [9,2,7,4,5], k 3 selects indices 0..2 and skips 3..4. Swap zero/two to get [7,2,9,4,5]; the selected center two stays. Skipped four/five keep their order. Reversing the whole array would be a different answer. [The worked ledger](../worked-examples/reversal-block-and-word-ledger.md) traces final short blocks and a word buffer.

## Select each block without overflow

A common loop uses `start += 2*k` and `end = start+k`. That is safe under official 541's small bounds but not for all positive Java int k. The reusable method instead takes count=min(k,n-from), reverses that many, advances from by count, then advances by min(k,n-from) to skip. Each addition is bounded by remaining array length. It never computes `2*k` or an unchecked from+k.

The intervals are disjoint. A completed reverse/skip pair leaves from at the next unprocessed original block boundary. Within selected blocks the mirror proof applies. Skipped blocks remain original. A positive k consumes at least one item per outer iteration, so termination does not depend on overflowing arithmetic. If the final remainder is shorter than k, all of it reverses. If it lies between k and 2k, only the first k reverse.

## Reverse words, then restore what must stay inside each word

For word order, reversing every unit changes both word order and each word's internal order. Reverse each word interval again to restore its units. Only literal space U+0020 is a separator in these methods. Tabs and newlines remain word content, not whitespace to normalize. Empty/all-space input returns an empty result as a library extension; official 151 guarantees at least one word.

wordsByBackwardScan is a linear baseline: skip spaces from the end, find the preceding word, append it forward, and repeat with one separator between outputs. It constructs a result buffer. wordsInPlace reverses the caller's entire char buffer, restores each scanned word, then compacts it to a prefix with one space between words. It returns the meaningful prefix length. The physical suffix is unspecified, not padded or erased. wordsByReversals wraps this with a working copy and returned immutable String.

Before compaction, the current word is restored in its original source interval. Earlier output cannot have overwritten it. For the first word write<=start. For later words, at least one separating space has been consumed, so inserting one output separator still leaves write<=start. Copying the word forward therefore never targets beyond its current source index. The next unread region survives. This is a read/write proof layered on the mirror proof, not evidence that all two-pointer methods are interchangeable.

Each word's units are reversed twice, restoring its exact original unit sequence, even when it contains unpaired surrogates. Word order is still defined only by literal spaces. Raw selected-block reversal does not have this double-restoration guarantee. Neither operation implements Unicode word segmentation or reverses displayed grapheme clusters.

## Complete compiled Java

```java
package atlas.twopointers;

import java.util.Objects;

/** Mirror placement, with the unit and owner kept explicit. */
public final class ReversalSelection {
    private ReversalSelection() {}

    /** Fresh int result, selected blocks reversed and alternate blocks unchanged. */
    public static int[] copiedBlocks(int[] values, int k) {
        Objects.requireNonNull(values, "values");
        checkBlock(k);
        int[] result = new int[values.length];
        for (int from = 0; from < values.length; ) {
            int reversed = Math.min(k, values.length - from);
            for (int i = 0; i < reversed; i++) {
                result[from + i] = values[from + reversed - 1 - i];
            }
            int rest = values.length - from - reversed;
            int skipped = Math.min(k, rest);
            for (int i = 0; i < skipped; i++) {
                result[from + reversed + i] = values[from + reversed + i];
            }
            from += reversed + skipped;
        }
        return result;
    }

    /** Same block permutation in caller storage; never computes 2*k. */
    public static void reverseBlocks(int[] values, int k) {
        Objects.requireNonNull(values, "values");
        checkBlock(k);
        int from = 0;
        while (from < values.length) {
            int reversed = Math.min(k, values.length - from);
            for (int left = from, right = from + reversed - 1; left < right; left++, right--) {
                int saved = values[left];
                values[left] = values[right];
                values[right] = saved;
            }
            from += reversed;
            from += Math.min(k, values.length - from);
        }
    }

    /** UTF-16 unit blocks. ASCII judge 541 is a narrower input contract. */
    public static String reverseUnitBlocks(String text, int k) {
        Objects.requireNonNull(text, "text");
        checkBlock(k);
        char[] buffer = text.toCharArray();
        int from = 0;
        while (from < buffer.length) {
            int count = Math.min(k, buffer.length - from);
            reverseUnits(buffer, from, from + count);
            from += count;
            from += Math.min(k, buffer.length - from);
        }
        return new String(buffer);
    }

    /** Half-open raw UTF-16 range, validated completely before any write. */
    public static void reverseUnits(char[] values, int from, int to) {
        Objects.requireNonNull(values, "values");
        Objects.checkFromToIndex(from, to, values.length);
        for (int left = from, right = to - 1; left < right; left++, right--) {
            char saved = values[left];
            values[left] = values[right];
            values[right] = saved;
        }
    }

    /** Backward word scan. Only literal U+0020 separates words. */
    public static String wordsByBackwardScan(String text) {
        Objects.requireNonNull(text, "text");
        StringBuilder result = new StringBuilder();
        int end = text.length();
        while (end > 0) {
            while (end > 0 && text.charAt(end - 1) == ' ') end--;
            if (end == 0) break;
            int start = end;
            while (start > 0 && text.charAt(start - 1) != ' ') start--;
            if (result.length() != 0) result.append(' ');
            result.append(text, start, end);
            end = start;
        }
        return result.toString();
    }

    /** Returns the meaningful prefix length; suffix values are deliberately unspecified. */
    public static int wordsInPlace(char[] buffer) {
        Objects.requireNonNull(buffer, "buffer");
        reverseUnits(buffer, 0, buffer.length);
        int read = 0;
        int write = 0;
        while (read < buffer.length) {
            while (read < buffer.length && buffer[read] == ' ') read++;
            if (read == buffer.length) break;
            int start = read;
            while (read < buffer.length && buffer[read] != ' ') read++;
            // Restore each word before its original source slots can be compacted.
            reverseUnits(buffer, start, read);
            if (write != 0) buffer[write++] = ' ';
            for (int at = start; at < read; at++) buffer[write++] = buffer[at];
        }
        return write;
    }

    /** Immutable String wrapper allocates a working array and returned String. */
    public static String wordsByReversals(String text) {
        Objects.requireNonNull(text, "text");
        char[] buffer = text.toCharArray();
        int length = wordsInPlace(buffer);
        return new String(buffer, 0, length);
    }

    private static void checkBlock(int k) {
        if (k <= 0) throw new IllegalArgumentException("k must be positive");
    }
}
```

[Compiled source](../src/main/java/atlas/twopointers/ReversalSelection.java) | [Library tests](../src/test/java/atlas/twopointers/ReversalSelectionTest.java) | [Practice adapter tests](../src/test/java/atlas/twopointers/ReversalPracticeTest.java). From root run `mvn -pl 09-two-pointers-technique -am test`, then `java -cp 09-two-pointers-technique/target/classes atlas.twopointers.ReversalSelectionDemo` after compilation. The [demo source](../src/main/java/atlas/twopointers/ReversalSelectionDemo.java) shows original versus mutated ownership and the meaningful word prefix.

## Costs and edge cases

A selected interval of m units performs exactly floor(m/2) swaps and two array writes per swap. Equal payloads do not skip swaps. Copying all selected/skipped blocks assigns every result slot once. Int block methods take O(n+1) time; mutating workspace is O(1), while copied output retains n new slots. k 1 can leave values unchanged while still visiting block boundaries. k>=n reduces to whole-array reversal. These are not numeric overflow cases because payloads are only moved.

The char range loop takes O(m+1) time and O(1) auxiliary state. The immutable String block wrapper still takes O(n+1) time and O(n) working/output storage. Both word algorithms take O(n+1) time: scans consume disjoint regions; the total lengths of all restored/copied words are at most n. wordsInPlace uses O(1) auxiliary state on an existing buffer. Its String wrapper allocates O(n) working space and up to O(n) output. The backward builder also uses O(n) output storage. No elapsed-time superiority is claimed.

Tests cover empty/singleton data, full-int payloads, repeated values, all valid short subranges, invalid-before-write ranges, huge positive k, selected short tails, long arrays and arbitrary UTF-16 units. Independent position/token oracles accompany involution checks; doing nothing twice is also an involution, so double reversal alone cannot validate the implementation. No sorting, case conversion or Unicode normalization occurs.

## Recognition, mistakes and practice

Choose mirror placement when destinations are fixed by position. Do not sort to reverse, swap every mirror pair twice, overwrite left before saving it, or use inclusive right=to for a half-open interval. Do not confuse reverse traversal with rearranging storage. Do not apply a sorted-pair inequality to an unsorted reversal problem. For word compaction do not return the full stale buffer or normalize tabs when only spaces are separators.

[The practice route](../problem-sets/reversal-selection-practice.md) keeps Easy 344 as a linked existing contract, adds Easy 541 selected blocks and Medium 151 word order with increasing hints and original complete Java. No Hard problem is added merely to fill a tier. Later palindrome and water/container source rows still need their own reviews.

## Revision and interview answers

Why can both endpoints move? Both destinations are final after one safe swap. Why is the middle untouched? Its mirror is itself. Does in-place swapping make a String-returning method O(1) space? No, count the working array and result. Why clamp by remaining length? It proves each addition stays representable and handles short final blocks. Why restore a word before compacting it? Its untouched source interval still holds all units needed for the second reversal. Why is an independent oracle needed alongside involution? Identity also satisfies involution but is not reversal.

[Chapter](../README.md) | [Root](../../README.md)
