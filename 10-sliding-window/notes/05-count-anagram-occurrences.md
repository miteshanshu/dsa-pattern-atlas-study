# Count Anagram Occurrences, keep the counts

[Chapter](../README.md) | [Repository](../../README.md)

## The question fixes the window

An anagram keeps every letter occurrence and forgets its position. Pattern `aab` needs two `a` letters and one `b`. Window `aba` qualifies. Window `abb` does not, even though its set of letters is the same. This is a multiset question, not set membership, sorting order or subsequence matching.

For text `aabaabaa` and pattern `aaba`, the answer is four windows starting at 0, 1, 3 and 4. Some windows overlap. Count each start separately. Do not deduplicate equal substring values. The pattern length is four, so no shorter or longer candidate can be an anagram. That is what chooses a fixed window here. It is not a hint to try every possible width.

Read the earlier [fixed-window lesson](01-fixed-size-sliding-window.md) for the entering/leaving schedule. Read the existing [string frequency notes](../../05-strings/README.md) for frequency arrays. This lesson makes the equality test exact and keeps it separate from the window schedule.

## Start with an answer you can trust

Take each length-m substring, copy its characters, sort them, and compare with one sorted pattern. Sorting removes order while retaining multiplicity, so equality is necessary and sufficient. There are n-m+1 fitting candidates. Sorting each costs O(m log m), giving O(m log m + (n-m+1)m log m), plus validation. Temporary character copies take O(m) working storage. Returned starts need O(z) more storage for z matches.

A second baseline rebuilds a 26-slot histogram for every candidate and compares it with the pattern histogram. That takes O(m + (n-m+1)(m+26)) time. It avoids sorting, but repeats almost the same counting work after a one-character move. Both are useful oracles. Neither needs to generate all pattern permutations, whose number can be enormous before even looking at the text.

The tested core includes the sorting baseline. The [practice tests](../src/test/java/atlas/window/AnagramWindowsTest.java) also use independent character removal, so the optimized implementation is not judged only against its own frequency representation.

## What survives a one-step move

For the old candidate `[left, left+m)`, remove `text[left]` and add `text[left+m]`. Every other character stays. Maintain the exact histogram of the current candidate instead of rebuilding it. Compare all 26 bins after the complete slide. This already gives O(n+m) time over a fixed lowercase alphabet. It is not asymptotically quadratic because 26 is independent of n and m.

The signed version stores `difference[c] = patternCount[c] - windowCount[c]`. A positive number means the window lacks copies. A negative number means surplus copies. Zero means exactly enough. The candidate matches if every bin is zero. The sum of all differences being zero is not enough: every full-width window has that sum, including wrong windows. For `ab` versus `aa`, the bins are -1 for a and +1 for b, cancelling numerically but not matching.

Instead of rescanning the bins, retain the number of nonzero bins. Each change touches one bin. Remove that bin's old zero/nonzero contribution, change the count, then add its new contribution. This works for both incoming and outgoing characters and for every crossing through zero. The [nonzero proof](../patterns/anagram-nonzero-counter.md) derives why the scalar is sufficient.

## The public contract is deliberately small

`AnagramWindows` accepts lowercase English `a` through `z` only. Null text or pattern is rejected. An empty pattern is rejected rather than silently choosing between zero matches and n+1 empty boundaries. Empty text with a nonempty valid pattern has no matches. A pattern longer than the text also has no matches. All symbols are validated before that early return, so an invalid tail is not hidden by a size comparison or an earlier match.

`starts(text, pattern)` returns ascending original start indices in a detached immutable list. `count(text, pattern)` returns only the number and does not allocate a matching-start list. `comparedStarts` keeps the full-bin comparison version, and `sortedStarts` keeps the independent baseline. The strings cannot be changed by these methods. No method normalizes case, strips punctuation or treats a Java UTF-16 code unit as an arbitrary Unicode letter.

The [standalone template](../native/count-anagrams-template/CountAnagrams.java) uses the same declared input domain but a simpler all-bin equality check. It compiles without repository imports. Native judge solutions rely only on their verified judge domains; those domains are stated separately rather than quietly borrowed for the general core.

## Complete standalone template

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

## Why no candidate is lost or invented

Before the query at right index r, add the incoming symbol. If r is at least m, remove the symbol at r-m. The histogram now describes exactly the suffix ending at r of length at most m. Query only once r is at least m-1. That guard makes its length exactly m, and the reported start is r-m+1.

Every legal start l has one unique right endpoint l+m-1. The loop visits that endpoint once. Histogram equality is equivalent to anagram equality, so that endpoint is reported exactly when its candidate qualifies. Increasing right endpoints give increasing starts. Warm-up prefixes are never reported, the final fitting window is queried, and overlapping windows are not skipped.

See the [complete ledger](../worked-examples/anagram-window-ledger.md) before memorizing the loop. Especially trace `aaab` with pattern `ab`: the surplus a must be removed before the final b can make a match.

## Cost and limits

Validation reads n+m characters, including when no window fits. The nonzero method then takes O(n+m+26) time and O(26) working storage. The returned start list uses O(z) output storage, and making it immutable may temporarily retain another O(z) reference array. Counting uses O(1) working storage for the fixed alphabet and no O(z) output. Count fits an int because a nonempty pattern has at most n matching starts, and Java String length is int-bounded.

Difference bins use int, not char. A Java char wraps at 65,536, so it is not a frequency counter. Under these loops a bin's magnitude cannot exceed the represented pattern or window length. On a full-width slide the transient add can represent m+1 characters only when the text is longer than m, so that total still cannot exceed the text's int-bounded length.

## Common mistakes and revision

A character set loses duplicates. A sum of character codes has collisions, such as `ad` and `bc`. A rolling sum is not an exact multiset signature. A target-type containment counter is also not an exact-equality counter: it needs a separate width-and-total-mass argument. See the [comparison](../comparisons/anagram-letter-versus-token.md).

Do not query between the incoming and outgoing changes. If both letters are identical, the full slide leaves the histogram unchanged, but its intermediate state can differ. Do not reset the window after a match, because overlapping starts still count. Do not call a 26-bin representation Unicode-aware.

For revision, derive the fixed width, prove multiplicities rather than sets, state the exact meaning of every counter, and explain why the query follows both updates. Then reproduce one failing duplicate example and one same-outgoing/incoming example. The [practice route](../problem-sets/count-anagrams-practice.md) separates count, all starts, existence and whole-token contrasts. Only Atlas 10.05 is covered by this lesson. Later Permutation in String remains its own unfinished source row.

## Visual explanation

![Diagram: Count Anagram Occurrences, keep the counts](../diagrams/05-count-anagram-occurrences.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pattern aab needs two a and one b"] --> B["Only width three can match"]
 B --> C["aba has equal multiplicities"]
 C --> D["abb has the same set but wrong counts"]
 D --> E["Slide by one: remove left, add right"]
 E --> F["Query all differences zero"]
```

</details>

[Editable source](../diagrams/05-count-anagram-occurrences.mmd) | [SVG](../diagrams/05-count-anagram-occurrences.svg)
