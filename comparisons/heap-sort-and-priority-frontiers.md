# Heap Sort and Priority Frontiers

![Diagram: heap-sort-frontiers](../07-sorting-algorithms/diagrams/heap-sort-frontiers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Alternative output requirements"] --- B["Full order, constant workspace: heap sort"]
 B --- C["Dynamic current extremum: priority queue"]
 C --- D["One batch rank: bounded heap or selection"]
 D --- E["Stable full ordering: merge sort"]
```

</details>

A heap stores partial order so an extremum is cheap. Heap sort consumes that partial order to produce a full order. A priority queue keeps it alive across updates. Sorting once, maintaining a heap and repeatedly rescanning are different choices.

## Choose by the operations

Heap sort uses O(1) extra workspace, worst-case O(n log n) time and changes the input. It is not stable. Merge sort offers stable ordering with the usual O(n) merge buffer. This repository's quick sort gives expected O(n log n) time under random pivots and O(log n) stack through smaller-side recursion, but still has quadratic worst-case time.

For dynamic extrema, a binary heap offers O(1) peek and O(log n) worst-case repair for insert/poll. An array-backed queue can have an O(n) resizing insertion even though the geometric-growth amortized bound is O(log n). It owns O(n) storage. Sorting after every arrival is usually unnecessary work. An unsorted list gives cheap insertion but O(n) extremum removal. A sorted list shifts values on insertion but makes an end removal cheap.

## Selection is not full sorting

For kth-largest with duplicates, keep a min heap of at most k values. Its root is the smallest retained value, exactly the threshold for admission. Time O(n log(k+1)), space O(k), and original input preserved. Constructing a full max heap then polling k times costs O(n+klog n) with an input-mutating implementation. Quickselect is another batch choice, with expected linear time and different mutation/worst-case tradeoffs; the later source row remains unfinished.

## Failure of the wrong shortcut

Heap-array traversal is not sorted. `[7,3,4,1,2]` is a valid max heap even though 3 precedes 4. A max heap root cannot answer a median query. A heap also does not prove a greedy choice: IPO requires nonnegative independent profits and monotone eligibility. Negative returns, project dependencies or consumed capital can invalidate the exchange proof.

All-equal input exposes a loose complexity slogan. This early-stop sink gives linear work on equal values, although its worst-case bound remains n log n. Stability is a separate property: swapping equal-key records to the suffix can reverse them.

## Recognition checks and practice

Ask whether all values exist now, whether updates arrive later, whether input mutation is allowed, whether stable equal records matter, how many ranks will be requested and how much storage is allowed. [1046](../solutions/stone-reduction-1046.md) needs a dynamic max frontier. [215](../solutions/bounded-selection-215.md) needs a bounded min frontier. [502](../solutions/capital-frontier-502.md) combines sorted eligibility with a max frontier. None needs a full heap sort as its best solution.

Read [construction](../patterns/bottom-up-heap-construction.md), [extraction](../patterns/shrinking-root-extraction.md), [merge sort](../07-sorting-algorithms/notes/04-merge-sort.md) and [quick sort](../07-sorting-algorithms/notes/05-quick-sort.md). Reproduce the [boundary ledger](../worked-examples/heap-boundary-ledger.md) before choosing a pattern by its name alone.

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)
