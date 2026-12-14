# Permutation in String, one exact witness

[Chapter](../README.md) | [Repository](../../README.md)

## A permutation changes order, not stock

Pattern `aab` can become `aba` or `baa`. It cannot become `abb`, because rearranging does not create a second b or remove an a. The search asks whether any contiguous part of the text has exactly that stock of letters. It does not ask whether the pattern appears in its original order, whether the text contains all its letter types somewhere, or whether a subsequence can be picked out.

For pattern `aab` and text `caaabac`, the first witness is `aab` at start 2. Another witness, `aba`, begins at 3. A boolean answer may stop at the first. An earliest-witness API should return 2, while a reporting API must continue. That output choice changes the stopping rule, not the definition of a matching window.

The source maps this row to Frequency Matching + Fixed Window. Permutations preserve length, so every candidate has width m, where m is the pattern length. Read [fixed windows](01-fixed-size-sliding-window.md) and [counting anagrams](05-count-anagram-occurrences.md) for earlier context. This row develops the existence decision, first witness and early-exit contract independently. Earlier practice with the same judge problem did not complete this source occurrence.

## Derive a baseline before a counter

I can sort the pattern once. For each fitting start, copy exactly m characters, sort the copy and compare it with the sorted pattern. Sorting preserves multiplicities while removing position, so equal sorted sequences prove the candidate is a permutation. There is no reason to generate m! arrangements of the pattern. I am testing candidates already present in the text, not searching an abstract permutation tree.

Let q = max(0, n-m+1). After whole-input validation, sorting costs O(m log m + q m log m), with a convention of constant work for the one-character sort. Copies and sorting need O(m) working storage. Checking rebuilt 26-bin histograms instead costs O(m + q(m+26)). It removes sorting but still counts almost the same range again at every move. The tested `sortedFirst` method is the independent baseline. The tests also rebuild character maps, separately from the optimized representation.

## Reuse the overlap

For a width-m range, moving right removes one occurrence and adds one occurrence. Keep `need[letter]` for the pattern and `have[letter]` for the current range. The simplest rolling version compares all 26 bins after both updates. A constant 26-bin comparison per candidate is already linear in input length. It is not necessary to replace this readable version to obtain O(n+m) time under the lowercase contract.

The maintained-counter version records the number of unequal bins. Before changing one bin, subtract its old unequal contribution. Change the frequency. Then add its new unequal contribution. The counter is zero exactly when every bin agrees. This symmetric before/after rule avoids separate fragile formulas for increment and decrement, and works even when the entering and leaving characters are equal. See the [counter proof](../patterns/permutation-equality-counter.md).

Neither sum nor XOR is exact. `ad` and `bc` have equal character-code sums but different stocks. `aa` and `bb` both XOR to zero. A set also loses repeated copies. These are useful failing examples because they show exactly what information the representation discarded.

## The window proof has two parts

After adding text[r] and, when r is at least m, removing text[r-m], the live range is `[max(0,r-m+1), r+1)`. Induction proves that `have` contains exactly its frequencies. Query only once r is at least m-1, so the live range has width m.

For a full range, equality of all frequencies is necessary and sufficient for a permutation. Every occurrence in the pattern can be paired with one same-letter occurrence in the range, with none left over on either side. Conversely, any rearrangement preserves those frequencies. The counter does not prove that pairing by itself; its invariant certifies that the two complete histograms agree.

Every legal start l appears at the unique right endpoint l+m-1. Increasing r visits starts in increasing order. Returning at the first matching full range therefore returns the smallest original start. Returning false after the final endpoint proves that no candidate exists. This is a search-completeness proof, separate from maintaining the histogram correctly.

## Contract before early exit

`PermutationWindow` takes pattern first, text second. It accepts lowercase English a-z and rejects null strings or an empty pattern. Empty text is allowed and has no match for a nonempty pattern. A pattern longer than the text has no match. Both entire strings are validated before any result, including an early witness or impossible length. `contains("ab", "abZ")` throws rather than returning true and hiding an unsupported tail.

`firstStart` returns an int start or -1. `contains` returns a boolean without building a list of witnesses. `comparedFirst` keeps the rolling 26-bin comparison alternative. `sortedFirst` keeps the sorting baseline. Strings are immutable and no caller state changes. The [standalone template](../native/permutation-window-template/FirstPermutation.java) compiles without repository imports. Its entry points have the same explicit contract.

The [contract guide](../patterns/permutation-input-contract.md) explains why this is not a Unicode-normalizing search. A Java char is a UTF-16 code unit. A map keyed by Character does not by itself turn the algorithm into code-point or grapheme matching. Do not widen the claim without defining the unit, normalization, case rules and returned offset convention.

## Dry run and cost

For `aab` in `caaabac`, full windows are `caa`, `aaa`, `aab`, `aba`, `bac`. Their unequal-bin counts are 2, 2, 0, 0, 2. The decision returns at start 2. The bounded diagnostic trace continues to show later checks, so it must not be confused with the early-exiting decision loop. See the [complete ledger](../worked-examples/permutation-first-witness-ledger.md).

Validation costs O(n+m) even when the first candidate matches. The search after validation may stop early, but the public method cannot claim sublinear whole-call time. Total optimized time is O(n+m+26), and working storage is O(26), constant under this alphabet. The diagnostic trace has at most 1,000 immutable rows and takes additional O(limit) output storage. It does not retain every window by default.

Frequencies use int. Their values count positions, not character codes. A transient incoming update can represent m+1 positions only when n is greater than m, so it still fits the String length bound. The unequal-bin counter is between 0 and 26 after each completed bin update. The methods never multiply character values or accumulate potentially overflowing hash products.

## Mistakes worth checking

