# String Traversal

[Strings](../README.md) | [Root](../../README.md)

## Topic introduction

A string scan visits the input in order and updates a small result. Counting a letter, changing ASCII uppercase letters and tracking the current word all use this shape. The loop is simple only after the meaning of one item is clear. Java String positions hold UTF-16 code units. A displayed symbol can use more than one unit, and even more than one code point.

Source row 05.01 names **Linear Scan** and **Character Processing**. The [linear scan guide](../../patterns/string-linear-scan.md) explains the processed-prefix proof. The [character processing guide](../../patterns/string-character-processing.md) separates units, code points and restricted alphabets. This row does not complete later frequency, palindrome, reversal or pattern-matching rows.

## Why this concept exists

Suppose I need the number of occurrences of A. Looking at every position once gives a direct answer. Sorting first would lose the original order and do work I do not need. Repeatedly searching from the beginning would inspect earlier positions again. The useful habit is to carry exactly the state needed after the part already processed.

For a transformation, the state is an output prefix. For a count, it is a number. For the last word, it is the length of the current word and the latest nonempty word length. One loop shape can support different states, but each needs its own meaning and update rule.

## Prerequisites

Read [array traversal](../../04-arrays/notes/01-array-traversal.md), [linear complexity](../../02-time-and-space-complexity/notes/07-linear-complexity-o-n.md) and [loops](../../01-programming-fundamentals/README.md). String is immutable. Reading it does not give a writable view. A new lowercase result must live somewhere else.

## Core explanation

For a code-unit scan, start i at 0, continue while i < text.length(), and read text.charAt(i). The legal indices are 0 through length-1. The state at the loop head describes [0, i), which is empty initially. Process position i once, update the state, then increment i. At i=length the processed prefix is the entire input. The loop condition prevents reading at length.

For a code-point scan, offset still measures code units. Read text.codePointAt(offset), then advance by Character.charCount(value). A valid high/low surrogate pair returns one supplementary value and advances two units. Every other unit advances one. Never advance by one unconditionally in this loop. That would visit the low half of a pair again. Never use a code-point ordinal directly as a charAt index.

The implementation accepts unpaired surrogates as Java String does. They are visited once with their numeric surrogate values. This is a defined processing contract, not Unicode validation. A target from 0 through 0x10FFFF is accepted, including a surrogate value. Negative or larger targets are rejected before scanning, even on an empty input. Counting grapheme clusters or normalizing equivalent spellings requires a different contract.

## Visual explanation

