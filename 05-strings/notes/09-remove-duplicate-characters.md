# Remove Duplicate Characters

[Strings](../README.md) | [Repository root](../../README.md)

## Central idea and why it exists

I keep the first occurrence of each value and drop every later copy. For `banana`, the answer is `ban`. The `a` and `n` still appear once even though they were repeated in the input. This is stable deduplication, not selection of values whose total frequency is one.

A repeated value may be far away from its first occurrence. Looking only at the previous character is not enough. `abacb` must become `abc`, so the state needs to remember the whole consumed prefix. A HashSet stores membership directly. A boolean frequency array stores the same yes/no fact at a known index. Despite the source label, these booleans are presence flags, not integer occurrence counts.

The source does not specify a character encoding contract or output tie rule. This note explicitly chooses case-sensitive first occurrence in input order. The current [String Duplicates Removal practice](../../problem-sets/string-duplicates-removal.md) requires that order and allows both cases. No sorting, case folding or normalization is hidden in the implementation.

## Prerequisites

Read [String Traversal](01-string-traversal.md), [Character Frequency](07-character-frequency.md) and the [HashSet membership guide](../../patterns/hash-set-membership.md). The existing set guide explains the membership invariant with integer arrays. Here the output is a new immutable string, so append storage and encoding need separate treatment. [Boolean Frequency Array](../../patterns/boolean-frequency-array.md) gives the second exact mapped technique its own template and decision rules.

## Choose what a value means

`unitsWithSet`, `unitsWithFlags` and `unitsByPrefixScan` compare Java UTF-16 `char` units. They accept every unit from zero through 65535, including isolated surrogates. Empty input returns the empty string. Null throws `NullPointerException`. The input String is unchanged. A repeated space, zero unit or uppercase letter is handled like any other unit.

`lowercaseWithFlags` accepts only `a` through `z`. Every consumed unit is checked, even after all 26 letters were seen. Invalid input throws `IllegalArgumentException`, with no partial string returned. Its 26 slots are not a general mixed-case implementation.

`codePointsWithSet` instead compares Java-decoded values. It reads a valid surrogate pair as one value and leaves an unpaired surrogate as its own numeric value. This is not grapheme segmentation. Combining marks remain separate, and canonically equivalent spellings remain different. On well-formed input, output stays well-formed. On malformed input, retained units can become newly adjacent and form a different pair. The promise is concatenation of first-seen original decoded values, not preservation of the decoded sequence after arbitrary re-decoding of malformed output.

For example, the units of two different emoji sharing a high surrogate must not be deduplicated as if each unit were a whole displayed character. Unit methods deliberately can leave an isolated low surrogate. Use the decoded method when whole decoded values are the intended equality. Use a different segmentation layer for user-perceived characters.

## Visual working

![Diagram: 09 remove duplicate characters](../diagrams/09-remove-duplicate-characters.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Start empty seen and output] --> B{Unread input remains?}
 B -->|No| C[Return output]
 B -->|Yes| D[Read next value]
 D --> E{Seen before?}
 E -->|Yes| F[Skip this occurrence]
 E -->|No| G[Mark seen and append now]
 F --> B
 G --> B
```

</details>

[Editable source](../diagrams/09-remove-duplicate-characters.mmd).

## Brute force before the membership structure

For each input position `i`, scan original positions `0` through `i - 1`. If no earlier equal unit exists, append the current one. The original prefix is the authority, so the first position of a value is appended exactly once. There is no membership table. The implementation is `unitsByPrefixScan` in [StableDistinct.java](../src/main/java/atlas/strings/StableDistinct.java).

With `abcd`, the inner scans compare zero, one, two and three earlier units. The total is quadratic when the available alphabet grows with input. With `aaaa`, each later position finds its match immediately, so time is linear. Extra working state is constant excluding the output builder. The output itself needs O(d) units, where d is the number of distinct retained units. It is incorrect to call the whole method constant-space while ignoring the returned string.

## HashSet approach

I scan the original input once. `seen.add(unit)` returns true only for a first insertion. I append at that exact moment. The set does not supply the output order. Iterating a HashSet later would have no guaranteed order and would lose the stable contract.

```java
    public static String unitsWithSet(String text) {
        Objects.requireNonNull(text, "text");
        Set<Character> seen = new HashSet<>();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char unit = text.charAt(i);
            if (seen.add(unit)) result.append(unit);
        }
        return result.toString();
    }
```

Before position `i`, `seen` equals the distinct units in `[0, i)`. The builder contains the first occurrence of each of those units, in increasing first-position order. Initially both are empty. A new insertion means there is no earlier occurrence, so appending is required. A failed insertion means the correct representative already exists, so skipping preserves the result. The loop advances on both branches. At end, every unit has exactly one representative and their first-position order is unchanged.

HashSet membership is the mapped technique even though the output needs order. An insertion-order set is unnecessary because output is built during the input scan. A TreeSet or sorting pass would answer a different order requirement.

## Boolean frequency array approach

A bounded domain lets the value identify its own slot. An arbitrary Java `char` needs 65536 slots, not 128 or 256. The lowercase specialization subtracts `a` after checking its bounds and needs only 26 slots. Both methods append at first false-to-true transition.

```java
    public static String unitsWithFlags(String text) {
        Objects.requireNonNull(text, "text");
        boolean[] seen = new boolean[Character.MAX_VALUE + 1];
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char unit = text.charAt(i);
            if (!seen[unit]) {
                seen[unit] = true;
                result.append(unit);
            }
        }
        return result.toString();
    }
