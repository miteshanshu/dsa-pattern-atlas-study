# Frequency Counting

## Central idea

Membership asks whether a value occurred. Frequency asks how many occurrences it owns. A map from value to count lets the current input position extend exact prefix information instead of repeatedly rescanning earlier data.

The concrete task here is finding a strict majority among arbitrary int values. The map stores exact frequencies; the threshold decides the answer. This differs from a voting balance, which represents copies left after conceptual cancellation and is not an original occurrence count.

## Recognition and preconditions

Use exact frequency counting when multiplicities decide the answer and distinct keys can be stored. Examples include detecting a count threshold, comparing multisets and finding values with repeated occurrences. Each output has its own stopping rule. A general histogram cannot stop just because one value repeats; a strict-majority search can stop after witnessing enough copies against the original full length.

The tested helper accepts arbitrary int keys, rejects null and leaves input unchanged. Empty input returns OptionalInt.empty. No legal value is reserved as missing. A HashMap handles sparse signed keys without allocating a slot for every integer between a minimum and maximum.

Expected constant basic-operation cost requires suitable hash dispersion. The map is auxiliary storage, including entries, boxed keys/counts and backing capacity. This is not an O(1)-space method merely because the code has one map variable.

## Template implementation

```java
  public static OptionalInt byFrequency(int[] values) {
    Objects.requireNonNull(values, "values");
    Map<Integer, Integer> counts = new HashMap<>();
    for (int value : values) {
      int copies = counts.getOrDefault(value, 0) + 1;
      counts.put(value, copies);
      // The denominator is the complete input length, not the prefix length.
      if (copies > values.length / 2) return OptionalInt.of(value);
    }
    return OptionalInt.empty();
  }
```

This method asks for one strict majority, not a returned frequency table. Its early return is tied to that output contract. The complete compiled class and other approaches are linked below.

## Invariant and proof

Before processing position i, counts[v] equals the number of occurrences of value v at positions less than i. Values absent from the map have count zero. The initially empty map represents the empty prefix. Incrementing exactly the current value accounts for one new occurrence and leaves every other count unchanged.

If the new count exceeds the complete input length divided by two, the already-seen copies themselves are a majority certificate. Unseen input can add competitors but cannot remove these copies. Therefore early success is sound. The denominator stays the original complete length, not the prefix size.

If no value crosses the threshold and the scan ends, every stored count is its value's full frequency, and each is at most half the original length. Every value that appears is stored. There is no strict majority, so an empty result is complete.

At most one value can qualify, because two distinct counts each greater than half would require more positions than exist. This uniqueness makes early return sufficient for this task. It would not justify returning after the first qualifying value in a problem that can have several answers.

## Detailed dry run

For `[1,1,2,2,2]`, the full threshold is floor(5/2), which is two. The first one gives count one. The second one gives count two, not greater than two. Do not accept it just because it currently fills the processed prefix.

The first two gives count one. The next gives count two. The last gives count three, so two qualifies. The map has retained two entries, not a table of all possible int values. The input array has not been reordered or modified.

For `[1,1,2,2]`, both complete counts are two and the threshold is two. Neither qualifies. For `[0,-1,0]`, zero reaches two while the threshold is one, so zero is returned as a real value. An absent result cannot use zero as its marker.

![Diagram: frequency counting majority](diagrams/frequency-counting-majority.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before position i: counts store exact prefix multiplicities"] --> B["Read current value v once"]
 B --> C["counts at v increases by exactly one"]
 C --> D["Compare with original full length / 2"]
 D --> E["Above threshold: witnessed copies certify majority"]
 E --> F["Otherwise advance; retain exact prefix counts"]
```

</details>

[Editable diagram source](diagrams/frequency-counting-majority.mmd).

## Complexity and storage model

For n input positions and d encountered distinct values, there are at most a constant number of map operations per visited position. With suitable dispersion, expected time is O(n), and live auxiliary storage is O(d). Early success can reduce the number of visited positions, but the worst case still scans all n.

Each stored count is at most n, so it fits an int for Java array input. The method checks count > n/2 rather than multiplying the count. A long-running unbounded stream needs an explicit overflow policy; this array helper is not that service.

A method that iterates a HashMap's entry set must also consider capacity plus size. The strict-majority template never iterates entries. The n/3 frequency implementation does iterate them after building a default-growing map, whose capacity is accounted for in its O(d) storage and expected linear bound. It sorts only at most two selected result values, not all d keys.

## Variants

A direct-address [frequency array](frequency-array.md) uses counts[value] under a checked small dense domain. Its initialization costs O(D), and sparse huge domains make it wasteful or impossible to allocate. Do not derive D from a tiny sample and present it as a general integer solution.

The more-than-n/3 practice fully builds a map, then selects each key whose final count exceeds original n/3. Up to two keys can qualify. It returns a fresh ascending list for a deterministic course contract; HashMap iteration order itself is not promised. The strict-majority helper can instead stop early because there is at most one answer and the threshold has already been witnessed.

A complete histogram, most-frequent-value result or multiset-equality check needs its own full explanation and tie/length/output rules. This guide teaches the exact-count mechanism through majority thresholds; it does not complete later source rows automatically.

## Failure cases and alternatives

A HashSet can tell whether a value repeats but cannot distinguish two copies from ten. A sum or XOR compresses different multisets into the same value. Neither supplies exact counts. A voting balance may be much smaller than original frequency because unequal pairs have cancelled.

When constant auxiliary space is mandatory and only a strict majority is requested, [Boyer-Moore voting](boyer-moore-voting.md) is a better fit. It keeps a candidate then verifies original frequency. Its small state cannot replace the map for every exact-frequency output.

Watch the threshold operator. For n four, a count of two is half, not a strict majority. Do not count only a prefix while comparing with that prefix's length. Do not sort the input silently to avoid a map when the caller expects read-only behavior. If sorting copied input is chosen, include its copy storage and sorting time.

## Practice and revision

[Majority Element, Easy 169](../problem-sets/majority-element.md) compares repeated rescanning, exact map counting and verified voting. [Majority Element II, Medium 229](../problem-sets/majority-element-ii.md) makes the multiple-answer stopping rule explicit. These are verified official identities with full independent solutions, not invented titles.

For revision, state exactly what one map entry means after i visits. Explain why one increment preserves that meaning. Then explain which request permits early return and why its threshold refers to the original total. Finally count the actual entries and backing storage, not only local variables.

**Is a count of two enough?** Only for duplicate existence, not generally for majority.

**Why can strict-majority counting stop early?** The witnessed original copies already exceed half the final total, and no future input can remove them.

**Why does voting need another pass?** Its balance is a residual summary, not an exact original count.

[Compiled source](../04-arrays/src/main/java/atlas/arrays/MajorityVotes.java) | [Source note](../04-arrays/notes/11-majority-element.md) | [Comparison](../comparisons/majority-frequency-vs-voting.md) | [Recognition guide](../PATTERN-RECOGNITION.md) | [Repository root](../README.md)

## Sources

- https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/HashMap.html
- https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/OptionalInt.html
- https://leetcode.com/problems/majority-element/description/
- https://leetcode.com/problems/majority-element-ii/description/
