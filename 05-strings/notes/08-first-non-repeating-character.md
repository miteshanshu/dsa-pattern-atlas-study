# First Non-Repeating Character

[Strings](../README.md) | [Repository root](../../README.md)

## Topic introduction

A first non-repeating character has two separate conditions. Its total frequency must be one, and its position must be earlier than every other value with frequency one. I cannot answer the second condition by sorting the alphabet. I also cannot answer the first from a prefix that has not reached the end.

For `loveleetcode`, `l` and `o` both repeat. The `v` at original index 2 occurs once, so index 2 wins. Several later letters also occur once. They are valid singletons but not the first one. The required result is a position, not a sorted list of unique values and not a new string with duplicates removed.

Source row 05.08 maps exactly to Frequency Counting + Second Pass. The [dedicated pattern](../../patterns/frequency-counting-second-pass.md) teaches that composition. The previous [Character Frequency](07-character-frequency.md) lesson supplies counting contracts. This row adds the selection proof rather than claiming that merely building a table solves an order question.

## Why this pattern exists

The direct method visits each candidate position, then scans the whole input to ask whether any other position has the same value. Repeated comparisons rediscover the same multiplicity information. A complete frequency pass records that information once. The second pass can then ask a constant-size question at each position, whether its final count is one.

The two passes have different jobs. Counting establishes a global property of values. Selection preserves the original order of occurrences. Combining them gives the earliest globally valid occurrence without modifying or sorting the string. A prefix singleton is provisional. For `abca`, position 0 looks unique after the first letter but fails after the last letter. Only final counts settle that question.

## Prerequisites and exact contracts

Read [string traversal](01-string-traversal.md), [frequency tables](07-character-frequency.md) and the [order comparison](../../comparisons/unique-order-vs-frequency.md). Java String indices count UTF-16 code units. The reusable [library](../src/main/java/atlas/strings/FirstUnique.java) exposes three named contracts so a caller does not silently mix units with decoded values.

`lowercaseIndex` admits only `a` through `z`. It rejects null with NullPointerException and any value outside that alphabet with IllegalArgumentException. The complete first pass validates the whole string before selection, including a bad suffix after an apparently unique first value. Empty input is valid and returns -1. This empty-input allowance is a library extension beyond official practice 387, whose input is nonempty.

`unitIndex` treats each UTF-16 unit as a value and returns the earliest singleton unit's UTF-16 index. It accepts every Java String, including NUL and unpaired surrogates. `codePointOffset` instead uses Java's decoded values, combining a valid surrogate pair and leaving an unpaired surrogate as its own numeric value. Its result is still an original UTF-16 offset, not a decoded-value ordinal. Neither method normalizes text, folds case or segments user-perceived graphemes. All methods reject null, preserve input and keep no state between calls.

## Core explanation

After processing the first i positions, each table entry equals the number of occurrences of that value in the prefix [0,i). The next update increases exactly the current value's count by one. Other counts stay unchanged. Induction from the empty table proves that the complete first pass gives every global frequency.

Now examine original positions from left to right. Reject a position whose value has count other than one. If the count is one, that occurrence is globally non-repeating. Every earlier position has already been checked and rejected, so this occurrence is also the earliest eligible one. Returning it is safe without inspecting later positions again. If selection reaches the end, every position belongs to a repeated value and -1 is correct. For an empty input there is no candidate to inspect, so the same result follows.

A HashMap's iteration order is not part of this proof. The selection pass traverses the string. Even if a particular counting implementation currently retains insertion order, relying on it would couple the answer to a map choice. Keeping the second pass explicit directly matches the required order and works for either an array or a map.

![Diagram: Global counting followed by original-order singleton selection](../diagrams/08-first-non-repeating-character.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Read the complete string] --> B[Count every value]
 B --> C[Scan original positions from left]
 C --> D{Count is one?}
 D -->|Yes| E[Return original position]
 D -->|No| F[Advance to next position]
 F --> C
 C -->|No position remains| G[Return minus one]
```

</details>

[Editable source](../diagrams/08-first-non-repeating-character.mmd).

## Step-by-step working and detailed dry run

For `loveleetcode`, the final counts are l2, o2, v1, e4, t1, c1 and d1. The count sum is 12, exactly the input length. Selection sees l at index 0 and rejects count 2. At index 1 it rejects o for the same reason. Index 2 contains v with count 1, so it returns 2. It does not return the first letter in a map, the smallest singleton letter or the position of the first repetition.

For `aabb`, the table contains a2 and b2. All four positions fail the singleton test, so the answer is -1. For `zaabb`, the first selected position is 0. For `aabbz`, the first four positions fail and the answer is 4. For `a`, the sole count is one and the answer is 0. A return value of zero is a valid answer, not a false-like missing sentinel.

The [worked trace](../../worked-examples/first-unique-trace.md) follows both passes separately and shows why decoded offsets can differ from unit indices. The second pass starts with a finished table. It does not decrement counts as it advances, because the question asks about global frequency rather than frequency in the remaining suffix.

## Brute-force approach

For every position i, compare its value with every position j. Count the matches, including the occurrence at i. Return the first i whose match count is one. The [unitIndexByRescanning method](../src/main/java/atlas/strings/FirstUnique.java) implements this direct baseline with the same unit contract. It handles empty and arbitrary-unit inputs without an alphabet table.

There can be n candidates and n comparisons per candidate, giving O(n^2) worst-case time and O(1) auxiliary state. All-equal input forces every candidate to fail and the provided baseline performs n^2 comparisons. An early singleton can finish after one n-element scan. The baseline is useful for checking a fast method on short inputs, but repeated rescanning is unnecessary when global counts can be reused.

## Optimised approach and Java implementation

Here is the lowercase method copied exactly from the compiled library. CharacterFrequencies.lowercase performs the complete counting and validation pass. The method then reads final counts in input order.

```java
    public static int lowercaseIndex(String text) {
        int[] counts = CharacterFrequencies.lowercase(text);
        for (int i = 0; i < text.length(); i++) {
            if (counts[text.charAt(i) - 'a'] == 1) return i;
        }
        return -1;
    }
