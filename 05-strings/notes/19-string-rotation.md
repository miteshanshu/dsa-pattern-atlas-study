# String Rotation

[Strings chapter](../README.md) | [Repository root](../../README.md)

## Keep the order, move the starting point

A left rotation moves a prefix to the end without changing the order inside either piece. For abcde, shifting twice gives cdeab. The starting position changes, but the cyclic order stays the same. Rearranging the same letters into abced is not a rotation.

The source maps this row to **Concatenation + Substring Search**. The useful reduction is to place two copies of the source next to each other. Every possible rotation then appears as one full-length window. Instead of constructing every rotated string, I can search for the goal inside that doubled text. The [dedicated pattern guide](../../patterns/rotation-concatenation-search.md) proves both directions and explains the search requirements.

This is an exact ordered comparison, not an anagram check or a hash-only guess. Equal character counts are necessary but do not preserve adjacency. Repeated characters can also give more than one successful starting offset, so a rotation need not have a unique shift count.

## Prerequisites and contract

Read the chapter's earlier [substring-search lesson](12-substring-search.md) and [KMP border guide](../../patterns/kmp-border-search.md) before following the linear matcher. The direct offset baseline below needs only String length, charAt, loops and equality. The library and judges are linked from the chapter README.

All library methods reject null. They work on Java UTF-16 code units. Two empty strings are rotations under this educational convention; one empty string and one nonempty string are not. That convention is outside the official Rotate String task, whose inputs are nonempty lowercase English strings of length at most 100. Unequal nonempty lengths are valid official inputs and must return false, not an input-validation exception.

A supplementary character occupies two code units. A code-unit rotation can split its surrogate pair. The library makes that unit choice explicit and does not claim to rotate user-perceived characters or grapheme clusters. For the official lowercase alphabet the distinction does not arise.

