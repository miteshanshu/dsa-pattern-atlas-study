# Valid Palindrome: skip what the contract excludes

[Chapter](../README.md) | [Root](../../README.md) | [Prior string contracts](../../05-strings/notes/03-palindrome-checking.md)

## The question before the pointers

I first write down the sequence that must read the same both ways. In this row, the direct practice contract retains ASCII letters and digits, ignores printable punctuation and spaces, and folds A through Z to a through z. The raw input need not look symmetric. `A,a` becomes `aa`. `0P` becomes `0p` and fails because digits are retained.

The PDF maps this row to Two Pointers + Character Skipping. The word "skipping" does not grant an edit budget. An exclamation mark is excluded by definition, so passing it costs no deletion. A retained unequal letter cannot be skipped for free. This is the important difference from one-deletion 680, already implemented in the earlier string chapter.

The earlier [palindrome lesson](../../05-strings/notes/03-palindrome-checking.md) and [matched-frontiers guide](../../patterns/palindrome-matched-frontiers.md) stay unchanged. This later row gets its own pattern-selection review, physical mismatch witness and same-cut transfer. It does not recount earlier coverage.

## Prerequisites and recognition clues

Read [opposite-direction pointers](01-opposite-direction-two-pointers.md), [reversal selection](08-reverse-array-string.md) and [string representation](../../05-strings/notes/03-palindrome-checking.md). A sequence with meaningful order, a full-input mirror requirement and a fixed rule for excluded positions suggests an outside-in scan. Sorting would destroy the question. Frequency counts could answer whether a rearrangement exists, not whether this order is valid. A longest-substring request would need a different search over possible boundaries.

## Two coordinate systems

The physical string ` .A,b:C,a! ` has eleven UTF-16 positions. Retained positions are 2, 4, 6 and 8, holding A, b, C and a. Their folded sequence is abca. Physical 2 pairs with 8 and matches. Physical 4 pairs with 6 and fails. The returned witness is `(4,6)`, not logical `(1,2)`. These are positions in the original string, which is never changed.

An optional mismatch is empty when the filtered sequence is a palindrome. Empty here means success, not missing input. An all-punctuation or empty string has no unequal retained pair, so it succeeds. Null rejects. The library validates the whole printable-ASCII alphabet before answering, even if an early pair would fail. This keeps invalid suffixes from being hidden by early return.

