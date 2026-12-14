# Prefix first, last and frequency

[Hashing](../README.md) | [Repository](../../README.md) | Source coverage

![Diagram: Prefix first, last and frequency](../diagrams/prefix-first-last-and-frequency.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Existence<br/>Keep membership"]
 B["Count<br/>Keep frequency"]
 C["Longest exact range<br/>Keep first boundary"]
 D["Shortest nonempty exact range<br/>Query last boundary then replace"]
 A ~~~ B
 B ~~~ C
 C ~~~ D
```

</details>

The prefix equation is only half the algorithm. It identifies compatible earlier states. The question determines what information must survive for each state. I write those two decisions separately before implementing the map.

## Same key, different output

For exact sum k at boundary r, the key is P [r]-k. A membership set answers whether any earlier compatible start exists. A frequency map counts every compatible start. An earliest-boundary map maximizes r-l. A latest-boundary map minimizes positive r-l, provided the lookup happens before updating the current boundary. These contracts are not interchangeable.

On [0, 0, 0] with k 0, all four boundary prefixes are zero. Existence is true. Count is 6 nonempty intervals. Longest length is 3. Shortest nonempty length is 1. The map can have one key in each case, while its values and answer updates differ.

For counting, initialize 0:1 and add frequency on each query. For longest, initialize 0:0 and compare distances. For shortest, initialize 0:0, compare against the most recent earlier boundary and then overwrite. Empty-prefix frequency one and earliest boundary zero happen to describe the same boundary in different units; they are not the same stored quantity.

## Earliest versus every occurrence

If starts a<b share a key, every fixed future end r yields r-a>r-b. Earliest is sufficient for maximum length. Counting cannot discard b because it represents another interval. Returning all ranges needs the actual starts or another way to enumerate them. Its output can be Theta(n squared), so count-only O(1) result space does not transfer.

The [current compiled longest helper](../../04-arrays/src/main/java/atlas/arrays/LongestTargetRanges.java) returns one immutable boundary pair, choosing earlier starts on equal length. The [count helper](../../04-arrays/src/main/java/atlas/arrays/TargetSubarrays.java) returns a long total. Both use long keys and preserve input. Neither depends on map iteration order.

## Prefix pair enumeration versus hash lookup

A prefix array makes each range sum a single subtraction. Testing all start/end pairs still takes Theta(n squared) time. Earliest-key lookup combines cancellation with dominance to avoid that search. It has expected Theta(n) scan time and O(n) map storage under suitable hash dispersion. The running-sum baseline needs no prefix array and uses O(1) auxiliary state, but remains quadratic.

A direct-address table removes hashing only when a small complete key domain is proved. Digit parity has 1024 masks. Signed arbitrary-int prefix sums do not. Storing integer keys does not make them small or nonnegative.

## Window versus earliest prefix

Nonnegative values give the monotonicity required by the overshoot window. Extending cannot lower the sum, so while sum exceeds target, the current start cannot be repaired by more nonnegative values. Removing from the left moves toward feasibility. Keep leading zeros when equality holds to preserve maximum length. The [existing window implementation](../../04-arrays/src/main/java/atlas/arrays/LongestTargetRanges.java) validates all values before scanning.

With [3,-2] and target 1, a signed overshoot window removes 3 before -2 arrives and misses length 2. Prefix cancellation never discards that boundary because of an overshoot. It works with signs and zeros at the cost of expected hash lookup and linear storage.

An inequality is a different issue. For sum at least k, several prefix values may be compatible rather than just currentPrefix-k. A HashMap with earliest occurrence per exact key does not itself answer that range query efficiently.

## Selection and failure checklist

Choose the output first, derive its state equation, prove which earlier representatives dominate and only then choose the container. Ask whether eligibility changes as the end advances. A maximum allowed length can expire the earliest occurrence and break a permanent-first map. Ask whether arithmetic fits before subtracting a generalized target. Ask whether returning indices requires a tie policy.

Sorting loses original adjacency. Kadane maximizes sum rather than length at an exact sum. Resetting a negative prefix is unsupported here. A frequency count cannot be interpreted as an index. Read the [pattern contract](../patterns/first-occurrence-dominance.md) and trace the [ledger](../worked-examples/earliest-prefix-ledger.md) before adapting the loop.
