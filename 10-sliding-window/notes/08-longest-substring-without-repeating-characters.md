# Longest distinct substrings come from the earliest valid start

[Chapter](../README.md) | [Repository](../../README.md)

A substring keeps original neighboring positions. I cannot sort the characters or skip an inconvenient repeat. For each right endpoint, I need the earliest start that leaves no repeated symbol. That one boundary gives the longest valid range ending here.

Take tokens [9, 4, 6, 4, 9, 7, 6, 8]. The second 4 conflicts with index 1. A set scan removes 9 and then the old 4, leaving [6, 4]. A last-position map jumps directly to index 2. The old 9 at index 0 is outside that range and must not pull left backwards when 9 returns. The earliest maximum eventually becomes [3, 8), containing [4, 9, 7, 6, 8].

## Recognition and prerequisites

Start with the output geometry. This is a contiguous original range, not a subsequence or a sorted group. Validity means every token occurs at most once. Deleting a prefix preserves that property. Once a start includes two equal positions, keeping that start and extending farther cannot remove the conflict. These two facts justify a forward-only boundary.

Read [arrays](../../04-arrays/README.md), [hashing](../../08-hashing/README.md), [strings](../../05-strings/README.md) and [variable-size windows](07-variable-size-sliding-window.md). The exact mapped technique is [HashSet/HashMap + Variable Window](../../patterns/hashset-hashmap-variable-window.md). The slash names two state choices, not interchangeable storage.

## Build the reference before retaining overlap

For each start, create an empty set and extend until the first repeat. A repeat makes every longer range at that same start invalid, so stopping is safe. Compare all valid prefixes, preferring the earliest start on a length tie. Expected time is O(n squared), not O(n cubed), because this reference retains the set while extending one start. Rebuilding a set separately for every start/end pair is a different cubic method.

The first-repeat stop does not miss a later valid answer. It only abandons extensions of the current fixed start. The next outer start gets a fresh set. The production quadratic reference and the test pair oracle use different logic. The oracle explicitly compares every pair within each candidate, so it is deliberately slower.

## Keep exact live membership with a set

Before reading position right, the set represents [left, right), with each token present once. If the incoming token is already present, remove the exact outgoing token and advance left. Continue until the old occurrence has left, then add the incoming one. An if is insufficient when the conflict is not the first live token.

After repair, left is the earliest valid start at this endpoint. Every smaller start contains a repeated pair, either from this incoming token or an earlier conflict whose bound still applies. Thus the repaired suffix is the longest valid ending here. Checking every endpoint gives a global optimum. The [set guide](../patterns/unique-token-live-set.md) proves the removal loop and total movement.

## Replace removals with historical last positions

A map stores the latest consumed position of each token, including expired tokens. On an incoming value, obtain its old position, update the map and set left to max(old left, old position + 1). A missing value contributes no bound. Do not clear history after a repeat. Overlapping candidates such as dvdf still matter.

For abba, the second b forces left to 2. The final a was at 0, but left must remain 2. Assigning old position + 1 without the maximum would reintroduce both b positions. The [jump guide](../patterns/unique-token-last-position.md) derives the maximum as a combination of constraints, not a memorized patch.

## Complete Java 17 implementation

The reusable token methods compare full int values, do not mutate input and return immutable half-open positions. Empty input returns [0, 0). Equal maximum lengths retain the earliest start. These methods assume the caller does not mutate the array concurrently. [The contract](../patterns/unique-token-contract.md) distinguishes scalar text positions from UTF-16 offsets and visible graphemes.

