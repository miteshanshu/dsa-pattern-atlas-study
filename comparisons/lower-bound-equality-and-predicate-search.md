# Choose the requested result before choosing endpoint updates

[Main guide](../06-searching-algorithms/notes/05-lower-bound.md)

Equality search and lower bound both exploit order. They stop for different reasons. An equal midpoint fulfils an any-match contract. Lower bound must still rule out earlier qualifying positions. The same array and midpoint formula do not make those two algorithms interchangeable.


![Diagram: Choose the requested result before choosing endpoint updates](diagrams/lower-bound-equality-and-predicate-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Any equality match may return immediately"]
 N1["Lower bound keeps equality as true"]
 N2["Upper bound treats equality as false"]
 N3["No qualifying element returns to"]
 N4["Boundary below to? Now equality can be checked"]
 N5["Choose result contract before endpoint updates"]
 N0 --> N1
 N1 --> N2
 N2 --> N3
 N3 --> N4
 N4 --> N5
```

</details>

## Result contracts

| Request | Result meaning | Equality at middle |
|---|---|---|
| Any matching index | A position holding target, or absence | May return immediately |
| Lower bound | First selected value at least target, or to | Keep searching left |
| Upper bound | First selected value strictly greater, or to | Is false for strict test |

For `[2,2,2]` and target two, an equality search may return one. Lower bound returns zero. Upper bound returns three. For an absent target, lower and upper coordinates agree because no equal block separates them. A lower boundary alone does not say the target exists. Check the coordinate is below to and then compare its value.

## Java library result is not a duplicate boundary

The Java 17 Arrays API says multiple equal values do not guarantee which matching index is found. A negative result encodes an insertion point only when the key is absent. Decoding that result cannot recover the first duplicate when the result was a nonnegative arbitrary match. Do not call the API repeatedly and scan duplicates while still claiming logarithmic worst-case first-occurrence work.

[Python bisect_left](https://docs.python.org/3/library/bisect.html) explicitly partitions less-than from greater-or-equal. [Go sort.Search](https://pkg.go.dev/sort) exposes the first-true predicate contract directly. These are useful comparisons of specifications, not permission to assume every similarly named library function behaves alike.

## Preconditions and cost

A stable sorted random-access array gives constant-time comparisons and logarithmic boundary probes. A callback may need a simulation, remote call or scan. State its cost separately. The recursive version retains logarithmic frames; the iterative version does not. Trace storage is also logarithmic, while checked sortedness costs linear work. None of these methods physically inserts into an array.

A sorted order is sufficient for `a[i] >= target`, but not necessary for every possible monotonic predicate. Conversely, an arbitrary predicate over a sorted array can still be nonmonotonic. `a[i] == target` may become true and later false. The proof is about the boolean relation being searched, not only the container's label.

## Repeated queries and product boundaries

For Successful Pairs, sort a private copy of potions once. Each positive spell gets its own false-to-true product predicate. Boundary b leaves m minus b successful potions, including duplicate potion occurrences. Do not deduplicate them. Preserve original spell order when writing counts. Cast before multiplying so the product can exceed signed-int capacity safely under the official limits.

Let S(m) be the selected primitive sort's time and A(m) its temporary storage. This implementation takes `O(S(m) + n log(m+1) + n + m)` time, stores the m-element clone and n-element result, and also uses A(m). With the documented Java 17 primitive sort behaviour, the usual bound is `O(m log m + n log(m+1) + n + m)`. Keeping the sort term explicit avoids attributing an unverified storage guarantee to every runtime. The clone alone already requires O(m) extra storage, independently of the binary-search loop.

## When another approach is better

A scan handles unsorted one-off first-position queries without inventing an order. A sort may pay off for many queries, but it changes positions unless original indices travel with values. Two sorted query lists may support a single monotonic sweep after sorting, at the cost of ordering and restoring queries. A linked list does not provide free midpoint indexing. Choose from the full workload and result contract.

Only Lower Bound is reviewed by this row. The later Upper Bound, First and Last Occurrence and Search Insert Position rows still need their own complete teaching. Their names here establish relationships, not completed coverage. [Practice](../problem-sets/lower-bound-practice.md) checks actual domains before applying the shared idea.
