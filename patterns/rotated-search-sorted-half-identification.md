# Use endpoints to identify the surviving order

[Searching chapter](../06-searching-algorithms/README.md) · [Repository](../README.md)

Sorted Half Identification is the second exact mapping for this source row. A rotated strictly increasing array consists of an upper-value run followed by a lower-value run, unless no visible rotation occurred. The original sorted positions are not the physical positions returned by search.

Take the active closed interval and its midpoint. At least one half contains no descending seam. With distinct keys, low value no greater than mid value certifies the left half. If the seam were inside that left half, its first value would belong to the upper run and its last value to the lower run, reversing that comparison. If low value is greater than mid value, the left side crosses the seam and the right side cannot also cross it. It is sorted.

## Ordered does not mean chosen

Identifying the sorted half is only the first decision. I still need to compare the target with that half's value endpoints. A sorted left half `[low,mid]` allows a target in `[values[low],values[mid])` after midpoint equality fails. Only then do I keep left. If the target does not fit, I discard left. The right half uses the opposite open midpoint boundary.

For `[4,5,6,7,0,1,2]` and target 0, left is sorted at the first probe, but it is not the chosen side. Its values are too large. At the second probe `[0,1,2]`, left is sorted again and target 0 does fit there. The same identification can therefore lead to opposite pointer updates on consecutive probes.

## Template implementation

This exact private decision core is compiled inside `RotatedSearch`. Its optional `Step` list is diagnostic output. `distinct` calls it with null to keep constant extra space. `inspect` supplies a list and returns an immutable copy. The full class and record definitions are in the main note.

```java
private static int search(int[] values, int target, List<Step> steps) {
        Objects.requireNonNull(values, "values");
        int low = 0, high = values.length - 1;
        while (low <= high) {
            int oldLow = low, oldHigh = high;
            int mid = low + (high - low) / 2;
            if (values[mid] == target) {
                if (steps != null) steps.add(new Step(low, high, mid, values[mid], "found", low, high));
                return mid;
            }
            String decision;
            if (values[low] <= values[mid]) {
                if (values[low] <= target && target < values[mid]) {
                    high = mid - 1;
                    decision = "left sorted, keep left";
                } else {
                    low = mid + 1;
                    decision = "left sorted, discard left";
                }
            } else {
                if (values[mid] < target && target <= values[high]) {
                    low = mid + 1;
                    decision = "right sorted, keep right";
                } else {
                    high = mid - 1;
                    decision = "right sorted, discard right";
                }
            }
            if (steps != null) steps.add(new Step(oldLow, oldHigh, mid, values[mid], decision, low, high));
        }
        return -1;
    }
```

## A small counterexample matters

For `[1,0,1,1,1]`, equal low and mid values do not certify the distinct proof. Mid and high are also 1. A seam can be hidden among those equals. If mid is not the target, dropping equal endpoints is safe, but it does not discard half the interval. Duplicate-aware membership may need linear work. Returning any matching physical index is a weaker contract than returning the first occurrence.

The compiled library separates these methods. `distinct` assumes the premise for logarithmic work. `checkedDistinct` verifies it in linear time. `withDuplicates` handles the weaker ordering premise and returns any match. `checkedDuplicates` adds the structural scan. All methods are read-only. Empty generic inputs return absence, whereas the official practice wrappers require a nonempty input.

## Boundary checks

A one-element left half is sorted, including when low equals mid. This explains the non-strict endpoint comparison. Midpoint equality must be tested before using exclusive target bounds. Once equality fails, moving beyond mid guarantees progress on one- and two-element intervals.

The circular validator checks the wrap edge as well as ordinary neighbors. `[2,1,3]` is not a valid rotation of an increasing sequence even though it has only one internal drop. The closing 3-to 2 edge exposes another. For strict validation equal circular neighbors are also invalid, except that a singleton is valid by definition.

Practice identifying the half and then deciding whether to keep it as two separate sentences. If either sentence depends on a premise not supplied by the caller, use a checked method or reject that claim. Passing examples cannot replace the premise.

![Diagram: Use endpoints to identify the surviving order](diagrams/rotated-search-sorted-half-identification.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["Distinct rotation has at most one seam"] --> N1
 N1["Low value no greater than mid value"] --> N2
 N2["Left half is ordered, not always chosen"] --> N3
 N3["Otherwise the right half is ordered"] --> N4
 N4["Use its endpoint range to choose"] --> N5
 N5["Equal low mid high needs separate tie handling"]
```

</details>

## Related teaching

[Main note](../06-searching-algorithms/notes/09-search-in-rotated-sorted-array.md) · [Modified search](rotated-search-modified-binary-search.md) · [Worked trace](../worked-examples/rotated-search-present-missing-and-ties.md) · [Comparison](../comparisons/rotated-search-scan-pivot-and-duplicates.md) · [Practice](../problem-sets/rotated-search-practice.md) · [Solutions](../solutions/rotated-search-33-and-81.md)