![Diagram: Valid Palindrome: skip what the contract excludes](../diagrams/09-valid-palindrome.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Physical positions: 2 4 6 8"] --> B["Retained values: A b C a"]
 B --> C["Folded outer pair A / a matches"]
 C --> D["Skip excluded positions on either side"]
 D --> E["Next retained pair: b / C"]
 E --> F["Return original positions 4 and 6"]
```

</details>

[Editable source](../diagrams/09-valid-palindrome.mmd).

## Start with a buffered baseline

Collect every retained physical position into an int array in encounter order. Compare the first with the last, then the second with the second-last. Fold only ASCII capitals for equality. Return the first unequal retained pair encountered from the outside. This directly implements the logical sequence without losing original coordinates. It needs O(n) array storage and O(n) time. Building a reversed String would also work for a boolean answer, but loses the direct mismatch-to-source mapping unless positions are retained separately.

The baseline is useful when later work needs random access to retained positions. It is not incorrect just because it allocates. I replace the position array only when the answer can be decided by consuming each end once.

## Remove the position array

Keep left at 0 and right at n-1. If the left position is excluded, increment only left and restart. Otherwise if the right position is excluded, decrement only right and restart. Only when both are retained do I fold and compare. An unequal pair is the witness. An equal pair retires both positions. Stop once fewer than two physical positions remain.

The [complete standalone template](../../patterns/templates/FilteredMirrorScan.java) returns a boolean. The library below returns the same first outer mismatch as the baseline. Their alphabets and equality rules are identical. The [pattern guide](../../patterns/filtered-mirror-frontiers.md) develops the invariant and failure cases separately.

## Why it works and stops

At the top of the loop, retained positions already retired from the left and right form equal folded mirror pairs. Skipping an excluded endpoint leaves that retained sequence unchanged. Matching endpoints extend the settled shell by one retained pair. A retained mismatch cannot be repaired by ignoring punctuation elsewhere because these are the next required mirror partners. With at most one unresolved retained value, no unequal pair remains.

Each step moves at least one boundary inward or returns. Neither boundary moves back. All skipping and comparison steps together consume at most n physical positions. There is no nested rescanning of the same range. If the pointers meet on an excluded position, no self-comparison is needed. An empty input begins with right=-1, and the loop never indexes it.

## Running Java and dry run

[FilteredMirrors](../src/main/java/atlas/twopointers/FilteredMirrors.java), its [demo](../src/main/java/atlas/twopointers/FilteredMirrorsDemo.java) and [tests](../src/test/java/atlas/twopointers/FilteredMirrorsTest.java) are compiled with Java 17.

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.FilteredMirrorsDemo
```

The demo prints mismatch left=4/right=6 for the eleven-position example, no mismatch for `!? ,`, and left=0/right=1 for `0P`. It also finds a cut at 3 for ulacfd/jizalu and no cut for xbdef/xecab. The [worked ledger](../worked-examples/filtered-mirror-and-splice-ledger.md) accounts for every pointer transition.

## Complexity and ownership

The streaming comparison uses O(1) working state and returns at most one constant-size record. Alphabet validation always visits all n positions, so the checked public method is Theta(n) even when its comparison phase fails immediately. The baseline allocates an n-slot int array, even if few positions survive. Both only read immutable Strings. The template has the same full validation pass. These are operation bounds, not runtime measurements.

Java charAt uses UTF-16 code-unit offsets. Printable ASCII is one unit per position. This implementation deliberately rejects non-ASCII rather than silently applying Character.isLetterOrDigit, Unicode normalization or grapheme rules. [Comparison](../comparisons/filtering-edits-and-splice-boundaries.md) shows why these choices can disagree.

## Practice, mistakes and revision

[Practice](../problem-sets/filtered-mirrors-practice.md) links existing direct 125 and one-deletion 680 unchanged. New Easy 2108 checks exact words in array order. New Medium 1616 asks whether one same-index splice can form a palindrome. Existing Hard 214 is a shortest-prefix-construction contrast, not a skipping algorithm. Current official statements and Java starters were read. Local tests never establish an online verdict.

Do not compare before resolving excluded endpoints. Do not skip retained mismatches, discard digits, lowercase with locale-dependent whole-string rules, or repeatedly allocate substrings and call that constant space. Guard every access, including the all-excluded case. A record identifies one contradiction, not a recommended edit or every mismatch.

For revision, trace `a,!B?b.a` and explain which punctuation moves only one boundary. Why does the checked wrapper not have constant best-case time? Why does a frequency map lose the required order? Why is a char-based Unicode filter not a drop-in implementation of this contract? Why can one-deletion logic not freely skip at every mismatch? Answer those before continuing to the later container row, which is still unfinished.

## Full compiled class

```java
package atlas.twopointers;

import java.util.Objects;
import java.util.Optional;

/** Printable-ASCII filtered equality, with physical mismatch positions. */
public final class FilteredMirrors {
    private FilteredMirrors() { }

    public record Mismatch(int left, int right) { }

    /** Empty means no unequal retained pair. Validate the whole input first. */
    public static Optional<Mismatch> buffered(String text) {
        validate(text);
        int[] positions = new int[text.length()];
        int size = 0;
        for (int i = 0; i < text.length(); i++) {
            if (retained(text.charAt(i))) positions[size++] = i;
        }
        for (int i = 0; i < size / 2; i++) {
            int left = positions[i];
            int right = positions[size - 1 - i];
            if (fold(text.charAt(left)) != fold(text.charAt(right)))
                return Optional.of(new Mismatch(left, right));
        }
        return Optional.empty();
    }

    /** Same first outer mismatch as buffered, with constant scan storage. */
    public static Optional<Mismatch> skipping(String text) {
        validate(text);
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (!retained(text.charAt(left))) { left++; continue; }
            if (!retained(text.charAt(right))) { right--; continue; }
            if (fold(text.charAt(left)) != fold(text.charAt(right)))
                return Optional.of(new Mismatch(left, right));
            left++;
            right--;
        }
        return Optional.empty();
    }

    private static void validate(String text) {
        Objects.requireNonNull(text, "text");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < 32 || c > 126)
                throw new IllegalArgumentException("expected printable ASCII");
        }
    }

    private static boolean retained(char c) {
        return (c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z')
                || (c >= 'a' && c <= 'z');
    }

    private static char fold(char c) {
        return c >= 'A' && c <= 'Z' ? (char) (c + ('a' - 'A')) : c;
    }
}
```
