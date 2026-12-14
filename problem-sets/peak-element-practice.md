# Practise adjacent-comparison peak search

[Lesson](../06-searching-algorithms/notes/11-find-peak-element.md) · [Solutions](../solutions/peak-element-162-and-852.md) · [Repository](../README.md)

## Medium: 162 Find Peak Element

![Diagram: Practise adjacent-comparison peak search](diagrams/peak-element-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 N0["162 Medium: any strict local peak"] --> N1
 N1["Trace multiple peaks and endpoint answers"] --> N2
 N2["Check peak membership, not one fixed index"] --> N3
 N3["852 Medium: unique mountain apex"] --> N4
 N4["Trace both strictly ordered slopes"] --> N5
 N5["Compare result with the known apex"] --> N6
 N6["Keep validation separate from logarithmic core"]
```

</details>

[Official problem](https://leetcode.com/problems/find-peak-element/). Free, Medium, verified from the current official statement and native metadata. Return any strict peak index in a nonempty array with unequal adjacent values. Values cover the full Java int range; length is at most 1000. Missing neighbours are conceptually negative infinity. Required time is `O(log n)`.

This is the direct Binary Search on Adjacent Comparisons practice. Several peaks may exist and their heights do not matter. A linear scan is a useful correctness oracle, but does not meet the required worst-case time.

Hint 1: Compare one midpoint with its next neighbour. Which side has an uphill entrance?

Hint 2: Keep an inclusive interval with an uphill left boundary and downhill right boundary. A singleton interval then certifies the result.

Hint 3: While `low<high`, a rise moves `low` to `mid+1`; a fall moves `high` to `mid`. Explain why equality is absent and why `mid+1` exists.

## Medium: 852 Peak Index in a Mountain Array

[Official problem](https://leetcode.com/problems/peak-index-in-a-mountain-array/). Free, Medium, verified from the current official statement and native metadata. Length is 3 through 100000 and values 0 through 1000000. A strict mountain is guaranteed, so the peak is interior and unique. Required time is `O(log n)`.

The adjacent-comparison loop is the same, but the reasoning has an extra property: upward slopes now form one true-to-false boundary. This is the right place to compare an existence-based search with a monotone slope search.

Hint 1: An interior midpoint on the rising slope is before the unique peak.

Hint 2: A midpoint on the falling slope can itself be the peak, so keep it.

Hint 3: Do not add a full mountain-validation scan to the submitted method if you are claiming the required logarithmic complexity. The official input already supplies that guarantee. Keep validation in a separate local checked adapter.

## Difficulty and scope

No Easy or Hard problem is added just to fill a heading. These two Medium problems isolate the source technique and its stronger mountain variant. Finding every peak, a peak in two dimensions, or a peak through a restricted access interface needs extra analysis and is not silently counted by this lesson.

The separate solution page contains original Java submission files, the local checked adapters and the reason their complexities differ. A successful local run is not an online judge acceptance claim.