```

The flag at a value's index means that value already has a representative in the output. Marking a new value and appending it preserves the same invariant as the set approach. The [dedicated guide](../../patterns/boolean-frequency-array.md) gives the lowercase implementation, complexity and failure conditions. A boolean is enough because this decision does not ask how many copies exist. The [First Non-Repeating Character](08-first-non-repeating-character.md) contract does ask that and therefore cannot replace its counts with these flags.

## Detailed dry run

For `banana`, membership evolves as follows. Braces describe mathematical membership, not HashSet iteration order.

| Read | Decision | Output |
| --- | --- | --- |
| `b` | new, mark b | `b` |
| first `a` | new, mark a | `ba` |
| first `n` | new, mark n | `ban` |
| next `a` | already present | `ban` |
| next `n` | already present | `ban` |
| final `a` | already present | `ban` |

At the fourth read, comparing only with the previous `n` would wrongly append `a`. Sorting would produce `abn`, which is also wrong for stable first occurrence. The [worked trace](../../worked-examples/stable-distinct-trace.md) expands this reasoning and an encoding counterexample.

## Complexity and trade-offs

Let n be the input unit length, d the retained distinct values and A the direct-address domain size. The HashSet methods take expected O(n) time under the documented hash-dispersion assumption and O(d) membership storage. Appending uses amortized constant work per emitted unit. The decoded method has at most n decoded values and at most n output units. Boxing and hash entries have overhead; expected constant membership is not a claim of a universal worst-case constant lookup.

Direct flags take O(n + A) time including fresh zero-initialization and O(A) membership space. The generic unit method uses A = 65536 even for empty input. Lowercase uses A = 26. In a fixed Java domain those are constant with respect to n, but the allocated storage is real. Builder and returned output require O(d) units for the unit variants. The returned String may coexist with builder storage during conversion, so peak storage is not membership alone.

The prefix baseline uses O(n squared) comparisons in the growing-domain worst case and O(1) working state apart from its output. For a fixed finite alphabet its scan lengths also have domain-dependent bounds, but that is not a reason to prefer repeated prefix work. All implementations preserve input bytes and make no in-place compaction claim.

## Recognition and failure conditions

The clue is "keep one occurrence of every value in original order". Membership of the consumed prefix is exactly the decision state. The approach is online for an append-only input because a first occurrence never becomes wrong after later input. It is not sufficient for last-occurrence order, global singletons, adjacent-pair cancellation, lexicographically smallest distinct subsequence, deletion with undo, or a sliding window whose membership can expire. [The contract comparison](../../comparisons/duplicate-removal-contracts.md) gives concrete outputs rather than treating all duplicate problems as interchangeable.

## Edge cases and mistakes

An empty string has no representatives. A single unit survives. All equal units keep one. All different units keep the original order. `AaA` becomes `Aa`, because case is significant. A char beyond 255 is valid for the generic methods and invalid for the lowercase method. Null is rejected instead of confused with an empty answer.

Do not append while iterating the set afterward. Do not allocate a byte-sized table for arbitrary Java chars. Do not reset membership on every read. Do not build the result with repeated immutable-string concatenation and then copy the linear-time claim unchanged. Do not mark a flag before deciding whether the value was new. Do not stop validation after all 26 lowercase slots are full. No shared mutable membership table is reused between calls.

The decoded method deliberately does not promise idempotence under re-decoding malformed strings. For input units `a`, high-surrogate, `a`, low-surrogate, the repeated separator disappears. Output units are `a`, high-surrogate, low-surrogate, which now include a pair. This is documented behavior, not a reason to silently switch equality contracts.

## Practice by difficulty

Easy: [String Duplicates Removal](../../problem-sets/string-duplicates-removal.md), current official title and two examples verified. It practises stable membership with mixed-case input. The separate page gives progressive hints, an original solution, a standalone ordinary-judge file and the exact current Java method signature.

No medium or hard problem is relabelled as this same contract. Similar names often add a different objective. The comparison explains those recognition boundaries; later source rows remain separate work. Local example checks are not online acceptance claims.

## Revision and interview questions

**Why is HashSet allowed when output must keep order?** Input traversal decides when to append. The set supplies only membership, never output iteration order.

**Why is a boolean enough?** The output decision distinguishes zero previous occurrences from at least one. It does not distinguish one from two or more.

**Why not use 26 flags everywhere?** The index is valid only for checked lowercase English. Mixed case and arbitrary UTF-16 units require a different domain or a set.

**What proves stability?** Each appended unit is encountered at its earliest original position. Reads only move forward, so their append order is increasing first position.

**What if output means characters seen exactly once?** Count the complete input, then scan in original order. A first occurrence can later stop being globally unique.

**Is the generic flag method O(1) space?** Its membership table is fixed-size relative to n, but it still allocates 65536 booleans and the result uses output storage. State both facts.

[Implementation](../src/main/java/atlas/strings/StableDistinct.java), [demo](../src/main/java/atlas/strings/StableDistinctDemo.java), [tests](../src/test/java/atlas/strings/StableDistinctTest.java) and [adapter](../src/main/java/atlas/strings/StableDistinctJudge.java) are independent Java files. Run `mvn -pl 05-strings -am test`. The demo prints `ban`, `cbad`, `geEksforG`, then the two distinct emoji. Related: [First Non-Repeating Character](08-first-non-repeating-character.md), [Character Frequency](07-character-frequency.md), [HashSet membership](../../patterns/hash-set-membership.md) and [Boolean Frequency Array](../../patterns/boolean-frequency-array.md).
