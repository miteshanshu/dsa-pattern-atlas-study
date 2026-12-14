# Sorted target positions without sorting the input

[Linear search](../06-searching-algorithms/notes/01-linear-search.md) · [Practice](../problem-sets/linear-search-practice.md) · [Repository](../README.md)

The words "after sorting" change this question. In `[1, 2, 5, 2, 3]`, target `2` occurs at original indices `[1, 3]`. After sorting, the array is `[1, 2, 2, 3, 5]` and the required indices are `[1, 2]`. Returning the original positions is not almost correct. It answers a different question.

## Start with a copied sort

Clone the input, sort the clone, then scan every position for equality. This is direct and preserves the caller. The copied array makes the new coordinate system explicit. [sortedTargetIndicesBySorting](../06-searching-algorithms/src/main/java/atlas/searching/LinearSearch.java) is the tested baseline. It costs `O(n log n + n + k)` time and `O(n+k)` allocated memory for the clone and list construction. No constant-space claim is made for a library sort or copied output.

## Remove unnecessary order

I only need to know where the equal block begins and how long it is. Count `less`, the number of input values smaller than the target, and `equal`, the number equal to it. Every smaller value must appear before every target in sorted order. Every larger value must appear after. The target block therefore starts at `less` and ends just before `less + equal`.

For the example, start `(less, equal) = (0, 0)`. Reading `1` gives `(1, 0)`. Reading `2` gives `(1, 1)`. Reading `5` changes nothing. The next `2` gives `(1, 2)`. Reading `3` changes nothing. Emit indices `1` and `2`.

![Diagram: Sequential search reasoning](diagrams/linear-search-sorted-ranks.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Original: 1, 2, 5, 2, 3"] --> B["Target 2: less = 1; equal = 2"]
 B --> C["Sorted groups"]
 C --> D["Smaller group: 1 item; index 0"]
 D --> E["Equal group: 2 items; indices 1 and 2"]
 E --> F["Larger group: 2 items; indices 3 and 4"]
 F --> G["Emit 1, 2; input stays unchanged"]
```

</details>

The proof does not require the input to contain only positive values, and it does not subtract values to compare them. The generic method accepts all `int`s. The official problem has narrower bounds, checked by the wrapper. The sum of the two counters is at most `n`, because each value contributes to at most one of them.

## Empty and repeated values

If `equal == 0`, the output loop has no iterations even when `less` is positive. For `[2, 2, 2]` and target `2`, `less = 0`, `equal = 3` and output is `[0, 1, 2]`. For `[-5, 9]` and target `9`, the output is `[1]`. For an empty generic input, both counters remain zero and the result is empty. The official adapter rejects empty input because its published constraints begin at one.

## The exact implemented source

The main [Sequential Traversal guide](../patterns/sequential-traversal-search.md) embeds the compiled library. The [standalone target adapter](../06-searching-algorithms/judge/linear-target-indices/Solution.java) has the official `targetIndices(int[] nums, int target)` method. It uses counters followed by an increasing index loop, so output order meets the problem contract.

Counting costs `Theta(n+k+1)` including fixed overhead and `k` emitted positions. `k <= n`, so the usual nonempty-input bound is `Theta(n)`. Counter state is constant. The returned immutable list and its temporary construction use `O(k)` space. This optimisation avoids sorting; it does not turn a full unsorted scan into a sublinear query.

A count of equal values alone is insufficient. `[1, 2, 5]` and `[2, 5, 9]` each have one `2`, but its sorted index is `1` in the first array and `0` in the second. I also need the number of smaller values. A count of smaller values alone cannot determine how many indices to emit.

## Check the coordinate system

The [rank comparison](../comparisons/linear-search-scan-sort-and-index.md) contrasts original positions, sorted positions and repeated membership queries. If a problem requires original positions, this derivation is not applicable unless an explicit mapping back is maintained. If it explicitly requires `O(log n)` lookup in already sorted data, this scan is a baseline and does not satisfy that requirement.