```java
package atlas.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/** Longest contiguous range of distinct int tokens, with earliest ties. */
public final class UniqueTokenWindow {
    private UniqueTokenWindow() { }

    public record Range(int start, int end) {
        public Range {
            if (start < 0 || end < start) throw new IllegalArgumentException("range geometry");
        }
        public int length() { return end - start; }
    }

    /** Local shape checks do not prove that a user-created frame came from a scan. */
    public record Step(int right, int incoming, int previous, int leftBefore,
                       int leftAfter, Range best) {
        public Step {
            Objects.requireNonNull(best, "best");
            if (right < 0 || previous < -1 || previous >= right || leftBefore < 0
                    || leftBefore > leftAfter || leftAfter > right || best.end() > right + 1L) {
                throw new IllegalArgumentException("step geometry");
            }
        }
        public int liveLength() { return right - leftAfter + 1; }
    }

    /** A separate set is rebuilt for each start; expected O(n squared) time. */
    public static Range quadratic(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        Range best = new Range(0, 0);
        for (int start = 0; start < tokens.length; start++) {
            Set<Integer> seen = new HashSet<>();
            for (int end = start; end < tokens.length && seen.add(tokens[end]); end++) {
                if (end - start + 1 > best.length()) best = new Range(start, end + 1);
            }
        }
        return best;
    }

    /** The set is exact live membership, so expiry removes every skipped token. */
    public static Range bySet(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        Set<Integer> live = new HashSet<>();
        int left = 0;
        Range best = new Range(0, 0);
        for (int right = 0; right < tokens.length; right++) {
            while (live.contains(tokens[right])) live.remove(tokens[left++]);
            live.add(tokens[right]);
            if (right - left + 1 > best.length()) best = new Range(left, right + 1);
        }
        return best;
    }

    public static Range byLastSeen(int[] tokens) {
        return scan(tokens, 0, null);
    }

    /** Cap limits retained frames only. Even cap zero scans the whole input. */
    public static List<Step> trace(int[] tokens, int cap) {
        Objects.requireNonNull(tokens, "tokens");
        if (cap < 0) throw new IllegalArgumentException("negative trace cap");
        List<Step> rows = new ArrayList<>();
        scan(tokens, cap, rows);
        return List.copyOf(rows);
    }

    private static Range scan(int[] tokens, int cap, List<Step> rows) {
        Objects.requireNonNull(tokens, "tokens");
        Map<Integer, Integer> last = new HashMap<>();
        int left = 0;
        Range best = new Range(0, 0);
        for (int right = 0; right < tokens.length; right++) {
            int before = left;
            Integer previous = last.put(tokens[right], right);
            // Historical positions before left cannot undo an earlier repair.
            if (previous != null) left = Math.max(left, previous + 1);
            if (right - left + 1 > best.length()) best = new Range(left, right + 1);
            if (rows != null && rows.size() < cap) {
                rows.add(new Step(right, tokens[right], previous == null ? -1 : previous,
                        before, left, best));
            }
        }
        return best;
    }

    /** Token offsets count Unicode scalar values; source offsets count UTF-16 units. */
    public record TextRange(Range tokens, Range utf16) {
        public TextRange {
            Objects.requireNonNull(tokens, "tokens");
            Objects.requireNonNull(utf16, "utf16");
            if (utf16.length() < tokens.length() || (long) utf16.length() > 2L * tokens.length()) {
                throw new IllegalArgumentException("incompatible widths");
            }
        }
    }

    /** Rejects unpaired surrogates. Does not normalize or segment grapheme clusters. */
    public static TextRange codePoints(String text) {
        Objects.requireNonNull(text, "text");
        // Validate the full string before returning any answer or allocating projection arrays.
        int count = 0;
        for (int i = 0; i < text.length(); count++) {
            char ch = text.charAt(i++);
            if (Character.isHighSurrogate(ch)) {
                if (i == text.length() || !Character.isLowSurrogate(text.charAt(i++))) {
                    throw new IllegalArgumentException("unpaired high surrogate");
                }
            } else if (Character.isLowSurrogate(ch)) {
                throw new IllegalArgumentException("unpaired low surrogate");
            }
        }
        int[] points = new int[count];
        int[] offsets = new int[count];
        for (int i = 0, offset = 0; i < count; i++) {
            offsets[i] = offset;
            points[i] = text.codePointAt(offset);
            offset += Character.charCount(points[i]);
        }
        Range chosen = byLastSeen(points);
        int begin = chosen.start() == count ? text.length() : offsets[chosen.start()];
        int end = chosen.end() == count ? text.length() : offsets[chosen.end()];
        return new TextRange(chosen, new Range(begin, end));
    }
}
```

