# Longest Palindromic Substring

[Strings](../README.md) | [Repository root](../../README.md)

## Topic introduction

Checking whether all of a string is a palindrome needs one pair of endpoints. Finding the longest palindromic substring has another choice first. Where should those endpoints be? A substring cannot skip a character. I look for the best uninterrupted range, not a subsequence assembled from scattered positions.

The useful observation is symmetry around a centre. Every nonempty palindrome has either one middle position or a gap between two middle positions. Expanding both kinds of centre covers every possible answer. Manacher's algorithm keeps the same search space, but reuses radius information instead of repeating comparisons inside an already known palindrome.

Only source 05.04 adds coverage here. Earlier whole-string checking does not complete this longest-range task. Later anagram and subsequence rows remain separate.

## Why this concept exists

Trying every start and end repeats nearly the same symmetry checks. In a long run of equal characters, nearby centres compare most of the same positions again. Centre expansion removes the need to enumerate every end explicitly. Mirrored radii remove most repeated comparisons between overlapping centres.

This is useful for exact symmetry queries on fixed text and for learning when a known matching region can safely answer part of a later query. It does not repair text, ignore punctuation, or make a longest-subsequence decision.

## Prerequisites and contracts

Read [Palindrome Checking](03-palindrome-checking.md), [String Traversal](01-string-traversal.md), [String Reversal](02-string-reversal.md) and [complexity](../../02-time-and-space-complexity/README.md). Know half-open ranges, arrays, two-boundary scans and Java's UTF-16 indexing.

`bruteUnits`, `expandUnits` and `manacherUnits` compare exact UTF-16 units. They return `Range(start,end)` with an inclusive start and exclusive end. Empty text gives [0,0). Null is rejected. Equal-length answers choose the earliest start. Calling `slice` makes the substring only when wanted. A range validates its own ordering, not whether it belongs to some future string.

`manacherCodePoints` compares Java-decoded values. A valid surrogate pair is one value, and an unpaired surrogate remains one value. It maximizes decoded-point count. It returns UTF-16 offsets for slicing the original string, not point-array indices. Neither API normalizes combining marks, changes case, filters punctuation, or identifies grapheme clusters. Unit mode may return half of a surrogate pair. That is allowed only because its contract explicitly counts units.

## Visual explanation and detailed dry run

