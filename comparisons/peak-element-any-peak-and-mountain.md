# Any local peak, a mountain peak, or the maximum

[Lesson](../06-searching-algorithms/notes/11-find-peak-element.md) · [Pattern](../patterns/binary-search-on-adjacent-comparisons.md) · [Repository](../README.md)

## Any strict local peak

![Diagram: Any local peak, a mountain peak, or the maximum](diagrams/peak-element-any-peak-and-mountain.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Need any strict local peak?"] --> N1
 N1["Unequal neighbours allow slope search"] --> N2
 N2["Need the unique mountain apex?"] --> N3
 N3["Strict rise then fall allows same core"] --> N4
 N4["Need first peak, every peak or arbitrary maximum?"] --> N5
 N5["Scan original values and neighbours"] --> N6
 N6["A local peak can be below a discarded maximum"]
```

</details>

LeetCode 162 allows multiple rises and falls, and nonadjacent equal values. It excludes adjacent equality. Endpoints count when they beat their one existing neighbour. The answer can be any valid index. The adjacent-comparison core uses an existence-and-boundary invariant and takes `O(log n)` time with `O(1)` auxiliary space.

Its slope signs can alternate. The result need not be the first peak, the highest peak, or the first downward edge. A scan is the right baseline when those extra requirements matter.

## One strict mountain peak

LeetCode 852 guarantees a strict increase followed by a strict decrease, with a peak strictly inside the array. Its upward signs are true until the peak and false afterwards. Here the adjacent comparison is also a monotone transition search. The same loop finds the unique maximum and unique peak because the mountain promise makes them the same index.

That conclusion does not transfer to general 162 input. `[1,9,1,2,3,2]` has two mountains in the everyday sense, but is not a strict mountain array in 852. The checked adapter rejects it rather than quietly solving the weaker problem.

A valid mountain can repeat a value on different slopes. `[0,2,3,2,0]` is valid. What matters is strict movement along each slope, not global uniqueness.

## Arbitrary-array maximum

A global maximum must beat every array value, not just its neighbours. Without sorted, mountain or other supplied structure, adjacent comparisons cannot safely exclude a region containing a larger value. A full scan is `O(n)` time and `O(1)` extra space. On adjacent-unequal input a maximum is a strict peak, but a strict peak need not be a maximum.

Sorting is not a substitute for peak search because it changes the neighbour relation and original indices. Even retaining old indices would not recover the original adjacency question.

## Weak peaks and plateaus

The non-strict definition asks for a value no smaller than either neighbour. Every nonempty finite array has a weak peak, including a constant array. A strict peak requires `>` and can fail to exist when adjacent values tie. MIT lecture 1 uses the weak definition. Official 162 uses the strict definition and supplies unequal neighbours to restore the guarantee.

The generic linear strict scan supports arbitrary plateaus and can return no answer. The fast strict core deliberately keeps the narrower adjacent-unequal contract. Do not silently turn an equality branch into proof of a strict result.

## Lower bound and rotated minimum

[Lower bound](../06-searching-algorithms/notes/05-lower-bound.md) locates a boundary in a monotone comparison predicate on ordered input. [Rotated minimum](../06-searching-algorithms/notes/10-find-minimum-in-rotated-array.md) maintains a minimum witness using the right-end reference. Peak search compares adjacent values and preserves boundary slopes. They share interval shrinking, not one universal proof.

## Choose the contract before the loop

Use adjacent peak search for any strict local answer with unequal neighbours. Use the same core under a strict mountain promise when the unique interior apex is requested. Use a scan for the first strict peak, all peaks, or a maximum without stronger structure. If validation must prove the input promise, count its `O(n)` pass in the total cost.
