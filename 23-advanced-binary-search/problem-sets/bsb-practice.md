# The practice route

![Diagram: the two practice routes](../diagrams/bsb-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2529 counts both signs"] --> B["Zero belongs to neither count"]
 B --> C["275 reads the boundary from the top"]
 C --> D["Both answer with one walk"]
```

</details>

## 2529. Maximum Count of Positive Integer and Negative Integer

A sorted array of integers, and the larger of how many entries are negative and how many are positive. Zero belongs to neither count. The array is small enough for a scan, which is what makes the walk worth practising rather than necessary: the answer is two boundaries, the first entry that is not negative and the first entry that is positive, and the counts fall out of where they are.

Official examples answer 3, 3 and 4. The third is the case with no negatives at all, where the first not-negative entry is the first entry and the first positive entry is also the first entry.

## 275. H-Index II

Citations sorted in non-decreasing order, and the largest h with at least h papers cited at least h times. Paper i has the number of papers from i to the end, so the test at index i is whether its citation count reaches that number. The predicate is monotone because the citation counts never fall while the number of papers from the index never rises, which is exactly what the boundary search needs.

Official examples answer 3 and 2. The problem asks for logarithmic time, so the scan from the top is the reading to check against, not the answer to write.

## Why these two

The first is the pair of comparisons in its plainest form: two strictnesses on the same array, with zero sitting between them. The second reads the same boundary from the other side, because the answer is the array length minus the first index that passes, and its predicate depends on the index as well as the value. Between them the row shows the boundary read from both ends and a test that is not a simple comparison.

## Where to read next

- [2529](../solutions/maximum-count-of-positive-integer-and-negative-integer-2529.md)
- [275](../solutions/h-index-ii-275.md)
- [First true and last false](../notes/02-first-true-last-false.md)
- [Chapter 23](../README.md)
