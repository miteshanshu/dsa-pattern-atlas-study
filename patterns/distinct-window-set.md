# Distinct window with a set

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## What the set remembers

I use this pattern when a contiguous range must contain at most one copy of each value. The set is the membership of the current live range, not the whole prefix. A value removed from the range must leave the set too, so it can enter again later.

For a fixed right endpoint, the best candidate starts as far left as validity allows. If the new value is absent, extending is safe. If it is present, I remove a prefix through its old occurrence. Stopping before that occurrence leaves the repeat. Moving farther is unnecessary and can lose a longer answer. This gives the shortest repair and therefore the longest valid range ending at this right endpoint.

## Preconditions and recognition

The range is contiguous and removing a prefix cannot create a duplicate. The membership test and removal use the same equality contract. The template compares Java UTF-16 units. Empty input gives an empty range; null is rejected. Returned offsets are half-open and earliest ties win. A decoded-code-point or grapheme requirement needs a different tokenization layer.

![Diagram: distinct window set](../05-strings/diagrams/distinct-window-set.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Live range a b c] --> B[Incoming b]
 B --> C[Remove a from front]
 C --> D[Still contains b]
 D --> E[Remove old b from front]
 E --> F[Live range c]
 F --> G[Add new b]
 G --> H[Live range c b]
```

</details>

[Editable source](../05-strings/diagrams/distinct-window-set.mmd).

## Template implementation

```java
    public static Range bySet(String text) {
        Objects.requireNonNull(text, "text");
        Set<Character> live = new HashSet<>();
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < text.length(); right++) {
            char incoming = text.charAt(right);
            while (live.contains(incoming)) live.remove(text.charAt(left++));
            live.add(incoming);
            if (right - left + 1 > bestLength) {
                bestStart = left;
                bestLength = right - left + 1;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }
```

The `Range` record and imports are in [UniqueWindows.java](../05-strings/src/main/java/atlas/strings/UniqueWindows.java). [The main note](../05-strings/notes/10-longest-substring-without-repeating-characters.md) defines its full contract. A range avoids copying a candidate substring on every improvement.

## Prove the loop through one repair

Before a read, the set contains exactly the units in `[left,right)`, each once. Suppose the range is `abc` and the incoming unit is `b`. Removing `a` leaves `bc`, but `b` is still present. Removing the old `b` leaves `c`. Adding the new `b` gives `cb`, which is distinct. An `if` would perform only the first removal and leave an invalid range.

Every removed prefix start is invalid at this endpoint, and adding more characters cannot make that duplicated pair disappear. Those starts are permanently irrelevant for later endpoints until left has passed the conflict. Earlier discarded starts were already invalid for earlier conflicts. Thus the repaired suffix is the earliest valid start, and comparing it with the recorded best covers an optimal range at every endpoint.

## Complexity and implementation choices

Both pointers only advance. Each unit is inserted once and removed at most once. Expected hash operations total O(n), while membership storage is O(min(n,U)), with U the unit domain size. The returned `Range` is O(1); making the final substring would require storage proportional to the chosen length. Hashing assumptions matter, so this is an expected-time claim.

The set version is useful when the maintained state should describe exactly what is live. A queue of tokens plus a set can adapt the same repair to a stream if the expired token is otherwise unavailable. In an ordinary String, `charAt(left)` supplies it directly. A stream implementation still needs to retain the live tokens, not just a set with no expiry order.

## Variants and failure conditions

An at-most-k-distinct window needs frequencies, because removing one occurrence may leave another in the range. This set-only invariant no longer holds. A shortest covering range needs required multiplicities and a different update objective. Arbitrary sum predicates with negative values do not inherit this repair proof. A subsequence is not a contiguous range.

For `abba`, the result is the earliest `ab`, not the later tied `ba`. For empty input, no loop runs and both offsets are zero. For repeated input, every new position removes the previous copy. No global table is shared between calls. Forgetting to delete expired membership can shrink through a value that is no longer present and can even walk beyond the valid prefix.

## Practice and revision

[LeetCode 3](../problem-sets/longest-distinct-substring.md) is Medium and asks for length only. First identify contiguity, then state the live-membership invariant, then implement the repair. The independent pair-check reference and exhaustive tests are in this chapter. The [last-seen guide](last-seen-window-jump.md) replaces repeated removal with a position jump; [the comparison](../comparisons/set-window-vs-last-seen.md) explains what state is lost and retained.

Why is the inner loop safe? Each iteration removes the exact leftmost live unit and advances left, so live membership remains exact. Why is it linear in expected time? No position is removed twice. Why a while, not if? The conflicting unit may be several positions from the front.
