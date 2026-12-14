# Last-seen window jumps

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Remember the position, not just membership

When a repeated value breaks a distinct range, only its last position matters. If that position is live, the new start must move one step after it. I do not need to remove every intervening key from the map. The map represents latest historical positions, not exact live membership.

Recognition comes from a contiguous all-distinct objective and position-based repair. It does not come from the word "longest" alone. The previous occurrence determines a lower bound for left. All prior constraints still apply, so I combine it with the old left using a maximum.

![Diagram: last seen window jump](../05-strings/diagrams/last-seen-window-jump.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Read a b b a] --> B[Second b moves left to 2]
 B --> C[Last a was at 0]
 C --> D{Is old a inside live range?}
 D -->|No| E[Keep left at 2]
 D -->|Yes in general| F[Move after previous position]
 E --> G[Valid suffix b a]
```

</details>

[Editable source](../05-strings/diagrams/last-seen-window-jump.mmd).

## Preconditions

The template uses UTF-16 positions in an immutable Java String, returns half-open offsets, rejects null and chooses the earliest maximum-length range. A missing key means no previous occurrence. A previous position below left is stale and must not change the range.

## Template implementation

```java
    public static Range byLastSeen(String text) {
        Objects.requireNonNull(text, "text");
        Map<Character, Integer> last = new HashMap<>();
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < text.length(); right++) {
            Integer previous = last.put(text.charAt(right), right);
            // A repeat outside the live window must not move left backwards.
            if (previous != null) left = Math.max(left, previous + 1);
            if (right - left + 1 > bestLength) {
                bestStart = left;
                bestLength = right - left + 1;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }
```

The return record is in [UniqueWindows.java](../05-strings/src/main/java/atlas/strings/UniqueWindows.java). Putting the new position into the map returns the previous position in the same operation. The local variable still holds the old value even though the map now records the current one.

## Why the maximum is part of correctness

At each endpoint, every equal-value pair imposes a lower bound on the range start. Left already summarizes constraints from the consumed prefix. The incoming unit contributes `previous + 1`. The tightest permitted start is their maximum. Assigning that new bound without retaining the old one can undo an earlier repair.

In `abba`, the second b forces left to 2. On the last a, its old position is 0. Setting left to 1 would include both b positions. Taking max(2,1) keeps `ba`, which is valid and ties `ab`. The strict improvement check preserves `ab` as the earliest answer.

Any start before the repaired left includes a repeated pair whose endpoints have both been read. Any start at or after it removes those conflicts. Thus the range is valid and longest for the current endpoint. Checking every endpoint then finds a global optimum. Right advances once; left never decreases, so the scan terminates.

## Cost and retained state

There is one map update per input unit and a constant number of scalar operations. With expected constant-time hashing, total time is O(n). The map holds every distinct unit seen anywhere, so auxiliary storage is O(min(n,U)). A short current window does not imply a small historical map. Returning offsets costs O(1); copying a substring costs its length.

An array of last positions can remove hashing for a checked bounded domain. Its unseen sentinel must be distinguishable from a real position zero. Initializing all slots has a cost, and a 128-slot array does not represent arbitrary Java chars. This implementation deliberately keeps the general HashMap mapping named by the source.

## Decoded values and boundaries

The same latest-position recurrence can use decoded code-point positions rather than UTF-16 offsets. `codePointLength` advances the original offset by `Character.charCount(point)` while increasing a separate decoded position once. It returns a decoded length, not substring offsets. Returning a decoded substring range would also require retaining or recovering the corresponding UTF-16 boundaries.

Java decoding treats an unpaired surrogate as its own value. Neither this method nor the unit method normalizes text. Neither segments visible grapheme clusters. A combining accent is a separate code point even when it appears as part of one displayed letter.

## Failure conditions and practice

The recurrence is for repeated-value exclusion. It cannot replace the required frequency counts of a covering window. A map of historical presence alone, with no position, cannot tell whether the occurrence is still live. It also does not solve arbitrary distinct subsequences, since those can skip characters rather than repair one boundary.

[LeetCode 3 practice](../problem-sets/longest-distinct-substring.md) gives progressive hints and an independently compiled judge solution. [The abba trace](../worked-examples/unique-window-abba.md) shows every map update. [The set comparison](../comparisons/set-window-vs-last-seen.md) helps choose between an exact-live representation and historical latest positions.

What if an earlier occurrence is outside the range? Ignore its constraint using max. What if the result is requested as text? Apply the final offsets once, rather than constructing every candidate. Why not clear the map after a repeat? That discards useful positions and loses overlapping candidates such as `dvdf`, whose answer is `vdf`.
