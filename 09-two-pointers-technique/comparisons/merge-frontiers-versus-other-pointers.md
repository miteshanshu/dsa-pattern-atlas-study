# Sorted frontiers do not always mean emit the smaller key

[Chapter](../README.md) | [Repository](../../README.md)

Two monotone indices are a representation of progress, not a complete algorithm. I first ask what the answer needs and what makes a candidate final.

| Task | Why a pointer moves | Output and limits |
| --- | --- | --- |
| Full stable merge | smaller head is globally next | every occurrence emitted; fresh output linear space |
| Backward spare-tail merge | larger tail is final and write gap is safe | modifies first input; needs capacity and distinct source |
| Sorted union | smaller head is next distinct key | equal runs need deliberate skipping, not ordinary merge |
| Multiset intersection | smaller head cannot match a later larger head | equal keys consume both; duplicates follow a different count rule |
| Closed interval intersections | earlier-ending interval cannot overlap any later interval in the other list | requires internally disjoint ordered intervals |
| Maximum-score paths | smaller value advances its own path; common value joins best histories | strict increasing order, common-value switch rule |
| Pair sum | sum comparison excludes an entire candidate range | opposite ends, not two output streams |

## Stable merge versus sorting

If input is already ordered and every value must appear, merge takes linear time with at most m+n-1 head comparisons. Sorting concatenated input is a correct O((m+n) log(m+n+1)) baseline. It may be simpler for tiny inputs, but it discards the order advantage. Materializing N values still needs N writes even when key comparisons can be reduced by copying a long ordered block.

Fresh output and in-place output are not interchangeable optimizations. The first owns a new array; the second needs spare tail storage. A linear merge of two full adjacent ranges inside one array needs another ownership argument. The [pattern guide](../patterns/merge-pointer-ownership.md) keeps those contracts separate.

## Common keys as rendezvous

In [Hard 1537](../solutions/rendezvous-score-1537.md), seeing a smaller head does not mean it is globally part of the answer. It belongs to one candidate path. At a common key, both paths can arrive at the same value and choose the better prior history. Only then can their best totals be equalized. This is dynamic programming over two ordered paths, not the greedy rule of always taking the largest visible number.

With no common key, the answer is the better whole-array path, not the sum of both arrays. Duplicates within one input would destroy the unique rendezvous assumption, which is why the official strictly increasing precondition matters.

## Why interval movement compares ends

In [Medium 986](../solutions/interval-overlap-986.md), overlap is [max(starts),min(ends)] if that interval is nonempty. After processing a pair, an interval with the smaller end cannot overlap any future interval in the other internally disjoint list. Comparing starts to decide movement would not express that expiration argument. Closed endpoints allow lo==hi, including a single-point intersection.

## Median is a useful boundary

[Official problem 4](https://leetcode.com/problems/median-of-two-sorted-arrays/) explicitly asks for logarithmic time. A partial merge to the middle is a useful linear baseline and can use constant extra storage, but it does not meet that requirement. A binary partition selects an order statistic without emitting every key. Do not rename an O(m+n) baseline as the required optimized solution.

Use [the practice route](../problem-sets/merge-frontier-practice.md) to explain the finality proof before writing cursor updates. The [main note](../notes/12-merge-two-sorted-arrays.md) remains the complete merge lesson, not a declaration that later interval or DP source rows are complete.


## Diagram

![Diagram: merge-frontier-choice](../diagrams/merge-frontier-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 subgraph O["Alternative: emit all occurrences"]
 O1["Two sorted heads"] --> O2["Choose smaller<br/>Stable prefix is final"]
 end
 subgraph I["Alternative: interval overlap"]
 I1["Intersect current intervals"] --> I2["Expire earlier end"]
 end
 subgraph P["Alternative: path score"]
 P1["Accumulate separate histories"] --> P2["Join only at common key"]
 end
 O2 ~~~ I1
 I2 ~~~ P1
```

</details>
