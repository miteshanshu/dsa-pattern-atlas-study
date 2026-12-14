# Latest-occurrence boundary

[Hashing](../README.md) | [Repository root](../../README.md)

## Remember the obstacle, not every expired token

I use this pattern for a longest contiguous range in which every token appears at most once. A map stores the latest processed position for each token. The left boundary describes the current candidate. They describe different scopes: the map is prefix history, while the boundary selects the live suffix.

The prerequisites are equality-based tokens and a constraint where discarding a prefix cannot create a duplicate. Positions must be processed in original order. This works for integer arrays and suitably tokenized strings. It does not solve noncontiguous subsequences, arbitrary signed-sum constraints or minimum-covering multiplicities.

![Diagram: Latest-occurrence boundary](../diagrams/latest-occurrence-boundary.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Read incoming token<br/>find old position p"]
 A --> B["Candidate lower bound<br/>p plus 1 if p exists"]
 B --> C["New left is maximum of<br/>old left and lower bound"]
 C --> D["Stale history cannot<br/>move left backwards"]
 D --> E["Record current position<br/>compare valid suffix length"]
```

</details>

[Editable source](../diagrams/latest-occurrence-boundary.mmd).

## Derive the jump

Suppose x arrives at r and its previous occurrence is p. If p is at least left, any start s with left<=s<=p includes x at p and r. None of those starts is valid. Starting at p+1 removes that conflict. The previous live suffix had no other duplicate, so its remaining suffix is still distinct. If p<left, the old copy is already excluded. Moving left to p+1 would undo an earlier necessary repair.

Keep the largest lower bound seen so far. That is why ` max` appears. Updating the latest position must still happen even when p is stale, because the new position r can constrain a future arrival.

## Template implementation

```java
    public static Range byLastSeen(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        Map<Integer, Integer> last = new HashMap<>();
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < tokens.length; right++) {
            Integer previous = last.put(tokens[right], right);
            if (previous != null) left = Math.max(left, previous + 1);
            if (right - left + 1 > bestLength) {
                bestStart = left;
                bestLength = right - left + 1;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }
```

The compiled, null-checked method is ` UniqueRanges.byLastSeen` in [the library](../src/main/java/atlas/hashing/UniqueRanges.java). This template uses its Range record. Empty input returns `[0,0)`. Strict improvement keeps earliest ties.

## Trace and proof checkpoints

For `[4,7,7,4]`, positions 0 and 1 make range `[4,7]`. At 2, previous 7 is 1, so left becomes 2. At 3, previous 4 is 0, so max(2,1) keeps 2. The best remains `[0,2)`. Dropping max would report an invalid length 3 candidate.

At each endpoint, starts removed previously still contain an earlier conflict, and starts removed now contain the new duplicate pair. Thus the repaired left is the earliest valid start. Every other valid candidate ending here is no longer. The best over all endpoints is therefore optimal. No pointer moves backwards and no earlier prefix needs rescanning.

One lookup/update per input position gives expected O(n) time. Extra keys are O(d_prefix), bounded by min(n, U). A run may have a tiny live suffix but retain many expired keys. This is intentional. Do not describe that storage as current-window size. An ordered map gives O(n log(d+1)) time if hash assumptions are unsuitable.

## Variants, failures and practice

Allowing at most m copies requires more occurrence positions or live counts, not a single previous index. Counting all valid ranges adds ` right-left+1` after the same uniqueness repair; returning the longest compares lengths instead. A stream can retain absolute ordinals but needs another plan if it must return the original content rather than only positions. Tokenization decides equality before the pattern begins.

Compare [live-frequency repair](live-frequency-repair.md), [their state scopes](../comparisons/historical-vs-live-window-state.md), and [decoded offsets](../comparisons/decoded-window-boundaries.md). Practise [Medium 3](../solutions/unique-longest-3.md), then explain why [Hard 76](../solutions/unique-cover-76.md) uses a different validity direction. The most common bugs are reading the just-written value instead of the previous value, moving left backwards and treating map size as range length.
