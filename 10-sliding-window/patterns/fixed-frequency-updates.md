# Positive frequencies and exact-width updates

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/01-fixed-size-sliding-window.md)

## A value can outlive one occurrence

In [5,2,5], there are two occurrences of 5. When the leftmost position leaves, one 5 still belongs to the block. A set cannot tell whether removal should end membership. A frequency map stores 5:2 and 2:1, so decreasing one count preserves the remaining 5.

The fixed width decides which position expires. The map decides what that expiry does to the value's multiplicity. These are separate responsibilities. Neither a map nor a set can recover the oldest occurrence from an unordered collection of counts.

## Recognition, state and preconditions

Use this pattern for every block of a known length when the property depends on multiplicity: distinct values, duplicate values, values occurring once, or matching a target multiset. Stable equality and access to the outgoing value are required. Here keys are arbitrary ints, so a HashMap avoids allocating a domain-sized array.

The invariant is that every key has a positive count equal to its live occurrences. The sum of counts is k at a full-window observation. That sum is a proof fact, not a reason to iterate the map on every slide. The map's size already gives the number of distinct live values if zero keys are removed.

## Distinct is not exactly once

For [1,2,1,3], the live keys are 1,2,3, so distinct count is 3. Only 2 and 3 occur once, so exactly-once count is 2. These answer different questions even though both use the same frequency map. A problem statement using the word unique should be clarified through its examples and contract.

The checked core records both statistics to keep the distinction visible. A change from count 0 to 1 adds one singleton. A change from 1 to 2 removes one singleton. A change from 2 to 1 adds one singleton. A change from 1 to 0 removes one singleton. Changes between other positive counts do not affect the exactly-once count.

## Complete update mechanism

The [FixedWindow core](../src/main/java/atlas/window/FixedWindow.java) implements the complete scan and this exact helper. It is private because delta must be +1 for a real insertion or -1 for an occurrence known to be live. It is not a public arbitrary frequency editor.

```java
private static int change(Map<Integer, Integer> frequency, int value, int delta) {
        int before = frequency.getOrDefault(value, 0);
        int after = before + delta;
        if (after == 0) frequency.remove(value);
        else frequency.put(value, after);
        return (after == 1 ? 1 : 0) - (before == 1 ? 1 : 0);
    }
```

Before decreasing, the outgoing count is at least one by the invariant. After the change, a zero count removes the key. The helper returns the difference between the new and old singleton indicators. It never scans unrelated keys. The caller finishes both outgoing and incoming changes before observing the answer.

If outgoing and incoming have the same value, removal may temporarily reduce or delete its count. Insertion restores it. An observation between those steps would describe a block of k-1 positions and could report the wrong distinct or singleton count.

## Proof and slower baselines

Build the first k counts directly. Assume the invariant for the old block. Decreasing exactly the outgoing occurrence gives the common k-1 positions. Increasing exactly the incoming occurrence gives the next k positions. Keys with no remaining occurrence are absent, so map size equals distinct count. The singleton indicator difference is exact for the one changed key, so accumulating it preserves the exactly-once statistic too.

A rebuilt HashMap for each block takes expected O(m&#42;k) time and O(k) working state. The implemented independent `recomputedStatistics` avoids even that shared mechanism. It identifies first occurrences and counts them with nested loops, using O(m&#42;k^2) worst-case time and O(m) output. That slower implementation provides a different route to test the optimized one.

## Complexity and storage choices

Under ordinary HashMap dispersion, the full frequency scan takes expected/amortized O(n) time. Each input occurrence enters once and all but the last k occurrences leave once. At most min(k,d) keys are live for d distinct input values. Returned immutable records add O(m) storage. A maximum-only reduction keeps no per-window result list.

A verified small domain can use an array of counts, plus counters updated at zero/one/two transitions. Include domain initialization and storage in the cost. A TreeMap gives ordered keys with logarithmic operations, producing O(n log(k+1)) scan time, not O(n). Neither alternative is implemented as a production method in this checkpoint.

## Failure conditions, variants and practice

Do not decrement a key that was never in the old window. Do not keep zero keys and then call map size a distinct count. Do not use a set's remove to expire only one of several copies. Do not scan every frequency to reconstruct the sum on each slide. Keep a separate long sum if the answer also needs it.

A variable at-most-distinct window uses a validity-driven shrink loop, not a fixed-width single expiry. An anagram test compares counts with a target, not merely the number of keys. Equal distinct counts do not imply equal multisets: [1,1,2] and [1,2,2] both have two keys but different multiplicities.

Use [2461](../solutions/distinct-sum-2461.md) to combine distinctness with a sum. The [earlier fixed-frequency ledger](../../08-hashing/patterns/fixed-window-frequency-ledger.md) adds related hashing context. Later source rows for anagrams, permutation matching and exactly-k-distinct counting remain separate lessons. For revision, explain the meaning of one count, when a key disappears and why answers are observed only after a complete transition.

## Visual reasoning

![Diagram: Positive frequencies and exact-width updates](../diagrams/fixed-frequency-updates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Old [5,2,5]<br/>5:2 and 2:1"] --> B["Expire one 5<br/>5:1 and 2:1"]
 B --> C["Insert 7<br/>5:1, 2:1, 7:1"]
 C --> D["New [2,5,7]<br/>distinct 3, singletons 3"]
 B --> E["One occurrence left<br/>do not delete key 5"]
```

</details>

[Editable diagram](../diagrams/fixed-frequency-updates.mmd).
