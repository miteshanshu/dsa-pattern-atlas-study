# Fixed-window witness search

[Chapter](../README.md) | [Repository](../../README.md)

## Recognition

The useful clues are a contiguous substring, a permutation of one fixed pattern, and a yes/no or first-position answer. Rearrangement preserves every copy and the total length. That gives an exact width before the search starts. Frequency matching describes the answer; the fixed-window schedule describes how to visit candidates without rebuilding them.

Start with one candidate. Pattern `abb`, text `cabba`: `cab` fails, `abb` succeeds at start 1. We do not try width 2 or width 4. We do not sort the entire text. Neither operation follows the candidate definition. For minimum coverage, however, a valid answer may be wider than the pattern, so this fixed-width proof does not apply.

## State and enumeration

The search maintains the frequencies of the suffix ending at r whose length is at most m. Insert r, expire r-m if it exists, then observe. The full-window guard is r >= m-1. The resulting start is r-m+1 and the exclusive end is r+1. This convention matches `String.substring(start,end)`.

Warm-up prefixes do not qualify. Once the first full window appears, each right step replaces exactly one old occurrence. Repeated letters remain separate occurrences even though they share one frequency bin. If both boundary letters are b, the completed histogram is unchanged, but both updates must still preserve the counter invariant.

Every fitting candidate appears exactly once because it has one right endpoint. No pointer moves backwards. This is why a negative decision requires reaching the final fitting window. An existence result needs one witness; an earliest-position result also needs increasing candidate order. Searching starts from the end would still decide existence, but its first witness would not be the earliest start.

## Template and alternatives

Use [FirstPermutation](../native/permutation-window-template/FirstPermutation.java) as a standalone Java 17 template, or [PermutationWindow](../src/main/java/atlas/window/PermutationWindow.java) inside this project. The template includes the validated decision, earliest witness, simple rolling comparison, sorting oracle and bounded trace. The [main lesson](../notes/06-permutation-in-string.md) gives the full runnable class and method contract through those linked sources.

A rebuilt histogram is preferable as a small test oracle because it has fewer moving parts. Rolling array comparison is often the easiest production explanation for 26 letters. Maintaining unequal bins removes the repeated alphabet scan, but adds an invariant to maintain. These options share the same exact predicate and enumeration proof; they do not justify a measured speed claim without a benchmark.

## Template implementation

This exact method belongs to the linked full tested class. It uses that class's validation, histogram and contribution helpers, rather than being a separate paste-ready program. Use the standalone template above for an independent file.

```java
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
```

## Limits, practice and revision

The pattern length must be positive under this API. A longer pattern returns no witness after complete validation. The array representation requires the declared small alphabet. For arbitrary token IDs, use a map and state its expected-time assumption. For code points, define offsets first. For a subsequence, this range schedule is the wrong model.

Use [567](../solutions/permutation-existence-567.md) to stop at one witness and [438](../solutions/permutation-reporting-438.md) to continue through all starts. Both take linear scan time for the fixed alphabet, but reporting requires O(z) output for z witnesses. For revision, explain why each endpoint is queried once and why an early return does not hide unvalidated input under the general API.

## Visual explanation

![Diagram: Fixed-window witness search](../diagrams/permutation-fixed-witness.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["At right r, insert text[r]"] --> N1
 N1["Expire text[r-m] once r reaches m"] --> N2
 N2["The settled suffix has at most m positions"] --> N3
 N3["If shorter than m, advance right"] --> N4
 N4["At full width, compare exact frequencies"] --> N5
 N5["If unequal, advance right"] --> N6
 N6["If equal, return earliest start r-m+1"]
```

</details>

[Editable source](../diagrams/permutation-fixed-witness.mmd) | [SVG](../diagrams/permutation-fixed-witness.svg)