The [standalone DistinctRange class](../native/unique-token-template/DistinctRange.java) has no repository imports. The [demo](../src/main/java/atlas/window/UniqueTokenWindowDemo.java) prints the eight-token state. From the repository root, run `mvn -pl 10-sliding-window -am test`, then `java -cp 10-sliding-window/target/classes atlas.window.UniqueTokenWindowDemo` with Java 17. The [complete ledger](../worked-examples/unique-token-ledger.md) follows these exact inputs, not an invented run.

## Time, space and output

Set removal visits each input position at most once, in addition to the right scan. Map jumping uses one update per position. Under well-dispersed hashing, both are expected O(n). Neither has a worst-case constant hash-operation promise. The live set uses O(L) entries for maximum live length L. The map retains O(D) distinct-prefix keys, which can exceed L. Both bounds are at most n for int tokens.

A range result has constant retained size, but these implementations may allocate temporary immutable Range objects on improvements. Total allocation can be O(n), with O(1) live answer records excluding collections. A requested text copy costs its selected UTF-16 length. Scalar projection uses O(m) arrays for m decoded values plus map storage and scans all UTF-16 units. A trace cap q retains O(min(q,n)) scalar frames but still scans and builds the full historical map. Tracing is not streaming memory bounded by q.

## Boundaries and common mistakes

All-equal input has length one when nonempty. All-unique input selects the whole range. Adjacent repeats may need one removal; a repeat deep in the window needs several. A stale previous occurrence changes nothing. Equality is exact int equality; case folding and normalization are not implicit. Negative int tokens and full int extremes are ordinary values.

A global seen set without expiry is not live membership. A historical map without positions cannot tell stale from live. Clearing on a duplicate discards overlapping candidates. Updating best before repair can record an invalid range. A greater-than-or-equal improvement replaces the earliest tie with a later one. Repeated substring construction inside the scan adds hidden copying.

## Practice without changing the objective silently

The [practice route](../problem-sets/unique-substring-practice.md) provides six increasing hints and separate original solutions. Medium 3 asks for a unique substring length. Easy 219 asks whether equal positions are close enough, where only the nearest previous equal value matters. Hard 992 counts exactly K distinct values, allowing repeats and requiring frequencies rather than this set invariant. The [comparison](../comparisons/unique-token-versus-counted-windows.md) explains the state changes. These contrast solutions do not complete later source occurrences.

## Revision and interview reasoning

Why can a discarded start never return? Its repeated pair remains inside every extension with that start. Why does the set need a while? The old copy may be after several other tokens. Why is a nested repair still linear? Each left position is expired at most once. Why can the map keep stale keys? Their positions are ignored through the maximum. Why is a map not always less memory? It retains every distinct historical key. What does character mean? State the tokenization and return coordinate system first.

Reproduce the eight-token ledger, then abba. Derive the earliest valid start from all repeated pairs, and explain the strict best update. Contrast unique substrings with distinct subsequences, at-most-K distinct windows and required-multiplicity covers. A familiar word such as longest is not enough to justify this scan.


## Visual explanation

![Diagram: Longest distinct substrings come from the earliest valid start](../diagrams/08-longest-substring-without-repeating-characters.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Read next token] --> B[Recover previous position]
 B --> C[Left is maximum of old left and previous plus one]
 C --> D[Repaired suffix is unique]
 D --> E[Record only a strict length improvement]
 E --> F[Keep earliest tied answer]

```

</details>

[Editable diagram source](../diagrams/08-longest-substring-without-repeating-characters.mmd).
