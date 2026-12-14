# Choose the inequality from the answer you need

[Main note](../06-searching-algorithms/notes/06-upper-bound.md) · [Repository](../README.md)

All three searches discard ordered regions, but their answer promises differ. A loop can return a correct exact match and an incorrect upper bound at the same time. Choose the output before the branch condition.


![Diagram: Choose the inequality from the answer you need](diagrams/upper-bound-lower-bound-and-exact-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose required output before search"] --> B["Any equal index: exact search"]
 B --> C["First at least target: lower bound"]
 C --> D["First greater than target: upper bound"]
 D --> E["Upper rejects equality instead of retaining it"]
 E --> F["No qualifying element returns end"]
 F --> G["Check result before reading an element"]
```

</details>

## One array, different contracts

For `[1,3,3,3,8]` and target three, exact search may return one, two or three. Lower returns one, the first value at least three. Upper returns four, the first value greater than three. With absent target four, exact search reports absence while both boundaries are four.

| Output | Required position | Equality |
| --- | --- | --- |
| Any occurrence | Some equal index or absence | May return immediately. |
| Lower bound | First value at least target, or end | Keep middle as candidate. |
| Upper bound | First value greater than target, or end | Discard middle with prefix. |

Both boundary implementations use half-open unknown intervals. Sharing a scaffold does not make their source rows interchangeable.

## Counts and absence

Upper minus from counts values at most target. Lower minus from counts values below target. Upper minus lower counts equals. The equal interval can be empty. Upper minus one is only a predecessor at most target, not proof of equality.

Insertion after equals uses upper. Insertion before equals uses lower. On a distinct sorted array the two are equal when target is absent; when target exists they differ by one. Search Insert Position remains a later independently unfinished source row.

## Java library difference

Java 17 Arrays.binarySearch requires sorted input and does not guarantee which duplicate match it returns. Its negative result encodes an insertion point only when the key is absent. This absent-key behavior does not turn a found equal index into upper bound. Walking right from a found duplicate may take linear time on an all-equal array.

Use the [direct library](../06-searching-algorithms/src/main/java/atlas/searching/UpperBound.java) when the boundary itself is required. Do not depend on a particular JDK's current duplicate midpoint choice.

## Validation and ordering

Fast search trusts nondecreasing selected input, while still checking null and range shape. Checked search rejects inversions inside the selected range in linear time. Inversions outside it do not matter. A target-specific partition is mathematically sufficient, but the public API's simpler contract remains sorted range.

Descending order needs another predicate. Silently sorting changes positions and turns search into mutation. If sorting belongs to a problem adapter, make the copy choice and preprocessing cost explicit.

## Choose by whole-task cost

Iterative search uses logarithmic comparisons and constant space; recursion adds logarithmic stack. Scanning can be simpler for a single unsorted query. Repeated queries can justify a sorted copy. Distance-value search includes `O(q log q + p log(q+1))` work plus copied storage, not just one logarithmic label for the whole problem.

Use the [worked trace](../worked-examples/upper-bound-equal-block-and-sentinel.md), then [practice](../problem-sets/upper-bound-practice.md). Explain which side equality belongs to before writing an update. Without that answer, the contract is still undecided.
