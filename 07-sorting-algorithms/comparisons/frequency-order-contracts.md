# Frequency order is a contract, not one comparator

[Main note](../notes/10-sort-by-frequency.md) | [Chapter](../README.md)

![Diagram: Separate alternatives, no stage arrows between algorithms](../diagrams/frequency-order-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Independent choices: pick one"]
 space
 B["Direct recounting<br/>Small quadratic reference"]
 space
 C["Sort frozen distinct groups<br/>Expected n plus u log u"]
 space
 D["Frequency buckets<br/>Tie ordering still required"]
 space
 E["Top-k heap<br/>Select only requested groups"]
 space
 F["Dynamic frequency stack<br/>Immutable level and recency"]
```

</details>

## Choose the output before the container

A map answers how many copies each key has. It does not answer which group goes first or which tied key wins. For the same data, increasing frequency, decreasing frequency, ascending values, descending values and first occurrence can all give different valid outputs under different requests.

The library supports six combinations: two frequency directions times three tie policies. It always groups equal keys. First-appearance grouping is not a stable permutation of all equal-frequency occurrences. If a task wants original occurrence order under ties, sort original positions with a frequency-only comparator and preserve those positions, rather than pretending grouped keys retain every interleaving.

## Direct recounting and insertion

Useful for a tiny independent reference and for exposing where repeated work happens. Count each new key by another full scan and insertion-sort groups. Worst-case O(n²) time, O(u) groups and O(n) output. It needs no hashing assumption, but does not scale.

## Sort every occurrence

After one count pass, box the n values and sort by count and a tie key. Expected O(n+n log n) time and O(n+u) auxiliary storage including boxed/sort structures, plus output if separate. This can be short, but repeatedly compares identical keys. A frequency-only comparator does not necessarily group tied distinct values unless a separate key tie is supplied. A stable object sort can preserve input occurrence order, which may be the intended contract instead of grouping.

## Sort distinct frozen groups

This lesson's default. Expected O(n+u log u) time, O(u) auxiliary live summary/sort memory, O(n) output. It is especially useful when n is large but u is small. Freeze count and first index before sorting. Value comparisons use Integer.compare. It supports arbitrary signed keys without allocating a range-sized array.

## Frequency buckets

Counts are integers in 1..n, so allocate buckets indexed by frequency and place groups there. Counting and scanning frequency positions take expected O(n+u). The tie policy still matters. Appending in first-appearance order can retain that group policy if counting retained order explicitly. Numeric ties require sorting each bucket or another ordered-domain strategy, with worst-case O(u log u) extra work. An array of n empty buckets can cost much more memory than u groups. This is different from distributing numeric values into ordered ranges in [bucket sort](../notes/09-bucket-sort.md).

## A heap for top k

Once counts are frozen, a size-k heap can select top k distinct keys in O(u log k) time after expected O(n) counting, with O(u+k) summary/heap space. Ordering those selected results may need another O(k log k) sort. Returning only k groups differs from expanding all n occurrences. k=0 and k>u need an explicit API policy, not an accidental queue behavior.

## Dynamic frequency plus recency

[Maximum Frequency Stack](../solutions/frequency-stack-895.md) changes counts after every push/pop. A one-time static ordering is no longer enough. Store immutable push occurrences ranked by count reached at push time and unique sequence time. The top valid occurrence for a value has its current count; buried older occurrences represent lower levels and become useful when newer levels are popped. This is not lazy stale-entry deletion, and those older records are not arbitrary obsolete snapshots.

A mutable comparator reading the live map does not repair a heap when counts change. Rebuilding everything after each operation works but repeats linear work. A frequency-to-stack design can reduce operations further, but is a different specialized structure, not evidence that an ordinary heap auto-updates.

## Revision questions

Which algorithm matches all output versus top k? Does the tie rule demand grouping, stable occurrences or arbitrary order? Is count fixed while sorting? Is the key universe bounded? Can ties fill one bucket? State those answers before choosing a container.
