# The practice route

## 354. Russian Doll Envelopes

Envelopes with a width and a height, and the largest number that can be nested. Sorting by width up and height down turns the question into a longest strictly increasing run of heights, which patience sorting finds with one binary search per envelope.

[The solution](../solutions/russian-doll-envelopes-354.md)

## 33. Search in Rotated Sorted Array

A sorted array that was rotated, and a target to find. One comparison of the middle with the ends says which half is still sorted, and the target's range decides which half to keep.

[The solution](../solutions/search-in-rotated-sorted-array-33.md)

## Why these two

Every weighted-scheduling problem in the practice index is already used by an earlier row, so the picks carry the row's two halves rather than another weighted instance. 354 is the sort with a binary search inside the loop, which is the shape of the row's own recurrence, and 33 is the binary search mechanics on their own. Both are free and both are new to the atlas.

![Diagram: the practice route](../diagrams/wis-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[354 sort and patience] --> B[Longest increasing heights]
    B[Longest increasing heights] --> C[33 rotated search]
    C[33 rotated search] --> D[Which half is sorted]
```

</details>
