# Filtered mirror frontiers

[Lesson](../09-two-pointers-technique/notes/09-valid-palindrome.md) | [Root](../README.md)

## Central idea and when it fits

I compare the first and last elements of a logical filtered view without building that view. Physical input positions and logical retained positions are different. A fixed retain predicate explains which positions may disappear for free. A fixed equality rule explains whether the next retained pair agrees. The logical sequence must preserve encounter order.

Typical wording is "ignore punctuation", "ignore case" and "reads the same backwards". These clues are only useful after the alphabet and equality are fixed. Here printable ASCII is required, letters and digits survive, and only A..Z fold. Skipping is a read operation, not an edit to the original String.

![Diagram: Filtered mirror frontiers](../09-two-pointers-technique/diagrams/filtered-mirror-frontiers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each pass: use the first matching rule"]
 B["Fewer than two positions: no mismatch"]
 C["Else left excluded: advance left, restart"]
 D["Else right excluded: retreat right, restart"]
 E["Else folded values differ: return mismatch"]
 F["Else equal: retire both, restart"]
 A ~~~ B
 B ~~~ C
 C ~~~ D
 D ~~~ E
 E ~~~ F
```

</details>

[Editable source](../09-two-pointers-technique/diagrams/filtered-mirror-frontiers.mmd).

## Preconditions and invariant

Every retained position belongs to exactly one ordered view. Equality is deterministic and independent of scan direction. At the loop boundary, every settled retained pair outside the unresolved physical interval agrees under that equality. A skipped excluded position contributes no retained element, so moving that endpoint keeps the same obligation. When both endpoints survive, they must pair with each other in any full palindrome of this fixed view. Equality settles them. Inequality disproves the claim.

Progress is physical interval length, not the number of retained positions guessed in advance. Left increases or right decreases on every non-returning iteration. Total moves are at most n. No stack, sort, frequency map or window rescan is needed. The general idea does not make arbitrary normalization streamable: a normalization that combines or expands multiple input symbols needs its own proof and boundaries.

## Template implementation

[FilteredMirrorScan.java](templates/FilteredMirrorScan.java) is a complete standalone Java 17 class, including validation and helpers. It uses a full validation pass followed by lazy endpoint skips. Null and nonprintable/non-ASCII input reject; empty input succeeds. The template is separately compiled and checked against an independent filtered oracle before registration.

For input `!Aa?`, skip physical 0. Compare A at 1 with the excluded ? at 3 only after skipping 3. A/a then match, boundaries cross, true. For `0P`, neither endpoint is excluded, and folding P gives p, not 0. The answer is false. For `...`, repeated left skips stop when only one position remains; there is no unchecked search past the string.

The complete class below is the separately compiled template, including every helper.

```java
import java.util.Objects;

/** Printable ASCII only; retain A..Z, a..z and 0..9, fold ASCII capitals. */
public final class FilteredMirrorScan {
    private FilteredMirrorScan() { }
    public static boolean isPalindrome(String text) {
        Objects.requireNonNull(text, "text");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < 32 || c > 126) throw new IllegalArgumentException("expected printable ASCII");
        }
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            char a = text.charAt(left);
            char b = text.charAt(right);
            if (!kept(a)) { left++; continue; }
            if (!kept(b)) { right--; continue; }
            if (lower(a) != lower(b)) return false;
            left++;
            right--;
        }
        return true;
    }
    private static boolean kept(char c) {
        return (c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
    }
    private static char lower(char c) {
        return c >= 'A' && c <= 'Z' ? (char) (c + ('a' - 'A')) : c;
    }
}
```

## Costs and alternatives

With validation included, time is Theta(n) and extra state is O(1). A buffered retained-index baseline also takes Theta(n) time but allocates O(n) storage. It can be preferable when subsequent logic needs retained random-access coordinates. A filtered reverse-copy baseline is simple for a boolean but does not itself retain physical mismatch positions. An iterative range helper avoids recursive stack growth. A whole-string reverse may also have different surrogate treatment outside the ASCII contract.

One deletion allows a retained mismatch to branch once into two ranges. It is not the same predicate. Center expansion answers where palindromes occur, not whether the full filtered view agrees. Sorted pair elimination moves an endpoint because of an inequality bound; no such ordering argument exists here. Reversal writes mirrored destinations; this check is read-only. Same-cut splicing instead changes which source supplies a whole middle interval.

## Common mistakes and failure conditions

A helper that searches until it finds a retained character without a boundary check fails on all-punctuation input. Folding by adding 32 to every character corrupts digits and lowercase letters. Character.isLetterOrDigit accepts more than the ASCII ranges; charAt also does not decode supplementary values. Ignoring every retained mismatch changes the problem to an unspecified edit budget. Looking only at the adjacent retained value is not a proof that a deletion branch succeeds.

[Worked traces](../09-two-pointers-technique/worked-examples/filtered-mirror-and-splice-ledger.md), [selection comparison](../09-two-pointers-technique/comparisons/filtering-edits-and-splice-boundaries.md) and [practice](../09-two-pointers-technique/problem-sets/filtered-mirrors-practice.md) keep these contracts separate. Existing [matched-frontiers](palindrome-matched-frontiers.md) and [opposite-direction placement](opposite-direction-placement.md) stay unchanged. Later source mappings remain separate work.
