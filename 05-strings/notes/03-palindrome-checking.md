# Palindrome Checking

[Strings](../README.md) | [Root](../../README.md)

## Topic introduction

A palindrome reads the same in both directions under a chosen equality rule. The phrase "same character" is not enough for Java. I first decide whether the sequence means UTF-16 code units, decoded code points or a filtered ASCII view. Only then do I compare mirrored endpoints.

Source 05.03 maps to Two Pointers. This lesson teaches a check on the whole supplied sequence. It does not find the longest palindromic substring, which has its own next source row and different search work.

## Why this concept exists

Building a reversed copy is a useful baseline, but checking equality does not require producing that copy. Once a mirrored pair matches, those positions never need another comparison. Two inward boundaries can keep only the unresolved middle. The same shape also supports filtering ignored endpoints and, with a separate proof, one permitted deletion.

## Prerequisites

Read [String Traversal](01-string-traversal.md), [String Reversal](02-string-reversal.md), [arrays](../../04-arrays/README.md), [complexity](../../02-time-and-space-complexity/README.md) and the [two-pointer boundary guide](../../patterns/two-pointers-boundaries.md). Know Java indices, a half-open interval and the difference between a char and a code point.

## Core explanation and exact contracts

`exactUnits` compares raw char values. Null rejects with NullPointerException; empty and singleton strings are palindromes. A single supplementary symbol occupies a high/low surrogate pair, so it is not a palindrome of two unequal code units.

`exactCodePoints` compares Java-decoded values. A well-formed surrogate pair is one value; an unpaired surrogate is visited as its own numeric value. A single supplementary symbol is therefore a palindrome here. This does not segment grapheme clusters, normalize canonically equivalent text or fold case. Combining marks remain separate values.

`filteredAscii` validates the entire input as printable ASCII, then keeps only A..Z, a..z and 0..9 and compares after ASCII case folding. Spaces and punctuation are ignored. Empty input, or an input with no retained values, returns true. The full validation pass is part of the library contract, even if a later comparison could stop early. Non-ASCII input and control characters reject rather than receiving an accidental Unicode interpretation.

`atMostOneUnitDeletion` accepts an arbitrary String and may remove zero or one UTF-16 position. It returns a boolean and never constructs or returns the edited string. A supplementary pair can be split by this broader unit contract; it is not a code-point deletion method. The official 680 adapter uses lowercase English input, where that distinction disappears.

Every method reads immutable input. Returned booleans use constant storage and no input copy. The judge adapters have ordinary signatures and independently enforce their stated alphabets. The library accepts empty input as a useful extension; the official problems require nonempty input.

## Visual explanation and detailed dry run