![Diagram: rotation windows](../diagrams/19-string-rotation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["source abcde and goal cdeab"] --> B{"Equal lengths?"}
 B -->|No| C["Not a rotation"]
 B -->|Yes| D["Doubled source abcdeabcde"]
 D --> E["Find a length five window"]
 E --> F["Start two gives cdeab"]
 F --> G["Two left shifts produce the goal"]
```

</details>

## First try each possible offset

For a source of length n, an offset from zero through n-1 defines a possible first unit. Compare the goal with the source from that position, wrapping to zero after n-1. A mismatch rejects only that offset. If all n units match, the goal is a rotation.

There is no need to allocate a rotated String for each attempt. Keep an index into the source and reset it after the last unit. That also avoids forming start+j as a potentially overflowing int. Length equality is checked before any comparison, and empty equality returns before the loop.

```java
    public static boolean byOffsets(String source, String goal) {
        validate(source, goal);
        int n = source.length();
        if (n != goal.length()) return false;
        if (n == 0) return true;
        for (int start = 0; start < n; start++) {
            int index = start;
            int j = 0;
            while (j < n && source.charAt(index) == goal.charAt(j)) {
                j++;
                index++;
                if (index == n) index = 0;
            }
            if (j == n) return true;
        }
        return false;
    }
```

The invariant is simple. At the start of comparison j, the first j goal units agree with the cyclic source beginning at start, and index points at the next source unit. Advancing and wrapping preserves that relationship. Completing n comparisons proves equality with that exact rotation. Trying every start makes the method complete.

There are n offsets and at most n comparisons for each. Worst-case work is O(n squared), while auxiliary space is O(1). Many failures return sooner, but repeated prefixes can make each attempt compare a long run. Do not describe this baseline as linear merely because only one index moves inside each comparison.

## Turn cyclic order into a substring

Write the source as A followed by B, where A has length k. Rotating left by k produces B followed by A. The doubled source is A B A B. The n-unit window beginning after the first A is exactly B A.

The converse matters too. Take a length-n window beginning at offset k, with 0<=k<n, in the doubled source. It consists of the source suffix from k onward followed by the original prefix before k. That is precisely a left rotation. No other arrangement is introduced by this window construction.

This proof depends on equal lengths. Without the check, source ab and goal abab would pass an ordinary substring test even though rotation never changes length. Empty input also needs an explicit convention rather than an accidental search result.

```java
    public static boolean byConcatenation(String source, String goal) {
        validate(source, goal);
        int n = source.length();
        if (n != goal.length()) return false;
        if (n == 0) return true;
        Math.multiplyExact(n, 2); // Reject length overflow before allocating.
        int start = SubstringSearch.kmp(source + source, goal);
        return start >= 0 && start < n;
    }
```

The code uses this repository's exact KMP matcher, not an undocumented complexity promise about String.contains. Building a doubled text and the matcher prefix array uses O(n) auxiliary space. KMP scans at most 2n text units and builds a length-n prefix table, so total work is O(n). The length multiplication is checked before concatenation. That prevents arithmetic overflow; it does not guarantee that a large allocation fits the available heap.

The matcher returns the first occurrence. A match beginning at n is the original source again. If the goal equals that source, the same match already exists at zero, so rejecting a first occurrence outside the canonical range cannot lose a distinct rotation. The explicit start<n test keeps the intended offsets visible.

## Search the doubled text without storing it

A virtual doubled text reads source[position modulo n] instead of allocating another source-sized String. To cover starts zero through n-1, the last necessary window ends at position 2n-2. Therefore scan the half-open range [0,2n-1). The final duplicate start n is unnecessary.

```java
    public static boolean byVirtualSearch(String source, String goal) {
        validate(source, goal);
        int n = source.length();
        if (n != goal.length()) return false;
        if (n == 0) return true;
        return virtualMatch(source, goal, 0, 2L * n - 1);
    }

    private static boolean virtualMatch(String source, String pattern, long from, long to) {
        int[] border = SubstringSearch.prefixFunction(pattern);
        int matched = 0;
        int n = source.length();
        for (long position = from; position < to; position++) {
            char unit = source.charAt((int) (position % n));
            while (matched > 0 && unit != pattern.charAt(matched))
                matched = border[matched - 1];
            if (unit == pattern.charAt(matched)) matched++;
            if (matched == pattern.length()) return true;
        }
        return false;
    }
```

The helper uses the same KMP prefix-function definition as the earlier substring lesson. matched is the length of the goal prefix equal to the suffix of text processed so far. On a mismatch, border[matched-1] is the longest smaller candidate that can still match that suffix. Falling back through shorter borders avoids rescanning text positions. A matching unit extends matched by one. Reaching the full pattern length proves that an exact window has been read.

Prefix construction and text scanning are linear because successful extensions increase a counter by one, and fallback decreases it. Across a scan, the total decreases cannot exceed the total earlier increases. Text positions never move backward. The prefix array still needs O(n) space. Virtual text removes the doubled text allocation, not all auxiliary storage.

Positions and the doubled bound use long. Multiplying an int length by two before widening would already lose information. The modulo result is below n and can safely be converted back to an int index. This is fixed-width arithmetic on supported String lengths; it is not an invitation to allocate a near-limit prefix array without enough memory.

## Dry run with a repeated prefix

Take source aab and goal aba. The conceptual doubled text is aabaab. Offset zero reads aab and fails. Offset one reads aba and succeeds. The prefix function for aba is [0,0,1]. During the virtual scan, the second a mismatches the expected b after one matched unit. Fallback returns matched to zero. That same a can then start a new candidate. The next b extends to two, and the following a completes the goal at start one.

This is why a mismatch cannot always throw away the current text unit or advance the candidate by an arbitrary guessed distance. The border information says which already-read suffix is still usable. The [worked trace](../../worked-examples/string-rotation-windows.md) follows positions, matches and boundaries separately.

## Related reduction, repeated blocks

Repeated Substring Pattern asks whether a string is at least two copies of one nonempty block. It is not enough to search s inside s+s, because the copies at offsets zero and n always exist. Only a match at a nontrivial shift from one through n-1 is useful.

The library searches virtual doubled positions [1,2n-1), which permits exactly those complete windows. Empty and singleton inputs return false. The [comparison](../../comparisons/string-rotation-search-choices.md) explains why a nontrivial self-rotation implies periodic repetition, and why an arbitrary rotation between two different strings is a different question.

## Boundaries and common mistakes

Check equal lengths before searching. Keep offset zero valid, since zero shifts are allowed. Do not claim frequency equality proves rotation. Do not append a guessed delimiter that might already appear in the input. This implementation needs no delimiter at all.

For virtual search, separate the text position from matched. The text wraps, but the pattern does not. Returning immediately on a full match avoids indexing pattern at its length on the next iteration. The repeated-block range excludes both trivial starts; the ordinary rotation range includes zero. An off-by-one change can silently turn every nonempty string into a repeated block.

Test empty and singleton conventions, unequal lengths, identical strings, a shift near the end, many repeated units, anagrams with wrong cyclic order and surrogate code units. Null is rejected before equality shortcuts. The actual-concatenation variant can fail due to length arithmetic or memory limits; the virtual variant still allocates a prefix table.

## Practice and revision

The [practice guide](../../problem-sets/string-rotation-practice.md) gives verified Easy Rotate String 796 and Easy Repeated Substring Pattern 459, increasing hints, original solutions and standalone judges. Both are Easy in the current official metadata. A Medium or Hard label is not invented to fill a category.

Before choosing this reduction, identify what is preserved. Rotation keeps length and cyclic order. Doubling makes every split visible as one window. Exact substring search checks the window; it does not establish the reduction by itself. The search algorithm controls the complexity, while the reduction controls correctness.

## Questions to work through

1. Why is the equal-length precondition necessary even if the goal occurs in the doubled source?
2. Which window corresponds to a left shift by n-1?
3. Why can repeated units produce several valid offsets?
4. Why does virtual text still use O(n) auxiliary space here?
5. Why must a nontrivial self-rotation exclude both starts zero and n?
6. What changes when the requested unit is a Unicode grapheme rather than a Java char?