![Diagram: 04-longest-palindromic-substring](../diagrams/04-longest-palindromic-substring.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need a contiguous symmetric range"] --> B["Choose unit or decoded-point equality"]
 B --> C["Try every odd and even centre"]
 C --> D["Reuse mirrored radii inside the known boundary"]
 D --> E["Clip reuse at the right boundary"]
 E --> F["Compare only the unknown outer pairs"]
 F --> G["Keep longest range; earliest start breaks ties"]
```

</details>

[Editable source](../diagrams/04-longest-palindromic-substring.mmd).

For `abacaba`, odd radius at centre 3 is 4. Radius includes the centre, so positions 0 through 6 form a palindrome of length 7. At centre 5, the already processed palindrome has left 0 and right 6. Its mirror is 1. Radius at 1 is 2. The known boundary permits only `right-i+1`, also2, so2 is a valid starting radius at 5. The next comparison would leave the input, so radius stays2. We did not compare the interior again.

For `cbbd`, the gap before position 2 has even radius 1. It covers positions 1 and 2, so its half-open range is[1,3). Odd centres alone would never discover `bb`. See the [radius trace](../../worked-examples/longest-palindrome-radii.md) for exact array conventions and boundary updates.

## Brute-force approach

Enumerate every nonempty range. Compare its first and last units, then move inward until a mismatch or crossing. Every candidate is visited, so retaining the longest palindrome is correct. Enumerating starts in ascending order and keeping the first equal-length range gives the earliest-start tie rule.

There are O(n squared) ranges and a range check may inspect O(n) units. The implementation deliberately checks even ranges that cannot beat the current best, keeping a clear O(n cubed) baseline. Equal-character input reaches that bound. On text whose outer pairs usually fail immediately, checks are shorter, but the range enumeration still costs quadratic time. Only counters and one best range are retained, so live auxiliary storage is constant. No substring is allocated inside the range loop.

## Expand around centre

For each position, expand once from `(i,i)` and once from `(i,i+1)`. A matching pair extends a known palindrome by one unit on each side. A mismatch cannot be crossed while preserving that same centre. Every palindrome has one of these centres, so one expansion reaches its full radius, including every possible optimum.

There are n odd centres and n possible starting gaps, one of which immediately reaches the end. Each can expand across O(n) units. Worst-case time is O(n squared), reached by repeated characters. If every centre stops after only a bounded number of comparisons, time is O(n). Only the current endpoints and best range are live, so auxiliary storage is O(1). Temporary `Range` objects can still create allocation traffic; constant live storage does not mean zero allocations.

## Manacher's odd and even radii

`odd[i]` is at least1. It covers `[i-odd[i]+1,i+odd[i])`. `even[i]` may be0. It is centred in the gap immediately before i and covers `[i-even[i],i+even[i])`. Using two arrays avoids choosing a separator that might also occur in the input.

Each pass keeps an inclusive palindrome boundary `[left,right]` whose right end is farthest among processed centres. Initially right is -1, so the region is empty. At a centre beyond right, no information can be reused. Start odd radius at 1 or even radius at 0.

Inside the known region, reflect the centre. Odd mirror is `left+(right-i)`. Even mirror is `left+(right-i)+1`, because even centres refer to gaps before positions. Start with the smaller of the mirrored radius and `right-i+1`. The order of the arithmetic avoids constructing `left+right`, which could overflow on a sufficiently large input.

Clipping matters. A mirror radius tells us about equality reflected inside the known palindrome. Its part beyond the known boundary says nothing about the new exterior. Starting with an unclipped mirror can claim pairs that were never checked. Once the valid lower bound is installed, compare outward normally. Save the final radius and update the inclusive boundary if this palindrome reaches farther right.

### Why the reuse is correct

When both compared positions lie inside the known palindrome, reflecting them across its centre preserves their values. Therefore the mirrored palindrome supplies equal pairs around the new centre. If the mirror ends before the known boundary, its stopping mismatch also reflects inside the known region. If it reaches or crosses the boundary, only the clipped interior is known. Explicit comparisons decide the rest. This maintains the exact radius invariant centre by centre.

Each pass has O(n) centres. A centre can cause at most one failed outer comparison. Successful comparisons outside the known boundary advance its right end, which never moves left and cannot advance beyond n-1. Successful comparisons already certified inside the boundary are skipped by the mirrored starting radius. Thus total comparisons are linear, not n independent linear expansions. Odd and even passes each obey the same argument.

## Java 17 implementation

The complete class below is compiled and matched byte-for-byte to its source. Its `Radii` object returns detached arrays, so a caller cannot corrupt a later read. The demo and ordinary judge assembly are separate files.

```java
package atlas.strings;

import java.util.Objects;

/** Longest contiguous palindrome. Ties use the earliest start. */
public final class LongestPalindromes {
    private LongestPalindromes() { }

    /** Half-open UTF-16 offsets, including for decoded-code-point searches. */
    public record Range(int start, int end) {
        public Range {
            if (start < 0 || end < start) throw new IllegalArgumentException("invalid range");
        }
        public int length() { return end - start; }
        public String slice(String text) { return Objects.requireNonNull(text, "text").substring(start, end); }
    }

    /** Detached radius arrays. Odd includes its centre; even centres before i. */
    public static final class Radii {
        private final int[] odd;
        private final int[] even;
        private Radii(int[] odd, int[] even) { this.odd = odd.clone(); this.even = even.clone(); }
        public int[] odd() { return odd.clone(); }
        public int[] even() { return even.clone(); }
    }

    /** Cubic baseline over exact UTF-16 units. Empty input returns [0,0). */
    public static Range bruteUnits(String text) {
        Objects.requireNonNull(text, "text");
        Range best = new Range(0, 0);
        for (int start = 0; start < text.length(); start++) {
            for (int end = start + 1; end <= text.length(); end++) {
                int left = start, right = end - 1;
                while (left < right && text.charAt(left) == text.charAt(right)) { left++; right--; }
                if (left >= right) best = better(best, start, end);
            }
        }
        return best;
    }

    /** Quadratic worst case, constant auxiliary storage. No separator symbols. */
    public static Range expandUnits(String text) {
        Objects.requireNonNull(text, "text");
        Range best = new Range(0, 0);
        for (int centre = 0; centre < text.length(); centre++) {
            for (int parity = 0; parity < 2; parity++) {
                int left = centre, right = centre + parity;
                while (left >= 0 && right < text.length() && text.charAt(left) == text.charAt(right)) {
                    best = better(best, left, right + 1);
                    left--; right++;
                }
            }
        }
        return best;
    }

    /** Linear time and linear auxiliary storage, exact UTF-16 equality. */
    public static Range manacherUnits(String text) {
        Objects.requireNonNull(text, "text");
        int[] values = new int[text.length()];
        for (int i = 0; i < values.length; i++) values[i] = text.charAt(i);
        return bestRange(calculate(values));
    }

    public static Radii radiiUnits(String text) {
        Objects.requireNonNull(text, "text");
        int[] values = new int[text.length()];
        for (int i = 0; i < values.length; i++) values[i] = text.charAt(i);
        return calculate(values);
    }

    /** Maximize decoded-code-point count, not UTF-16 length. No normalization. */
    public static Range manacherCodePoints(String text) {
        Objects.requireNonNull(text, "text");
        int[] values = text.codePoints().toArray();
        Range points = bestRange(calculate(values));
        int start = text.offsetByCodePoints(0, points.start());
        int end = text.offsetByCodePoints(start, points.length());
        return new Range(start, end);
    }

    private static Radii calculate(int[] values) {
        int n = values.length;
        int[] odd = new int[n], even = new int[n];
        // [left,right] is the processed palindrome extending farthest right.
        int left = 0, right = -1;
        for (int i = 0; i < n; i++) {
            // left + (right-i) avoids overflowing left+right.
            int radius = i > right ? 1 : Math.min(odd[left + (right - i)], right - i + 1);
            while (radius <= i && radius < n - i && values[i - radius] == values[i + radius]) radius++;
            odd[i] = radius;
            if (radius - 1 > right - i) { left = i - radius + 1; right = i + radius - 1; }
        }
        left = 0; right = -1;
        for (int i = 0; i < n; i++) {
            int radius = i > right ? 0 : Math.min(even[left + (right - i) + 1], right - i + 1);
            while (radius < i && radius < n - i && values[i - radius - 1] == values[i + radius]) radius++;
            even[i] = radius;
            if (radius - 1 > right - i) { left = i - radius; right = i + radius - 1; }
        }
        return new Radii(odd, even);
    }

    private static Range bestRange(Radii radii) {
        Range best = new Range(0, 0);
        for (int i = 0; i < radii.odd.length; i++) {
            int odd = radii.odd[i], even = radii.even[i];
            best = better(best, i - odd + 1, i + odd);
            best = better(best, i - even, i + even);
        }
        return best;
    }

    private static Range better(Range best, int start, int end) {
        int length = end - start;
        return length > best.length() || (length == best.length() && start < best.start())
                ? new Range(start, end) : best;
    }
}
```

## Complexity analysis

Let n be UTF-16 length and p be the number of decoded values. Unit Manacher copies n values, computes two radius arrays, returns detached arrays in a `Radii` object, and scans the radii for the answer. These are each linear passes. Time is O(n), and peak auxiliary storage is O(n), including the detached radius copies. Returning a range does not copy the selected text. Extracting a result string adds output storage proportional to its unit length.

Point mode decodes p values, computes radii in O(p), then maps two point boundaries back to UTF-16 offsets. Those mapping scans take O(n) together. Total time is O(n+p), hence O(n), and peak auxiliary storage is O(p). A supplementary character counts once for the objective but occupies two units in the returned range. The constant number of full-size arrays is real memory overhead, even though the asymptotic class stays linear.

The linear bounds hold for repeated characters as well as early mismatches. Centre expansion has lower auxiliary storage and a simpler proof; it is often enough when n is modest. No benchmark claim is made here.

## Pattern selection and limits

Use [centre expansion or clipped mirrors](../../patterns/manacher-selection.md) when the input is fixed and the question asks for contiguous symmetry. For one whole-string yes/no check, use two endpoints instead of building radius arrays. Longest subsequence allows omissions and needs a different state space. A normal sliding window has no safe generic discard rule here: adding a character can break symmetry and adding another can restore it.

The radius arrays compactly describe all palindrome lengths at each centre. Explicitly listing every palindromic substring may still produce quadratic output on repeated text. Linear preprocessing does not make that enumeration linear. Replacing a character can invalidate many radii, so this implementation does not promise efficient dynamic updates.

## Edge cases and common mistakes

Check empty text, a singleton, an even answer, ties, all equal values and alternating values. Do not confuse radius with full length. Odd length is `2*radius-1`; even length is `2*radius`, but the implementation obtains endpoints directly instead of multiplying first.

Do not reuse the odd mirror formula in the even pass. Do not initialize even radius at 1. Do not mix inclusive right boundaries with half-open result ends. Never return point indices directly to `String.substring`. Keep malformed-surrogate and supplementary tests separate from ASCII tests. A valid longest unit answer need not be a valid longest point answer.

## Practice problems

[Verified practice](../../problem-sets/longest-palindrome-practice.md) uses official Medium 5. Its input promise is English letters and digits, length 1 through 1000. Both official examples pass in the independent ordinary Java assembly. No online acceptance or personal solved claim is made. No unrelated Easy or Hard problem is added just to fill a heading.

## Revision notes

Every answer has an odd position-centre or even gap-centre. Expansion tests unknown pairs directly. Manacher reuses only the mirrored interior known to lie inside the current right boundary. The boundary's one-way movement pays for the remaining successful comparisons. Choose equality and return-offset contracts before choosing the algorithm.

## Interview questions

Why are even centres indexed before i? What goes wrong without clipping? Why is the sum of successful exterior comparisons linear? Can two longest palindromes have different starts? What does earliest start mean in point mode? Why can radius preprocessing be linear while listing all palindromes is quadratic? Why does a longest-subsequence algorithm not solve this task?

## Related concepts

The [contract comparison](../../comparisons/longest-palindrome-contracts.md), [radius trace](../../worked-examples/longest-palindrome-radii.md) and [selection guide](../../patterns/manacher-selection.md) develop this source row. Whole-string checking and later substring-search rows keep their own scope. Primary Java and official practice sources are recorded in this batch's source ledger.
