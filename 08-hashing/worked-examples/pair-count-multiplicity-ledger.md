# Pair-count multiplicity ledger

A frequency is the number of earlier positions I can choose, not the number of distinct values I have seen.

[Source lesson](../notes/06-count-pairs-with-given-sum.md) | [Pattern guide](../../patterns/pair-sum-prefix-frequencies.md) | [Repository](../../README.md)

![Diagram: pair count multiplicity ledger](../diagrams/pair-count-multiplicity-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input 2, 4, 2, 4, 4<br/>Target 6; start total 0"] --> B["Index 0: add 0<br/>Index 1: add 1"]
 B --> C["Index 2: add 1<br/>Total 2; earlier 2 count is now 2"]
 C --> D["Index 3: add 2<br/>Index 4: add 2"]
 D --> E["Total 6 index pairs<br/>Sorted run check: 2 times 3"]
```

</details>

## Prefix trace

Use [2, 4, 2, 4, 4] and target 6. Start with total 0 and no frequencies.

At index 0, x=2 needs 4. Its earlier count is 0, so total stays 0. Record 2 once. At index 1, x=4 needs 2. There is one earlier 2, so total becomes 1. The map is now 2:1 and 4:1.

At index 2, x=2 needs 4. The earlier 4 at index 1 adds one pair. Total becomes 2. Only after the lookup does frequency 2 become 2. At index 3, x=4sees both earlier 2s. It adds 2, so total becomes 4; frequency 4 then becomes 2. At index 4, another 4sees the same two earlier 2s. It adds 2, giving 6. These are new pairs because the later index is different.

The six index pairs are(0, 1),(1, 2),(0, 3),(2, 3),(0, 4),(2, 4). The reversed-looking value order in pair(1, 2) is valid: indices are ordered, not values. Nothing requires the smaller value to come first.

## Sorted-run trace

The protective copy is [2, 2, 4, 4, 4]. Endpoints sum to 6. They differ, so count the run of two 2s and the run of three 4s. Their product is 6. Both runs are removed and the scan stops. Original positions are not returned, but their multiplicities remain.

For [3, 3, 3, 3] and target 6, equal endpoints mean one remaining run of size 4. Its contribution is 4&#42;3/2=6. There are not two independent runs of size 4. For [1, 2, 8] and target 6, 1+8 is too large, so 8 can be discarded. Then 1+2 is too small, so 1 can be discarded. No matching pair exists.

## Overflow is part of the trace

With [Integer.MIN_VALUE, Integer.MIN_VALUE] and target 0, the true pair sum is-4294967296. The prefix method computes needed=2147483648 for the second value. That lies outside int range, so no lookup occurs. It returns 0. Narrowing that needed value back to int would incorrectly find the earlier minimum value.

For 100000 zeros, each new zero adds the prefix length:0+1+...+99999=4999950000. There is only one map entry. Result magnitude and map size measure different things. The enumeration baseline is not run for this large example because it would visit billions of pairs.

## Actual demo output

Run the root Maven build, then `java -cp 08-hashing/target/classes atlas.hashing.CountPairsDemo`. The compiled demo produced:

```text
input: [2, 4, 2, 4, 4]
enumerated pairs: 6
prefix frequencies: 6
sorted duplicate runs: 6
input after both methods: [2, 4, 2, 4, 4]
equal values: 6
one hundred thousand zeros: 4999950000
overflow is not a pair: 0
```

The [library](../src/main/java/atlas/hashing/CountPairs.java) and [demo](../src/main/java/atlas/hashing/CountPairsDemo.java) are separate compiled files. Tests use BigInteger sums for the small full-int oracle, not the same complement expression. Revision: explain each added count, identify the moment that prevents a self-pair and show why the large answer fits long.
