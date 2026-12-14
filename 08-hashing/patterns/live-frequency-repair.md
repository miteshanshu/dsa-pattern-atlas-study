# Repair a live frequency window

[Hashing](../README.md) | [Repository root](../../README.md)

## Make the state describe exactly what is live

A map from token to positive multiplicity can describe a contiguous range. For uniqueness, every positive count must be 1. I add the incoming token, then expire a prefix until its count returns to 1. The stored map contains no expired zero entries. This is the same data structure as a fixed-width ledger but a different expiry rule: width is chosen by validity rather than supplied in advance.

![Diagram: Repair a live frequency window](../diagrams/live-frequency-repair.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Live range a b c<br/>all counts 1"] --> B["Append b<br/>b count becomes 2"]
 B --> C["Expire a<br/>b still has count 2"]
 C --> D["Expire old b<br/>b count becomes 1"]
 D --> E["Live range c b<br/>earliest valid suffix"]
```

</details>

[Editable source](../diagrams/live-frequency-repair.mmd).

## Why checking the incoming count is enough

Before arrival the range is distinct. Only one count changes when the new token enters, so only that token can now repeat. Removing tokens cannot increase another count. Continue removing until the incoming token is no longer repeated. Because the loop removes one position at a time, it stops immediately after the older incoming copy leaves. That is the shortest repair.

For live ` abc` and incoming ` b`, removing ` a` is not enough. The live content would still be ` bcb`. Removing the old ` b` gives ` cb`. An ` if` instead of a ` while` fails this trace. The final suffix is the earliest valid one, so it is the longest candidate ending here.

## Template implementation

```java
    public static Range byFrequencies(int[] tokens) {
        Objects.requireNonNull(tokens, "tokens");
        Map<Integer, Integer> live = new HashMap<>();
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < tokens.length; right++) {
            int incoming = tokens[right];
            live.merge(incoming, 1, Integer::sum);
            // Before this arrival the range was distinct. Only incoming can repeat.
            while (live.get(incoming) > 1) {
                int outgoing = tokens[left++];
                int remaining = live.get(outgoing) - 1;
                if (remaining == 0) live.remove(outgoing);
                else live.put(outgoing, remaining);
            }
            if (right - left + 1 > bestLength) {
                bestStart = left;
                bestLength = right - left + 1;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }
```

The null-checked, earliest-range version is ` byFrequencies` in [UniqueRanges.java](../src/main/java/atlas/hashing/UniqueRanges.java). The incoming key cannot be absent during the loop test:the repair stops when its count reaches 1, before its final copy could leave.

## Count work, not loop nesting

The outer endpoint advances n times. The left endpoint also advances at most n times across all repairs. Each token is added once and removed at most once. Expected time is O(n), not O(n²) just because there is a nested loop. Storage is O(d_live) positive keys and O(1) answer offsets, with d_live<=min(n, U). All-equal input repeatedly removes one old copy. All-distinct input never shrinks and retains n keys if the domain permits them.

This representation is easier to extend when the question asks for a budget of distinct tokens, bounded multiplicities or a running window sum. The repair predicate must change with the exact condition. Minimum covering asks whether enough required copies exist and shrinks while valid. A sum bound with arbitrary negative values lacks the same monotone validity proof.

Removing keys unconditionally loses surviving copies in more general frequency windows. Keeping zero entries breaks an interpretation of key count as distinct count. Applying the fixed-width expiry ` right-width` here solves a different question. Read the [state comparison](../comparisons/historical-vs-live-window-state.md), [fixed-width note](../notes/12-distinct-elements-in-window.md) and [practice route](../problem-sets/unique-range-practice.md). The [latest-position pattern](latest-occurrence-boundary.md) skips explicit expiry when only the most recent conflict matters.
