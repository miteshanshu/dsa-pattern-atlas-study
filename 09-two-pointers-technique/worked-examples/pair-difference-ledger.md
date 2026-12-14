# A pair-difference ledger with duplicate identity

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/20-pair-difference-problems.md)

![Diagram: pair-difference-ledger](../diagrams/pair-difference-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Probe 0,1: gap 0; count 0"] --> B["Probe 0,2: gap 1; count 1"]
 B --> C["Skip lower 1 s; next probe 2,3"]
 C --> D["Probe 2,4: gap 1; count 2"]
 D --> E["Skip lower 2 s; probe 4,5 gap 0"]
 E --> F["right 6 ends; no trailing row"]
```

</details>

## Start with one unsorted multiset

The [demo](../src/main/java/atlas/twopointers/PairDifferenceDemo.java) uses [3,1,1,2,2,3]. Its sorted copy is [1,1,2,2,3,3]. The caller's array remains in its original order. The trace positions below belong only to the sorted copy. They are not original index witnesses.

1. At sorted positions 0,1 the gap is 0. Target 1 is larger. No unresolved lower value can pair with this upper 1 at gap 1, so advance right to 2.
2. At positions 0,2 the gap is 1. Record value pair(1,2), answer 1. Retire both lower ones, taking left to 2. Normalize right to 3 because a position cannot pair with itself.
3. At positions 2,3 the gap is 0. Advance right to 4.
4. At positions 2,4 the gap is 1. Record(2,3), answer 2. Retire both lower twos and normalize right to 5.
5. At positions 4,5 the gap is 0. Advance right to 6 and finish. There is no extra exhaustion row.

The distinct-value answer has two pairs. For index multiplicity, the two ones and two twos contribute four, and the two twos and two 3 s contribute four more. At gap 0, each equal run contributes choose-two(2)=1, so the index answer is 3. Cumulative gap<=1 count is 3+8=11. Among all 15 index pairs, the first three distances are 0 and the next eight are 1, so rank 4 returns 1.

## Actual compiled output

```text
value pairs=[ValuePair[lower=1, upper=2], ValuePair[lower=2, upper=3]]
index pairs=8
zero-gap index pairs=3
at most one=11
rank four=1
Step[left=0, right=1, lower=1, upper=1, gap=0, comparison=-1, distinctSoFar=0]
Step[left=0, right=2, lower=1, upper=2, gap=1, comparison=0, distinctSoFar=1]
Step[left=2, right=3, lower=2, upper=2, gap=0, comparison=-1, distinctSoFar=1]
Step[left=2, right=4, lower=2, upper=3, gap=1, comparison=0, distinctSoFar=2]
Step[left=4, right=5, lower=3, upper=3, gap=0, comparison=-1, distinctSoFar=2]
```

Run `mvn -pl 09-two-pointers-technique -am test` from the repository root, then `java -cp 09-two-pointers-technique/target/classes atlas.twopointers.PairDifferenceDemo`.

The trace [contract](../src/main/java/atlas/twopointers/PairDifferences.java) records a comparison result -1,0 or 1 and the distinct count after that probe. It does not expose mutable arrays. Retiring an entire run can change left by more than 1, but the cumulative skip work still visits each position at most once.

## Deliberate counterchecks

A singleton [7],gap 0 has no pair, not one. Five equal 7 s have ten index pairs but one value pair. Full-int extremes have gap 4,294,967,295, not-1. On original [3,1], the unordered absolute distance is 2, but no original i<j pair has positive directional values[j]-values[i]=2. Sorting cannot answer that changed question.

For [1,4,6],gap 2, the too-large initial gap 3 removes lower 1, not upper 4. The remaining 4,6 pair is valid. For [1,2,3],gap 1, unique pairs are(1,2),(2,3): an occurrence with value 2 participates in both value pairs. Do not globally mark a value as consumed merely because it appeared as an upper endpoint.