```

The [ordinary adapter](../src/main/java/atlas/strings/FirstUniqueJudge.java) returns this result under official problem 387's signature. The [standalone solution](../judge/first-unique-character-in-a-string/Solution.java) includes both loops and needs no repository classes. The [demo](../src/main/java/atlas/strings/FirstUniqueDemo.java) prints 2, 3, 2 and -1 on separate lines. The middle two results intentionally use different equality contracts on the same Java String.

## Complexity analysis

The lowercase implementation counts all n units, initializes 26 slots, then examines at most n positions. Its time is Theta(n + 26), conventionally Theta(n) for a fixed lowercase alphabet. Auxiliary space is 26 int slots plus scalar indices, so O(1). Only one int is returned. Validation is included in the count pass and no copy of the input is made.

For unit and decoded-value maps, let d be the number of distinct values and k the number of decoded values where relevant. Under ordinary hash-table assumptions, counting plus selection takes expected O(n) time, with O(d) retained entries. Hash lookups are an assumption behind that expected bound, not a universal guarantee about all maps. The decoded loop advances one or two units per value and therefore visits the n-unit string in linear time. Java's finite unit and decoded domains cap d, but O(d) is the useful storage description when comparing real inputs. See the [pattern guide](../../patterns/frequency-counting-second-pass.md) for why the alphabet parameter should remain visible before calling space constant.

The largest count is n. Java String length is an int, so an int count can represent every frequency within one String. Counts are not added across unrelated inputs. Returning a UTF-16 offset also fits int because it is less than the String's length. These bounds do not establish safety for a streaming counter with unbounded total input.

## Recognition clues, alternatives and failure conditions

Look for a value-level global condition followed by an original-order selection condition. Words such as first value occurring exactly once suggest counting followed by a stable scan. The conditions matter more than the word character. The same composition can select the first array value with a required global multiplicity if equality and index semantics are defined.

A set alone loses multiplicity. Removing a value from a set every time it repeats can accidentally add it back on a third occurrence. Sorting groups equal values but changes positional order unless original offsets are retained and compared. A sliding window answers a different question about a moving range. This task asks about the entire fixed input, so no boundary repair is needed.

A queue can support a stream's current first singleton when counts remove invalid candidates from its front. It cannot guarantee that the current answer remains unique after future input. For an offline final answer, the complete count pass is simpler. No streaming implementation or later duplicate-removal/window source row is claimed by this lesson.

## Edge cases and common mistakes

Return -1 when there is no singleton. Do not return zero by default, because zero names a real first position. Count occurrences rather than storing only presence. In `aaab`, a appears three times and is not eligible. Do not take the smallest key with count one. In `zaab`, input order chooses z at 0, even though b is alphabetically smaller.

Do not return before the lowercase validation pass finishes. Input `aB` must be rejected under that contract rather than returning zero. Do not decrement the table during selection, which would turn a global count into a suffix count. Do not call a low surrogate's unit index a code-point offset. A library can support both questions only by naming them separately.

## Practice problems

The [practice guide](../../problem-sets/first-unique-character.md) verifies Easy 387 First Unique Character in a String, its lowercase assumptions, all three official examples, increasing hints and an original Java solution. No unrelated Medium or Hard problem is inserted to fill a heading. Frequency windows and other later source rows retain their own practice scope. No online acceptance or personal solve history is claimed.

## Revision notes

Finish global counts first. Scan original positions second. A final count of one proves uniqueness; the ordered scan proves firstness. Keep missing -1 separate from a valid index zero. State the alphabet, equality unit and return-position unit. Empty input and invalid input are different contracts.

## Interview questions

Why are two passes needed here? One pass obtains final multiplicities; the next preserves original-order selection without relying on map iteration. Can the method return a prefix singleton early? No, a later equal value can invalidate it. Why not scan the count array for the first one? Array position is alphabet order, not input order.

Can an ordinary HashMap choose the answer by its first entry? No, its traversal does not express the input position contract. What does codePointOffset return after a supplementary pair? It returns the original unit offset, which can differ from the decoded-value ordinal. Does this find the first unique visible symbol? Not in general, because grapheme boundaries and normalization are outside the contract.

## Related concepts

Continue with the [dedicated pattern](../../patterns/frequency-counting-second-pass.md), [order comparison](../../comparisons/unique-order-vs-frequency.md), [worked trace](../../worked-examples/first-unique-trace.md) and [practice](../../problem-sets/first-unique-character.md). The [Strings index](../README.md) preserves later source rows without giving them completion credit.
