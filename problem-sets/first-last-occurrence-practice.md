# Practice both endpoint direction and index meaning

[Main note](../06-searching-algorithms/notes/07-first-and-last-occurrence.md) · [Repository](../README.md)

Official statements, difficulty, free access and Java signatures were checked on 24 November 2026. No personal solve history or online acceptance is claimed. These two problems have separate original [solutions](../solutions/first-last-34-and-2089.md).


![Diagram: Practice both endpoint direction and index meaning](diagrams/first-last-occurrence-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Easy 2089: input may be unsorted"] --> B["Output positions belong to sorted order"]
 B --> C["Count smaller and equal, or sort a clone"]
 C --> D["Medium 34: input already nondecreasing"]
 D --> E["Need first and last in logarithmic time"]
 E --> F["Save equality and keep searching"]
 F --> G["All-equal input rejects linear expansion"]
```

</details>

## Easy: 2089. Find Target Indices After Sorting Array

[Official problem](https://leetcode.com/problems/find-target-indices-after-sorting-array/). Java returns `List<Integer> targetIndices(int[] nums, int target)`. Length is 1 through 100, and values and target are 1 through 100.

The array is not promised sorted. Returned positions belong to its sorted version, not the original positions. This makes a cloned sort plus equal-run boundaries a valid practice use of the pattern. It is not the fastest single-query approach.

Hint 1: write the sorted example and mark the equal run. Hint 2: its start is the number of values smaller than target. Hint 3: its length is the number of equal values. Compare that linear-count method with cloned sorting plus two binary boundaries. Include the O(k) cost of emitting k indices.

For [1,2,5,2,3] and target two, the sorted positions are [1,2]. Original equal positions [1,3] would answer a different question. The other official examples use targets three and five and return [3] and [4].

## Medium: 34. Find First and Last Position of Element in Sorted Array

[Official problem](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/). Java returns `int[] searchRange(int[] nums, int target)`. Input length can be zero through 100000. Values and target lie between minus one billion and one billion. Input is nondecreasing and the required search time is logarithmic.

Hint 1: a matching middle proves only presence. Hint 2: save it, then keep searching left for first or right for last. Hint 3: two insertion boundaries also work, but check presence before converting to inclusive endpoints. Do not expand through the duplicate run if the worst-case logarithmic bound matters.

Official examples are [5,7,7,8,8,10] with target eight returning [3,4], the same array with target six returning [-1, -1], and empty input with target zero returning [-1, -1]. All-equal maximum length is the counterexample to a hidden linear expansion.

## Scope and honest difficulty

These are a real Easy and Medium progression. No Hard label is invented. Earlier rows also referenced 34, but that does not complete this source row automatically. This checkpoint supplies the equality-aware direct search, proof, trace, template and independent validation for 06.07 itself. Later rows stay unfinished.
