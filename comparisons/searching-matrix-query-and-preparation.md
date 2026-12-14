# Choose the order contract, then account for preparation

[Lesson](../06-searching-algorithms/notes/13-search-in-2d-matrix.md) | [Repository](../README.md)

![Diagram: Choose the order contract, then account for preparation](diagrams/searching-matrix-query-and-preparation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Borrowed view\nO(m) shape preflight\nO(1) wrapper storage\nCaller keeps rows and values stable"]
 B["Checked owned snapshot\nO(m + mn) copy and order validation\nO(m + mn) owned storage\nLater caller mutations cannot affect it"]
 C["Plain queries keep constant state\nTeaching traces store every probe\nDo not hide preparation or trace cost"]
 A ~~~ B
 B ~~~ C
```

</details>

The shortest loop is not always the cheapest complete operation. A logarithmic query can sit behind a full matrix copy. A constant-space search can return a trace that stores every probe. I separate what happens once from what happens for each query.

## Which order permits which elimination?

- No sorted order. Full scan, worst-case mn cell reads.
- Rows nondecreasing only. Binary search each row, O(m log(n+1)) reads.
- Columns nondecreasing only. Binary search each column, O(n log(m+1)) reads.
- Both axes nondecreasing. Staircase, O(m+n) reads.
- Entire row-major sequence nondecreasing. Virtual binary search, O(log(mn+1)) reads.

A stronger promise may permit a faster query, but I cannot infer it from a few sample values. The matrix `[[1,4,7],[2,5,8]]` separates the last two rows of this table. The [flat pattern](../patterns/searching-matrix-flat-interval.md) and [corner pattern](../patterns/searching-matrix-corner-candidates.md) each prove their own elimination.

## Borrowed data versus owned snapshot

`view` validates every row reference/length once, costs O(m), stores one wrapper and borrows the original cells. A query then uses its own dimension/read bound. Replacing a caller row later can invalidate the view's captured width, even if all old row values had been sorted. Concurrent mutation is outside the contract.

`checkedSnapshot` copies every row and verifies the selected order. It costs O(m+mn) time and owned space, not just O(mn) when n can be 0. The returned Matrix exposes no setter or backing rows. Once construction finishes on stable input, later changes to the source do not affect it. A snapshot therefore supports repeated queries with a durable order promise. The snapshot constructor itself is not an atomic concurrent-copy primitive.

An abstract Matrix can generate cells without allocating them. Query costs count O(1) gets and assume stable dimensions/values. Long offset products support up to two int dimension lengths without overflowing. This is an index-arithmetic test model, not a claim that a Java heap can allocate the maximum rectangle.

## Aspect ratio changes the useful comparison

For a 1 by 100000 row and an absent target smaller than the minimum, top-right staircase reads all 100000 cells while ordinary binary search needs at most 17 probes. On a square, staircase often gives the simpler side-length bound under only row/column order. Compare m+nwith mlog(n+1) and nlog(m+1), then consider constants and the actual query workload. Do not present staircase as universally optimal for skinny rectangles.

A one-time order check is sensible if input is reused and ownership keeps it valid. A one-off official 74 solution should rely on the supplied statement promise; scanning all cells to check order would lose its required logarithmic time. Both choices can be correct under different API contracts.

## Plain queries and teaching traces

The library's `flattened` and `staircase` methods keep constant state. Their trace variants collect immutable probe lists. Flat traces use O(log(mn+1)) storage and corner traces O(m+n). The same comparisons are performed; only observation storage changes. Returned coordinates do not promise first duplicates. If the client requires the first row-major duplicate, that must be a separately designed boundary query.

Read the [probe ledger](../worked-examples/searching-matrix-probe-ledger.md), [verified practice](../problem-sets/searching-matrix-contract-practice.md) and unchanged earlier [matrix order comparison](matrix-search-order-contracts.md). This guide does not replace earlier teaching or claim completion of later source rows.
