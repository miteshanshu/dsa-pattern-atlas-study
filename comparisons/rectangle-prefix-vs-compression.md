# Rectangle prefix queries versus compressed-band search

[Arrays](../04-arrays/README.md) | [Main lesson](../04-arrays/notes/30-2d-subarray-problems.md) | [Root](../README.md)

## Same sums, different questions

A prefix table and compression both reuse addition over a matrix. They remove different repeated work. A prefix table makes a specified rectangle cheap to evaluate. Compression makes an entire family of rectangles share one smaller search. I choose from the required output, not from the presence of a matrix in the input.

**Direct cell scan.** No setup or table. O(area) per query and O(1) extra state. Its cost is repeated addition across overlapping queries.

**Row prefixes.** O(RC) setup and O(height) per query. Horizontal addition is reused, but every queried row is still visited.

**2D prefix table.** O(RC) setup and owned table, then O(1) per query. Data is static and the candidate count does not change.

**Prefix table with four boundary loops.** `O(R^2*C^2)` target-count search after preprocessing. It removes each candidate's area scan but still enumerates every rectangle.

**Shorter-axis compression with frequencies.** Expected `O(s^2*l)` search and O(l) live working state. It removes both remaining endpoint loops by selecting the correct 1D solver, under the stated map assumptions.

Here s=min(R, C) and l=max(R, C). The prefix table's precise padded size is `(R+1)(C+1)`, so empty-dimension validation/allocation costs are not hidden. Compression's expected bound assumes dispersed fixed-width key hashes. A cautious collision-degenerate bound is `O(s^2*l^2)`. Live auxiliary state does not bound total allocation before collection.

## Conditions and strengths

Prefix queries accept signed cells and do not need sorted rows. They work when the same fixed values will answer many requested rectangles. The owned table costs memory but makes each later query independent of area. 304 Range Sum Query 2D Immutable is this shape of problem.

Compression also accepts signed cells, but its benefit depends on a 1D solver better than enumerating both remaining boundaries. Target counting uses frequencies. Maximum sum uses a nonempty maximum-interval solver. A longest-length objective needs earliest boundaries. 1074 is a count problem, so replacing its map with one minimum prefix would lose valid answers.

A full prefix table is not required by the compressed count implementation. The band is updated incrementally. That saves owned O(RC) prefix storage at the cost of rebuilding band states across boundary pairs. If many unrelated sum queries are also required, the full table can still be useful for that separate workload.

## Independent selection choices

![Diagram: rectangle objective choice](diagrams/rectangle-objective-choice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A["A few specified regions: direct scan"]
  B["Many static sum queries: 2D prefix"]
  C["All target rectangles: compressed bands and frequencies"]
  D["Maximum rectangle: compressed bands and nonempty max solver"]
  E["Updates between queries: reassess the static design"]
  A ~~~ B
  B ~~~ C
  C ~~~ D
  D ~~~ E
```

</details>

Editable [source](diagrams/rectangle-objective-choice.mmd). These are vertically stacked independent choices. The invisible links only control layout; they are not algorithm steps.

For `[[2,-1,3],[0,4,-2]]`, one sum over the right block can simply scan four cells. Ten thousand requested sums over the same matrix justify preprocessing. Asking how many rectangles total zero is different again, because their coordinates are not supplied. The [trace](../worked-examples/rectangle-boundaries-and-bands.md) shows why compression with occurrence counts fits that objective.

## Where a similar technique fails

A sum-based sliding window needs a monotone relation between extension and validity. Signed values break that relation. In [2,-3,2], adding -3 reduces the sum. Neither a matrix nor a prefix table repairs that precondition. The official 1074 statement allows negatives; its rendered hint mentioning a largest-sum sliding window is not the specification used here.

A binary search over rectangle size also needs a proved monotone predicate. Arbitrary negative cells and arbitrary rectangle shapes do not supply one. A sorted-matrix membership algorithm answers another question entirely. Frequent updates make a static prefix table stale; dynamic structures need their own implementation and validation, not a name dropped as if this row completed them.

## Arithmetic and ownership tradeoffs

Direct scanning may avoid allocating a table, but still needs a sufficiently wide sum. An in-place prefix table changes the original cells and cannot necessarily fit its totals in int. Our table instead owns long totals. Compression reads input only. Both chosen implementations check arithmetic and reject malformed shapes.

A long return is not permission to wrap intermediate values. The query's strip differences and construction totals are checked. The count skips an unrepresentable lookup difference because no long map key can match it, while actual cumulative values remain checked. These choices are explicit contracts, not different mathematical definitions of a rectangle.

## Practice and decision recap

[Medium 304](https://leetcode.com/problems/range-sum-query-2d-immutable/) asks for constant-time specified sums. [Hard 1074](https://leetcode.com/problems/number-of-submatrices-that-sum-to-target/) asks for every matching nonempty rectangle. The [practice guide](../problem-sets/rectangle-sums-and-target-counts.md) supplies increasing hints and separate original adapters. No Easy problem is invented to fill a category.

First state whether coordinates are given. Then count candidates and identify repeated addition. If only addition repeats, precompute prefixes. If one fixed boundary pair creates a solvable interval problem, consider compression. State cell signs, update policy, bound conventions, sum range, ownership and the inner solver's invariant before coding. Read [2D Prefix Sum](../patterns/2d-prefix-sum.md) and [Row Compression](../patterns/row-compression.md) for their full templates.
