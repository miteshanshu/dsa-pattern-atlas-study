# Choose sorting, a heap or selection

[Sorting chapter](../07-sorting-algorithms/README.md) | [Repository root](../README.md)

## Match the output and the input model

All three approaches can answer kth-largest questions, but they leave different information behind. I start by checking whether the data is a fixed array or a stream, whether the caller needs sorted output and whether later rank queries will reuse the same values. A faster-looking bound is not useful when the method violates that contract.

Read [Quickselect](../07-sorting-algorithms/notes/15-quickselect.md), [heap sort](../07-sorting-algorithms/notes/06-heap-sort.md) and [merge sort](../07-sorting-algorithms/notes/04-merge-sort.md). The old heap-based [215 adapter](../07-sorting-algorithms/src/main/java/atlas/sorting/adapters/boundedselection/Solution.java) remains unchanged. The new [quickselect class](../07-sorting-algorithms/native/quick-rank-215/Solution.java) is an alternative, not its next processing stage.

![Diagram: rank-alternatives](../07-sorting-algorithms/diagrams/rank-alternatives.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Alternative methods, not stages"]
 space
 B["Full sort: reusable complete order<br/>O n log n, useful for many ranks"]
 space
 C["Bounded heap: online top k<br/>O n log k, retains k values"]
 space
 D["Quickselect: fixed mutable array<br/>Expected linear, quadratic worst case"]
```

</details>

## Full order, kept boundary or one rank

Sorting is the direct baseline. Copy, sort and read `sorted[n-k]`. It costs O(n log(n+1)) time, with copy/storage depending on the chosen sorting implementation. An O(n) preserving clone is explicit. It is attractive when many ranks will be queried, ordered output is required or predictable library behavior matters more than avoiding extra order.

A min-heap of at most k values retains the k largest seen so far. When a new value beats the smallest retained one, replace the root. Its O(n log(k+1)) time and O(k) auxiliary storage work online. The stream need not be retained. The heap contents are not a sorted list. Producing the retained values in order adds work.

Randomized three-way quickselect partitions a fixed random-access array until index `n-k` lies in an equal band. It has expected O(n) time, O(n²) worst-case time and O(1) local state in the iterative mutating version. Preserving the caller's array adds O(n). It cannot accept an unbounded stream without keeping and revisiting data. The deterministic groups-of-five library method changes the worst-case bound to O(n), with O(log n) recursion space and extra pivot work.

## One example with different useful results

For `[3, 2, 1, 5, 6, 4]` and k = 2, sorting produces `[1, 2, 3, 4, 5, 6]` and returns index 4. A size-two min-heap ends with values 5 and 6 and returns 5. Quickselect places a valid boundary value 5 at index 4 but need not sort either side. All answer the scalar question. Only sorting has also prepared every other rank for constant-time reads.

If the caller instead requests exactly two nearest points, partition on squared distance and return two whole records. Do not sort a separate distance array and lose the point payload. If it requests the most frequent values, build counts first; selecting the largest raw values solves the wrong problem. The [practice set](../07-sorting-algorithms/problem-sets/quickselect-practice.md) makes those key changes explicit.

## Where the comparisons go wrong

Randomization does not remove the quadratic worst case. A median-of-three heuristic is not the groups-of-five guarantee. Top-k distinct is not top-k positions. Returning all records tied with a threshold can violate an exact-k requirement. Repeated quickselect calls on a preserved copy can cost more than sorting once for a large collection of rank queries.

Before choosing, ask what may mutate, what must be retained, what order is required and what worst-case guarantee the setting needs. Use the full runnable [library](../07-sorting-algorithms/src/main/java/atlas/sorting/RankSelection.java) and the unchanged heap adapter to compare real outputs, not only names and asymptotic labels.
