# Fixed width, exact histogram

[Chapter](../README.md) | [Repository](../../README.md)

## Separate position from content

The window mechanism answers which text positions are active. The histogram answers what those positions contain. Mixing these responsibilities causes wrong queries during warm-up or after only half a slide.

Let m be the nonempty pattern length. After processing right index r, the retained window must be `text[max(0,r-m+1)..r]`. Its length is min(r+1, m). For every letter c, `have[c]` must equal its number of occurrences in exactly that interval. `need[c]` is the pattern count and never changes.

Initially the window is empty and all have bins are zero. Adding `text[r]` extends the previous represented interval by one. If r >= m, the old interval would now contain m+1 positions. Removing `text[r-m]` discards precisely the first one. No other position changes. This induction establishes the histogram, including when the incoming and outgoing characters have the same value.

## A complete candidate needs two checks

Only r >= m-1 gives m active characters. Once the window has that width, equality of every have bin with its need bin is exactly equality of the two multisets. Necessity is immediate: an anagram uses the same occurrences. Sufficiency follows because a finite sequence can be rearranged to another exactly when every symbol count agrees.

For `ab` in `abab`, the complete candidates are ab, ba, ab, at starts 0, 1, 2. Each qualifies separately. A set of matched substring strings would give only two values, not three occurrences. Resetting after the first answer would lose start 1.

The all-bin comparison costs O(26) per candidate. Describe the alphabet explicitly before calling this constant. With a variable alphabet of size sigma the comparison term is O((n-m+1)sigma), and storage is O(sigma). An array indexed by `char-'a'` requires prior lowercase validation, not wishful indexing.

## Bad shortcuts

For pattern aab, abb has the same distinct letters but unequal bins. For pattern ab, window aa has total length 2 but wrong bins. Equal length plus equal character-code sum still fails for ad and bc. These failures are different: one drops multiplicity, one drops symbol identity, one uses a colliding aggregate.

A target-only count can be enough, but only with the right proof. If a complete width-m window contains at least each required multiplicity, the m required occurrences exhaust its m positions. There is no room for an extra or unknown symbol. Before full width, or at a larger width, that reasoning does not apply. Keep it distinct from exact per-bin equality.

Return to the [main lesson](../notes/05-count-anagram-occurrences.md) for implementation routes. The [nonzero counter](anagram-nonzero-counter.md) removes full-array comparisons without changing this exact histogram invariant.

## Template implementation

This complete standalone version compares all bins after the full update. Its validation and overlap contract match the main lesson. The nonzero helper is a separate state compression, not a different candidate schedule.

```java
import java.util.Objects;

public final class CountAnagrams {
    private CountAnagrams() {}

    public static int count(String text, String pattern) {
        Objects.requireNonNull(text, "text");
        Objects.requireNonNull(pattern, "pattern");
        if (pattern.isEmpty()) throw new IllegalArgumentException("pattern must be nonempty");
        validate(text);
        validate(pattern);
        if (pattern.length() > text.length()) return 0;
        int[] delta = new int[26];
        for (int i = 0; i < pattern.length(); i++) delta[pattern.charAt(i) - 'a']++;
        int count = 0;
        for (int right = 0; right < text.length(); right++) {
            delta[text.charAt(right) - 'a']--;
            if (right >= pattern.length()) delta[text.charAt(right - pattern.length()) - 'a']++;
            if (right >= pattern.length() - 1) {
                boolean same = true;
                for (int value : delta) if (value != 0) { same = false; break; }
                if (same) count++;
            }
        }
        return count;
    }

    private static void validate(String value) {
        for (int i = 0; i < value.length(); i++) {
            if (value.charAt(i) < 'a' || value.charAt(i) > 'z') {
                throw new IllegalArgumentException("only lowercase a-z is supported");
            }
        }
    }
}
```

## Visual explanation

![Diagram: Fixed width, exact histogram](../diagrams/anagram-fixed-histogram.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pattern ab: need a1 b1"] --> B["Read a: warm-up width one"]
 B --> C["Read b: window ab, query start zero"]
 C --> D["Read a: temporary aba, do not query"]
 D --> E["Remove old a: window ba"]
 E --> F["Query start one: counts agree"]
```

</details>

[Editable source](../diagrams/anagram-fixed-histogram.mmd) | [SVG](../diagrams/anagram-fixed-histogram.svg)