![Diagram: 01-string-traversal](../diagrams/01-string-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Text A, smiling face, A<br/>UTF-16 length is 4"] --> B["Unit scan visits offsets<br/>0, 1, 2, 3"]
 A --> C["Code-point scan visits offsets<br/>0, 1, 3"]
 B --> D["Surrogate halves are separate units<br/>Count A twice"]
 C --> E["Paired halves form one value<br/>Count smiling face once"]
 D --> F["Choose the unit first<br/>Neither loop counts visible graphemes"]
 E --> F
```

</details>

[Editable source](../diagrams/01-string-traversal.mmd).

## Direct approach and unnecessary copying

A correct baseline for counting one code unit is to call toCharArray() and scan the copy. It uses O(n) time and an O(n) extra array. Direct charAt access gives the same code-unit visits without that copy, so it needs O(1) auxiliary space. The direct scan is already optimal in the worst case for an exact count. If an algorithm skips an uninspected position, changing only that position to the target can change the answer without changing anything it read.

This lower-bound argument concerns counting arbitrary inputs. It does not say every string question needs a complete pass. A search can stop when it finds a match, and a reverse last-word scan can stop after the last word. A library call may be clearer in production when the lesson is not about implementing the scan.

## Java implementation

This is the complete [compiled class](../src/main/java/atlas/strings/StringTraversal.java). All entry points reject null with NullPointerException. Count methods return zero on empty input. lowerAscii changes only A through Z and preserves every other code unit. lastWordLengthAscii validates English letters and literal space, rejects all other units, and returns zero for empty or all-space input. Those two zero-result extensions are broader than the judge's guaranteed input.

```java
package atlas.strings;

import java.util.Objects;

/** Sequential scans with an explicit unit and alphabet contract. */
public final class StringTraversal {
    private StringTraversal() { }

    public static int countCodeUnit(String text, char target) {
        Objects.requireNonNull(text, "text");
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) count++;
        }
        return count;
    }

    /** Unpaired surrogates are visited once, as their own numeric values. */
    public static int countCodePoint(String text, int target) {
        Objects.requireNonNull(text, "text");
        if (!Character.isValidCodePoint(target)) {
            throw new IllegalArgumentException("target outside Java code point range");
        }
        int count = 0;
        for (int offset = 0; offset < text.length(); ) {
            int value = text.codePointAt(offset);
            if (value == target) count++;
            offset += Character.charCount(value);
        }
        return count;
    }

    /** Changes only ASCII A..Z. Every other code unit is retained unchanged. */
    public static String lowerAscii(String text) {
        Objects.requireNonNull(text, "text");
        char[] output = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            char value = text.charAt(i);
            output[i] = value >= 'A' && value <= 'Z'
                    ? (char) (value + ('a' - 'A')) : value;
        }
        return new String(output);
    }

    /** English letters and literal spaces only. Empty/all-space input gives zero. */
    public static int lastWordLengthAscii(String text) {
        Objects.requireNonNull(text, "text");
        int current = 0;
        int last = 0;
        for (int i = 0; i < text.length(); i++) {
            char value = text.charAt(i);
            if (value == ' ') {
                current = 0;
            } else if ((value >= 'a' && value <= 'z')
                    || (value >= 'A' && value <= 'Z')) {
                current++;
                last = current;
            } else {
                throw new IllegalArgumentException("expected English letters and spaces");
            }
        }
        return last;
    }
}
```

The ASCII difference a-A is used only after the uppercase range check. Adding 32 to every character would corrupt punctuation, lowercase text and non-ASCII values. This is not a replacement for locale-aware casing. The input String remains unchanged; the lowercase method creates a char array and then a result String.

## Detailed dry run

Take A followed by U+1F600 followed by A. Its UTF-16 units are 0041, D83D, DE00, 0041. A code-unit count of D83D visits offsets 0,1,2,3 and returns 1. A code-point count of U+1F600 starts with offset 0 and count 0. It reads 0041, leaves count 0 and advances to 1. It reads the pair at 1 as 1F600, sets count 1 and advances to 3. It reads 0041 and ends at 4 with count 1. There are four units but three visits in the code-point loop.

For `A  bb `, the last-word scan has current=1, last=1 after A. Each following space resets current to 0 but leaves last at 1. The first b makes both 1. The second b makes both 2. The trailing space resets current only, so the answer stays 2. If I reset last on a space, this valid input would incorrectly return 0. The [worked examples](../../worked-examples/string-units-and-prefix-state.md) retain each state separately.

## Correctness and termination

For countCodeUnit, count equals the number of target units in [0, i). Initialization is true for the empty prefix. The equality test adds exactly the contribution of position i. Incrementing i extends the described prefix by one. At termination that prefix is the whole string.

For countCodePoint, offset is a boundary produced by decoding from the start. count is the number of matching decoded values before it. codePointAt consumes exactly one paired or unpaired value under the stated contract. charCount returns its width, preserving that boundary. The remaining unit count n-offset decreases by one or two and never becomes negative, so the loop ends at n.

For lowerAscii, output[0, i) equals the specified ASCII conversion of input[0, i). The next assignment writes exactly one output position. For lastWordLengthAscii, current is the length of the letter suffix ending at the processed prefix, or zero if it ends with a space. last is the length of the latest nonempty word so far, including the current partial word. Space resets only current. A letter extends current and replaces last. At the end last is the required final word length. Invalid input throws instead of returning a partial answer.

## Complexity

Let n be the number of UTF-16 units. Direct unit counting uses O(n) time and O(1) auxiliary space. The code-point scan has at most n visits and each consumes one or two units. It also uses O(n) time and O(1) auxiliary space. Code-point count is not the same variable as string length, even though the asymptotic bounds agree.

lowerAscii takes O(n) time and O(n) auxiliary space for its output array. The returned String adds O(n) output storage. Do not call it in-place because String is immutable. The forward last-word scan uses O(n) time and O(1) auxiliary space and validates the whole input. Its current and last counters never exceed n, so int is sufficient. A count also never exceeds n. These are ordinary Java 17 String indexing costs, not claims about every possible CharSequence implementation.

## Edge cases and common mistakes

An empty input must not read offset 0. A target can be absent or repeated at every unit. A pair can be followed by another pair or a lone surrogate. A low surrogate at the current boundary without a preceding paired high surrogate is one standalone value here. The tests cover these cases explicitly.

The visually similar strings e plus combining acute and precomposed e-acute are different code-point sequences. Neither count method merges them. A tab is not a literal space, and lastWordLengthAscii rejects it. A non-ASCII uppercase letter is retained by lowerAscii. A code-point API does not automatically make casing, word splitting or visible-character counting correct for every language.

Common errors are using <= length, confusing length() with a field, treating char as a full Unicode character, counting both the decoded pair and its low half, forgetting the alphabet check, resetting the last result on trailing spaces and hiding the output allocation in the space claim.

## Pattern recognition and variants

Use a linear scan when the answer is a fold over ordered input and the processed prefix can be summarized. A count needs one accumulator. A conversion needs an output prefix. Word tracking needs a small state machine. These examples do not need a frequency map, sliding window or pair of moving endpoints.

If the question needs all distinct frequencies, use an appropriate table or map with a stated alphabet. If it asks for user-perceived character boundaries, use a segmentation contract and test it. If it asks for language-sensitive text, choose explicit locale and normalization rules rather than widening this ASCII method silently. The [comparison](../../comparisons/string-traversal-units.md) shows where each promise stops.

## Practice problems

[Verified practice and original solutions](../../problem-sets/string-traversal-and-processing.md) contains Easy 709 To Lower Case and Easy 58 Length of Last Word. Both official contracts fit a direct scan. It includes increasing hints, complexity, all six official examples and ordinary standalone Solution assemblies. No online acceptance or personal solving history is claimed.

## Revision notes

Choose the unit and alphabet before writing the loop. State what [0, i) means. Update only the state affected by the new item. Advance by the consumed width. Keep trailing-space behavior separate from current-run behavior. Count output storage honestly.

## Interview questions

Why is length() not always a visible-character count? Because it counts UTF-16 units; a supplementary value needs two and a grapheme can contain multiple values. Why does codePointAt still take a unit offset? Because String indexing is in char positions even when the returned value is a full code point. Why use charCount rather than increment once? It skips the second half already consumed. Why keep two lengths for the last word? current resets at a separator, while last must survive trailing separators. Why is a full scan necessary for an exact occurrence count? An uninspected position could change the result. Is lowerAscii Unicode lowercase? No, its promise is only A through Z.

## Related concepts and sources

[Linear scan](../../patterns/string-linear-scan.md), [character processing](../../patterns/string-character-processing.md), [worked states](../../worked-examples/string-units-and-prefix-state.md), [contracts comparison](../../comparisons/string-traversal-units.md).

The Java 17 String API defines UTF-16 indexing and paired/unpaired decoding. The Character API defines charCount and numeric code-point range checks. The [UW traversal lesson](https://uwhs-cse.github.io/UW-CSE12X/book/unit-3/lesson-1/for-loops-for-string-traversals.html) motivates the direct loop; the [OpenJML exercises](https://www.openjml.org/tutorial/exercises/SpecifyingLoopsExKey.html) motivate explicit bounds and prefix assertions. Known source wording caveats are retained in the source ledger rather than copied into the explanation.