Check only full windows, and check after both updates. A subsequence such as `ab` inside `acxb` is not a width-two substring match. Do not return true just because a set contains a and b. Do not skip the last candidate, reset after a mismatch, or sort the entire text and lose contiguity. Swapping pattern and text is also a real bug: the official 567 API is pattern first, while the related 438 API is text first.

For revision, derive width from the output definition, state what the histograms mean at query time, explain the counter's old/new contribution rule, and prove why the first reported start is earliest. Then contrast equality with [minimum-cover windows](../comparisons/permutation-decision-reporting-cover.md). The [practice route](../problem-sets/permutation-in-string-practice.md) contains verified Medium and Hard contracts with increasing hints. No unrelated Easy filler is needed. Later variable-window source rows remain unfinished.

## Complete tested Java class

The demo and standalone template are linked above. This class is the exact tested core, not an abbreviated sketch.

```java
package atlas.window;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** Existence and earliest witnesses for lowercase fixed-width permutations. */
public final class PermutationWindow {
    private PermutationWindow() {}

    private static void validate(String pattern, String text) {
        Objects.requireNonNull(pattern, "pattern");
        Objects.requireNonNull(text, "text");
        if (pattern.isEmpty()) throw new IllegalArgumentException("pattern must be nonempty");
        letters(pattern);
        letters(text);
    }

    private static void letters(String value) {
        for (int i = 0; i < value.length(); i++) {
            if (value.charAt(i) < 'a' || value.charAt(i) > 'z') {
                throw new IllegalArgumentException("only lowercase a-z is supported");
            }
        }
    }

    /** Validates both whole inputs before an existence decision. */
    public static boolean contains(String pattern, String text) {
        return firstStart(pattern, text) >= 0;
    }

    /** Returns the earliest original start, or -1 if no full window matches. */
    public static int firstStart(String pattern, String text) {
        validate(pattern, text);
        int width = pattern.length();
        if (width > text.length()) return -1;
        int[] need = histogram(pattern);
        int[] have = new int[26];
        int unequal = 0;
        for (int value : need) if (value != 0) unequal++;
        for (int right = 0; right < text.length(); right++) {
            unequal = update(need, have, text.charAt(right) - 'a', 1, unequal);
            if (right >= width) {
                unequal = update(need, have, text.charAt(right - width) - 'a', -1, unequal);
            }
            if (right >= width - 1 && unequal == 0) return right - width + 1;
        }
        return -1;
    }

    private static int[] histogram(String pattern) {
        int[] need = new int[26];
        for (int i = 0; i < pattern.length(); i++) need[pattern.charAt(i) - 'a']++;
        return need;
    }

    private static int update(int[] need, int[] have, int letter, int delta, int unequal) {
        // Remove this bin's old contribution, then add its new contribution.
        if (need[letter] != have[letter]) unequal--;
        have[letter] += delta;
        if (need[letter] != have[letter]) unequal++;
        return unequal;
    }

    /** Simpler rolling alternative: compares all 26 bins for each full window. */
    public static int comparedFirst(String pattern, String text) {
        validate(pattern, text);
        int width = pattern.length();
        if (width > text.length()) return -1;
        int[] need = histogram(pattern);
        int[] have = new int[26];
        for (int right = 0; right < text.length(); right++) {
            have[text.charAt(right) - 'a']++;
            if (right >= width) have[text.charAt(right - width) - 'a']--;
            if (right >= width - 1 && Arrays.equals(need, have)) return right - width + 1;
        }
        return -1;
    }

    /** Independent baseline: sorts a detached copy of each width-sized candidate. */
    public static int sortedFirst(String pattern, String text) {
        validate(pattern, text);
        int width = pattern.length();
        if (width > text.length()) return -1;
        char[] target = pattern.toCharArray();
        Arrays.sort(target);
        for (int left = 0; left <= text.length() - width; left++) {
            char[] candidate = text.substring(left, left + width).toCharArray();
            Arrays.sort(candidate);
            if (Arrays.equals(target, candidate)) return left;
        }
        return -1;
    }

    /** One settled full window, after both updates. endExclusive follows String. */
    public record WindowCheck(int start, int endExclusive, int unequalBins, boolean matches) {}

    /** Immutable bounded prefix of full checks. Continues past a successful witness. */
    public static List<WindowCheck> trace(String pattern, String text, int limit) {
        validate(pattern, text);
        if (limit < 0 || limit > 1000) throw new IllegalArgumentException("limit must be 0..1000");
        int width = pattern.length();
        if (limit == 0 || width > text.length()) return List.of();
        int[] need = histogram(pattern);
        int[] have = new int[26];
        int unequal = 0;
        for (int value : need) if (value != 0) unequal++;
        List<WindowCheck> checks = new ArrayList<>();
        for (int right = 0; right < text.length() && checks.size() < limit; right++) {
            unequal = update(need, have, text.charAt(right) - 'a', 1, unequal);
            if (right >= width) {
                unequal = update(need, have, text.charAt(right - width) - 'a', -1, unequal);
            }
            if (right >= width - 1) {
                checks.add(new WindowCheck(right - width + 1, right + 1, unequal, unequal == 0));
            }
        }
        return List.copyOf(checks);
    }
}
```

## Visual explanation

![Diagram: Permutation in String, one exact witness](../diagrams/06-permutation-in-string.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pattern aab: two a, one b"] --> B["Candidate width must be three"]
 B --> C["caa: wrong stock"]
 C --> D["aaa: still wrong stock"]
 D --> E["aab at start two: exact stock"]
 E --> F["Existence may stop here"]
 F --> G["Reporting would continue to aba"]
```

</details>

[Editable source](../diagrams/06-permutation-in-string.mmd) | [SVG](../diagrams/06-permutation-in-string.svg)
