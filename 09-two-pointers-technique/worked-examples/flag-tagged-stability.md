# Equal keys can hide reversed records

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Make identity observable

Take three immutable records: key 2 label a, key 2 label b, key 1 label c. Around pivot 1, both [c,a,b] and [c,b,a] have correct group order. Only the first preserves the two key 2 records' encounter order. Replacing both key 2 records with scalar 2 would hide the difference.

[ThreeClassRanges.Item](../src/main/java/atlas/twopointers/ThreeClassRanges.java) is an immutable record. Its label is data, not a sort key. The stableCopy method returns a fresh array containing the same item references. It does not copy records or change the original array. partitionItems rearranges the caller's references and promises no stability. Both precheck all item references for null before any mutation.

## The unstable trace

low=mid=0, high=2. The first key 2 is greater than 1, so swap a with c. The array is [c,b,a], high=1 and mid=0. c is equal, so mid becomes 1. b is greater and swaps with itself; high becomes 0. Stop. The key 2 records have reversed, even though both occurrences survived and every region is correct. The actual [demo stdout](flag-unknown-ledger.md) prints this result.

## The stable construction

First count less=0 and equal=1. The output intervals are less [0,0), equal [0,1) and greater [1,3). Initialize their next cursors 0,0 and 1. Read original a, write it at greater cursor 1. Read b, write at 2. Read c, write at equal cursor 0. Output is [c,a,b], while original remains [a,b,c].

Each cursor starts at its group's boundary and advances once per corresponding occurrence. The earlier counts reserve exactly enough disjoint cells. Therefore no group overwrites another, every original occurrence is written once and its within-group encounter order is preserved. This argument also handles the same immutable object reference appearing multiple times. Multiplicity is counted by occurrences, not unique reference identity.

## Costs, tests and limits

Counting and scattering take Theta(n+1) time and output storage for n references. Other state is constant. No deep copy occurs; record immutability prevents fields changing after classification. Null items are rejected, including a late null. The input is unchanged even if validation fails.

Tests compare stable output with independently collected group lists and check each returned reference with identity, including repeated aliases. Separate identity-multiset tests for unstable partition check conservation without demanding a specific incidental order. The [2161 scalar solution](../solutions/stable-pivot-scatter-2161.md) uses the same encounter-order reasoning on ints. The [comparison](../comparisons/three-class-order-and-stability.md) explains when this storage tradeoff is necessary.

![Diagram: flag tagged stability](../diagrams/flag-tagged-stability.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph U["Unstable swap trace"]
 U1["2a,2b,1c"] --> U2["Swap 2a with 1c"]
 U2 --> U3["1c,2b,2a<br/>valid groups; reversed 2-records"]
 end
 subgraph S["Stable fresh output"]
 S1["Count group intervals"] --> S2["Read original a,b,c in order"]
 S2 --> S3["1c,2a,2b<br/>same references; stable order"]
 end
 U3 ~~~ S1
```

</details>

[Editable diagram](../diagrams/flag-tagged-stability.mmd) | [SVG](../diagrams/flag-tagged-stability.svg)
