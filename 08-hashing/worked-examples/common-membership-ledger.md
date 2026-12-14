# Common membership ledger

[Hashing](../README.md) | [Repository](../../README.md)

## One concrete execution

The [demo](../src/main/java/atlas/hashing/CommonElementsDemo.java) uses first=[9,4,7,9,1] and second=[9,4,2,4]. The second array is shorter, so it supplies lookup membership. Duplicate 4 collapses during insertion. The first array controls the scan and therefore the hash answer's order.

![Diagram: common membership ledger](../diagrams/common-membership-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Shorter input 9,4,2,4<br/>remaining 9,4,2"] --> B["Scan 9:success<br/>out 9; remaining 4,2"]
 B --> C["Scan 4:success<br/>out 9,4; remaining 2"]
 C --> D["Scan 7:absent<br/>unchanged"]
 D --> E["Scan 9:already consumed<br/>unchanged"]
 E --> F["Scan 1:absent<br/>final 9,4"]
```

</details>

[Editable source](../diagrams/common-membership-ledger.mmd).

| Step | Scanned value | Was eligible? | Remaining set | Answer |
| --- | --- | --- | --- | --- |
| start | none | not applicable | 9,4,2 | empty |
| 1 | 9 | yes | 4,2 | 9 |
| 2 | 4 | yes | 2 | 9,4 |
| 3 | 7 | no, absent initially | 2 | 9,4 |
| 4 | 9 | no, consumed earlier | 2 | 9,4 |
| 5 | 1 | no, absent initially | 2 | 9,4 |

The order used to display the set is explanatory only. HashSet does not promise that iteration order. The output order comes from the array scan, not from these displayed braces. The unmatched 2 remains in the local set and never appears in the answer.

## Actual compiled output

```text
[9, 4]
[9, 4]
[4, 9]
```

The first line is nested scanning, the second hash removal and the third sorted copies. The first two happen to agree for these inputs. They need not agree for every pair because the hash method may choose a different scan side. On first=[2,1], second=[1,2], equal lengths mean it stores first and scans second. Hash output is [1,2]; nested output is [2,1].

## What a different update would do

Using contains without removing would emit 9 twice. Using a second emitted set would fix that, with another membership structure. Sorting the original arrays would obtain increasing order but violate the read-only contract. Using a count map would answer the multiset question instead if it decremented one occurrence per emission.

On A=[4,4,4] and B=[4,4], unique output remains [4]. On disjoint inputs every removal fails. On an empty stored input no removal can succeed. On integer extremes no arithmetic is needed to decide membership; the sorted-copy comparison uses relational operators rather than an overflowing difference.

## Validation and cost model

Independent nested membership and TreeSet result checks cover 24641 array pairs, including every pair over alphabet{-1,0,1} through length 4 and 10000 random pairs. Tests verify uniqueness, exact promised output order, input preservation and detached arrays. Additional explicit cases include both integer extremes. These are local checks, not online verdicts.

The baseline takes O(nm+nk+n), hash expected O(n+m), and sorted copies O(n log n+m log m+n+m). Output is O(k); hash lookup is O(min(n, m)); sorted copies are O(n+m). Explain why duplicate 4 in the stored side does not create two chances, and why repeated 9 in the scanned side does not produce two results. Return to [the invariant](../patterns/consume-common-membership.md), [order comparison](../comparisons/intersection-order-and-capacity.md) and [practice route](../problem-sets/common-elements-practice.md).
