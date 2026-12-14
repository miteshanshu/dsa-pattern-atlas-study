# Low, mid, high and the unknown-item ledger

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Actual Java output

This is stdout from [ThreeClassDemo](../src/main/java/atlas/twopointers/ThreeClassDemo.java), compiled locally with Java 17. It is not an online submission verdict. The array has two outside sentinels; only indices 1 through 6 are selected.

```text
before=[99, 2, 0, 2, 1, 1, 0, -99]
bounds=Bounds[equalStart=3, equalEnd=5, classifications=6, swapCalls=4]
after=[99, 0, 0, 1, 1, 2, 2, -99]
recheck=Bounds[equalStart=1, equalEnd=2, classifications=3, swapCalls=2]
recheck array=[0, 1, 2]
stable=[Item[key=1, label=c], Item[key=2, label=a], Item[key=2, label=b]]
unstable=[Item[key=1, label=c], Item[key=2, label=b], Item[key=2, label=a]]
```

## Six decisions, not six different positions

The selected values start [2,0,2,1,1,0], with low=mid=1 and high=6 in the physical array. The unknown length is 6. First inspect 2 at index 1. Swap with index 6, giving [0,0,2,1,1,2] inside the range; high becomes 5 and mid stays 1. The imported 0 has not been classified. Inspect it next, swap index 1 with itself, then low=mid=2. Inspect the next 0 at index 2 and self-swap again, giving low=mid=3.

Index 3 holds 2. Swap it with high 5, importing 1 and fixing another 2 at the right. Now high=4 and mid still 3. Accept that 1, then the 1 at index 4. End with low=3, mid=5 and high=4. The absolute equal interval is [3,5), not [2,4), because selected input began at physical index 1. Both outside values 99 and-99 stay unchanged.

Unknown lengths are 6,5,4,3,2,1,0. Six classifications and four swap calls occur. The two self swaps are included. The selected slice has two zeros and two twos, matching the four unequal-to-pivot occurrences. This is an operation convention, not a universal minimum-swap count or a speed benchmark.

## A minimal recheck example

On [1,2,0], accept 1 first. mid becomes 1. The 2 at mid swaps with high 2, importing 0. If mid were advanced here,0 would incorrectly enter the certified equal interval and the algorithm would stop with [1,0,2]. Correct code rechecks it, moves it to low 0 and ends [0,1,2]. The numeric position 1 was inspected twice, but it held different unknown occurrences. Each left the unknown region once.

Using mid<high instead of mid<=high is another bug. On [1,0], accepting 1 makes mid=high=1. That last cell is still unknown and must be classified. Empty selected ranges are different: high=from-1 and the loop correctly never starts.

## Reproduce and test the facts

Run `mvn -pl 09-two-pointers-technique -am clean verify` from the repository root, then `java -cp 09-two-pointers-technique/target/classes atlas.twopointers.ThreeClassDemo`. [Tests](../src/test/java/atlas/twopointers/ThreeClassRangesTest.java) compare every short category input, all selected ranges and several pivots with independent group counts and sorted multisets. Separate full-int tests preserve prefix/suffix sentinels and include absent pivots. They do not infer correctness merely because the first item is low.

Return to [the pattern proof](../patterns/range-four-region-classification.md) before changing pointer movement. The [tagged output](flag-tagged-stability.md) explains why the two key 2 records reverse under the same legal partition.

![Diagram: flag unknown ledger](../diagrams/flag-unknown-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Range values 2,0,2,1,1,0<br/>unknown length 6"] --> B["High swap imports 0<br/>unknown 5; mid stays"]
 B --> C["Classify both 0s<br/>unknown lengths 4 then 3"]
 C --> D["High swap imports 1<br/>unknown 2; mid stays"]
 D --> E["Accept both 1s<br/>unknown lengths 1 then 0"]
 E --> F["0,0,1,1,2,2<br/>six classifications; four swap calls"]
```

</details>

[Editable diagram](../diagrams/flag-unknown-ledger.mmd) | [SVG](../diagrams/flag-unknown-ledger.svg)
