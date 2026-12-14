# Endpoints, insertion boundaries and duplicate expansion

[Main note](../06-searching-algorithms/notes/07-first-and-last-occurrence.md) · [Repository](../README.md)

These methods answer related questions, but they do not return the same kind of position. Keep that difference visible before comparing code.


![Diagram: Endpoints, insertion boundaries and duplicate expansion](diagrams/first-last-endpoints-boundaries-and-expansion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Which result does the task require?"] --> B["Any matching index: ordinary search"]
 B --> C["Two endpoints: saved equality searches"]
 C --> D["Equal interval: lower and upper boundaries"]
 D --> E["Every index: include output length cost"]
 E --> F["Unsorted original positions: scan"]
 F --> G["Unsorted sorted-positions query: count or sort"]
```

</details>

## Direct endpoint search

Save an equal candidate and continue left or right. Absence is minus one. A successful first or last index always identifies a selected element. Both searches take logarithmic time without scanning the duplicate block. The proof tracks a saved match plus possible improvements.

## Two insertion boundaries

Let lower be the first position with value at least target. Let after be the first position with value greater than target. On sorted input, exactly the equal elements occupy [lower, after). The equal count is after-lower, including zero. To produce inclusive endpoints, first establish lower < to and values [lower]==target. Then return lower and after-1. If that equality test fails, return absence.

When target is absent between two values, lower and after can be the same interior position. When absent above every value, both can equal to. Neither case permits reading values [to]. Comparing directly with greater-than is safer than incrementing target to reuse lower bound. Increment can wrap at the numeric maximum.

## One hit followed by expansion

An ordinary binary search can return any duplicate. Walking through equal neighbors recovers the run in O(log(m+1)+k) time when k copies are touched. With all values equal, k is m, so the algorithm is linear. That is fine if every index must be emitted anyway, but unnecessary for two endpoints or a count. It does not meet official 34's logarithmic endpoint requirement.

Java Arrays.binarySearch explicitly does not guarantee which equal element is found. Its missing-key negative encoding describes an insertion point, not a first-duplicate policy. Use the documented contract instead of relying on a particular midpoint implementation.

## Unsorted input changes the task

For original first and last positions in unsorted input, a scan is a direct solution. Sorting destroys that position meaning. In 2089, the desired positions are explicitly those after sorting, so a cloned sorted array is correct. For just one target, counting values smaller than target and values equal to it yields the same output interval without sorting. That takes O(n+k) time and O(1) working counters besides the output. It is preferable to O(n log n+k) sorting for that narrower task.

Sortedness checking itself costs O(m). A checked wrapper honestly includes that cost; the ordinary judge solution relies on the problem's sortedness guarantee. Repeated queries can amortize sorting only if the task permits the reordered index space and the cost is stated. None of these choices makes binary search valid on arbitrary unsorted values.

For revision, say which index space is requested, whether all duplicates must be emitted, what absence means and who guarantees sortedness. Those answers choose the method more reliably than the phrase binary search alone.