![Diagram: 03 palindrome checking](../diagrams/03-palindrome-checking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["level; left 0, right 4"] --> B["l equals l; outside pair settled"]
 B --> C["left 1, right 3; e equals e"]
 C --> D["left 2, right 2; middle needs no partner"]
 D --> E["All mirrored pairs equal; true"]
```

</details>

[Editable source](../diagrams/03-palindrome-checking.mmd).

For `level`, start with left 0 and right 4. Comparing l with l settles positions 0 and 4. Move to 1 and 3; e equals e, so those positions are settled too. Both boundaries reach 2. The central v mirrors itself and needs no comparison. The method returns true without reversing anything.

For `lever`, the first l and r disagree. Under exact equality, no interior work can repair that pair, so false is final. Under the deletion contract it would instead test the two possible endpoint omissions once.

## Brute-force baseline

For exact unit equality, copy all units into a reversed char sequence and compare with the original. This takes linear time and linear auxiliary storage, because every unit is copied and then compared. Do not use StringBuilder.reverse as a raw-unit oracle without checking its surrogate behavior. A direct backward char loop is explicit.

For decoded-value equality, materialize `text.codePoints().toArray()` and compare mirrored array values. That costs linear time and linear storage. It is an easy independent oracle, but not necessary for the final constant-space check.

For a deletion baseline, first test the original. Then remove each possible unit with two substrings and test the result. There are n candidate deletions, each building and checking O(n) units, so worst-case time is O(n squared), with O(n) live auxiliary storage when candidates are processed one at a time. Trying every candidate is correct but repeats most comparisons.

## Optimized approach and proof

For exact units, use closed endpoints left 0 and right n-1. The invariant is that every mirrored pair outside the unresolved interval has already matched. If the endpoints differ, the original sequence cannot be a palindrome. If they match, remove both from the unresolved interval. Its length decreases by two, so the loop terminates. With zero or one unit left, all required pairs have matched.

For decoded values, right is an exclusive UTF-16 boundary. `codePointAt(left)` reads the first unresolved value; `codePointBefore(right)` reads the last. Compare them, then move by each value's `Character.charCount`. Those calls consume a valid surrogate pair together and an unpaired surrogate singly. Boundaries stay at decoded-value boundaries until they meet or cross over a single central value. No substring, stream or code-point array is created in the implementation.

For ASCII filtering, retire ignored endpoints without comparing them. They do not belong to the defined sequence. Then compare folded retained values and move both boundaries. Checks use left < right so scanning punctuation cannot read outside the String. If both boundaries meet on a punctuation mark, its folded value equals itself and the result remains true. A retained digit is compared as a digit, not removed as punctuation.

The [matched-frontier guide](../../patterns/palindrome-matched-frontiers.md) gives the reusable invariant and its recognition limits. No sorting step belongs here: sorting would destroy the order that defines the question.

## One deletion at the first mismatch

Suppose earlier mirrored pairs matched, but text[left] differs from text[right]. A successful answer must remove one of those endpoints. Deleting only an interior unit leaves the unequal endpoints facing each other. Therefore test the closed range left+1..right, or left..right-1, with an exact unit check. If either is a palindrome, return true.

Why may the already-matched outside pairs stay? If a solution deleted a position in a matched outer shell, the equal unit at its mirrored end can be paired instead through the common shell. Repeatedly retaining equal outer endpoints preserves the possibility of an answer with at most one deletion. At the first unequal pair, the one remaining deletion has only the two endpoint choices. This is the useful reduction, not a rule that arbitrary matching positions can always be ignored under every edit budget.

Do not greedily choose whichever next unit matches without checking the whole residual range. Do not recursively keep allowing a deletion after every mismatch. Only one deletion is permitted. The two residual scans are linear; they do not create an exponential recursion tree.

## Java 17 implementation

The following class is copied byte-for-byte from [compiled source](../src/main/java/atlas/strings/Palindromes.java). [Adapters](../src/main/java/atlas/strings/PalindromeJudges.java), [demo](../src/main/java/atlas/strings/PalindromeDemo.java) and [tests](../src/test/java/atlas/strings/PalindromesTest.java) stay independent of this Markdown.

```java
package atlas.strings;

import java.util.Objects;

/** Palindrome checks with separate equality and input contracts. */
public final class Palindromes {
    private Palindromes() { }

    /** Exact UTF-16 code units, including unpaired surrogates. */
    public static boolean exactUnits(String text) {
        Objects.requireNonNull(text, "text");
        return rangeUnits(text, 0, text.length() - 1);
    }

    /** Java-decoded values, not grapheme clusters or normalized text. */
    public static boolean exactCodePoints(String text) {
        Objects.requireNonNull(text, "text");
        int left = 0;
        int right = text.length();
        while (left < right) {
            int a = text.codePointAt(left);
            int b = text.codePointBefore(right);
            if (a != b) return false;
            left += Character.charCount(a);
            right -= Character.charCount(b);
        }
        return true;
    }

    /** Printable ASCII only. Ignore punctuation/spaces and fold A..Z. */
    public static boolean filteredAscii(String text) {
        Objects.requireNonNull(text, "text");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < 32 || c > 126) throw new IllegalArgumentException("expected printable ASCII");
        }
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            while (left < right && !asciiAlphanumeric(text.charAt(left))) left++;
            while (left < right && !asciiAlphanumeric(text.charAt(right))) right--;
            if (lowerAscii(text.charAt(left)) != lowerAscii(text.charAt(right))) return false;
            left++;
            right--;
        }
        return true;
    }

    /** Delete at most one UTF-16 unit. No text is copied or changed. */
    public static boolean atMostOneUnitDeletion(String text) {
        Objects.requireNonNull(text, "text");
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) {
                return rangeUnits(text, left + 1, right) || rangeUnits(text, left, right - 1);
            }
            left++;
            right--;
        }
        return true;
    }

    private static boolean rangeUnits(String text, int left, int right) {
        while (left < right) {
            if (text.charAt(left++) != text.charAt(right--)) return false;
        }
        return true;
    }

    private static boolean asciiAlphanumeric(char c) {
        return (c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
    }

    private static char lowerAscii(char c) {
        return c >= 'A' && c <= 'Z' ? (char) (c + ('a' - 'A')) : c;
    }
}
```

From the repository root run `mvn -pl 05-strings -am test`. After compilation run `java -cp 05-strings/target/classes atlas.strings.PalindromeDemo`. It prints true, true, true, false on separate lines for exact level, filtered Panama, one deletion from abca and exact abca.

## Complexity analysis

Let n be the UTF-16 length. Exact-unit and exact-code-point methods take O(n) worst-case time and O(1) auxiliary storage. Each boundary moves inward and never revisits a consumed value. An immediate mismatch can return in O(1), while equal or centrally differing input can need the whole scan. A surrogate pair is bounded-size work, so decoded iteration is still linear in n.

Filtered ASCII takes O(n) time even on an early mismatch because it validates the whole alphabet first. Its following endpoint scan is another linear pass, not a nested full scan, because every skip advances a boundary permanently. Auxiliary space is O(1).

The one-deletion library method takes O(n) worst-case time and O(1) storage. Its initial scan plus at most two residual scans is bounded by a constant number of passes. The lowercase judge adapter adds one full validation pass, so its best case for nonempty input is still linear in n. It uses no recursion stack or substring copies.

## Pattern selection and limits

Two inward pointers fit when a whole sequence must equal its reverse and settled outer pairs make the remaining middle independent. A hash frequency table loses order and cannot prove a palindrome. It can answer the different question of whether some permutation could become a palindrome. A sliding window needs a changing contiguous range and does not follow from this full-input check.

Expand-around-center and Manacher solve longest-substring search, not merely this whole-string check. They belong to 05.04 and are not counted here. The filtering contract is fixed ASCII, not arbitrary Unicode letter/digit classification. Normalization and grapheme-aware palindrome behavior need a separately specified text model.

## Edge cases and common mistakes

Empty and singleton input need no endpoint read in exact methods. All-punctuation filtered input is true. Odd centers compare to themselves at most once in decoded iteration; even centers cross without another read. Always validate alphabet promises over the full input if the method promises rejection, rather than accidentally accepting invalid suffixes after an early return.

Use right = length-1 for closed char ranges, but right = length for exclusive decoded ranges. Mixing those contracts loses or duplicates a value. Advance by charCount of the decoded value, not always one. Do not claim a char is always one displayed character. Case-insensitive ASCII does not mean canonical Unicode equality.

The raw-unit deletion method removes at most one unit, not exactly one. Already-palindromic text returns true. At the first mismatch, try both residual choices as needed. The second check may be skipped once the first succeeds. No integer addition of input values occurs; the relevant arithmetic risk is an incorrect boundary, not a numeric sum overflow.

## Practice problems

[Verified practice 125 and 680](../../problem-sets/palindrome-checking.md) gives official constraints, recognition clues, increasing hints, original adapters and independently compiled ordinary assemblies. Both are currently Easy, not paid-only. No Medium or Hard filler is added under a false label. Later longest-substring work remains planned.

## Revision notes

State the compared sequence before moving any pointer. Keep matched outer pairs and an unresolved middle. Treat filtering as removal from the logical sequence, not mutation. One permitted deletion creates only two checks at the first mismatch. Count alphabet validation in the time bound.

## Interview questions

Why can a supplementary symbol be a palindrome under code points but not code units? Why does matching the first and last values reduce the exact problem? Why is one-deletion checking still linear when two branches are possible? What breaks if another mismatch gets another deletion? Can a frequency map preserve the needed order? What additional contract would be needed for user-perceived characters?

## Related concepts

Use [contract comparison](../../comparisons/palindrome-contracts.md), [boundary traces](../../worked-examples/palindrome-boundaries.md), [String Traversal](01-string-traversal.md), [String Reversal](02-string-reversal.md) and the [Strings source index](../README.md). Later substring and edit-distance entries require their own reviewed teaching.
