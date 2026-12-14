# The search rule is shared, the stored work is not

[Main guide](../06-searching-algorithms/notes/04-recursive-binary-search.md)

A recursive and iterative exact-match search can use the same closed interval, midpoint and elimination decisions. Their index result then agrees for stable input. Their storage model does not. A loop overwrites two local bounds. Recursion leaves a parent frame waiting for a child result.

| Choice | Search work after its preconditions hold | Additional storage | Important limit |
|---|---|---|---|
| Linear scan | Worst-case O(m) | O(1) | Does not need sorted order |
| Iterative exact match | O(log(m+1)) | O(1) | Sorted stable random access |
| Recursive exact match | O(log(m+1)) | O(log(m+1)) stack | No assumed tail-call removal |
| Checked recursive wrapper | O(m+1) including validation | Recursive stack | Validation is not free |
| Diagnostic recursive trace | Logarithmic probes plus trace copying | Logarithmic steps and stack | Not ordinary constant-output search |

For empty input, use constant work and one empty helper call rather than applying log zero. For nonempty `m`, maximum probes are `floor(log2(m))+1`. A miss adds an empty call. Exact maxima differ from asymptotic shorthand: `ceil(log2(m))` predicts zero probes at `m=1`, which is already a counterexample.


![Diagram: The search rule is shared, the stored work is not](diagrams/recursive-binary-search-calls-probes-and-iteration.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["One sorted-range elimination rule"]
    N1["Loop overwrites local endpoints"]
    N2["Recursion leaves waiting frames"]
    N3["No array slicing in either form"]
    N4["Checked order adds linear time"]
    N5["Trace adds logarithmic stored steps"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
    N4 --> N5
```

</details>

## Recurrence and frame lifetime

Only one child is searched: `T(m) <= T(floor(m/2)) + O(1)`. This gives logarithmic search work. The active call chain has the same logarithmic depth. A binary recursion tree is not being explored, and adding two child times is incorrect. Waiting parents contribute stack memory even when all they will do afterward is return.

The Java language does not promise tail-call optimization. These bounds do not guarantee a particular machine's free stack or immunity from resource failure. The array-size-derived depth is small for ordinary Java arrays, but portable algorithm reasoning should state the required space instead of asserting all runtimes always have enough.

## Copying changes the algorithm being priced

Passing one array reference plus bounds does not copy elements. Creating left/right array slices at each level does. Along one halving path, copied lengths may sum to O(m), so the search is no longer a logarithmic-time operation once copying is included. Sorting on every call is worse and destroys the stated contract. Return an original index, not an index into an unexplained slice.

The Java Arrays API has a negative insertion-point encoding on failure, while this library always returns `-1`. Neither recursive nor iterative equality-first exact matching promises the first duplicate. Interval convention, output contract, validation cost and storage policy are separate choices.
