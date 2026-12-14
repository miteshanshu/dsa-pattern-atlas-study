# The practice route

## 23. Merge k Sorted Lists

An array of k linked lists, each sorted, merged into one sorted list. The row's heap of fronts answers it directly, with a node instead of an interval as the front.

[The solution](../solutions/merge-k-sorted-lists-23.md)

## 352. Data Stream as Disjoint Intervals

Numbers arrive one at a time and the disjoint intervals seen so far are read back on demand. The row's absorb rule runs backwards here: instead of merging a finished list, each new number joins the runs on its left and right.

[The solution](../solutions/data-stream-as-disjoint-intervals-352.md)

## Why these two

Every interval problem in the practice index is already used by an earlier row of this chapter, so the picks carry the row's two mechanics rather than another free-time instance. 23 is the k-way merge itself, and 352 is the merge rule applied as numbers arrive. Both are free, and Employee Free Time itself is a subscription problem, so it is taught through the row's own class rather than set as practice.

![Diagram: the practice route](../diagrams/eft-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[23 k sorted lists] --> B[A heap of the k heads]
    B[A heap of the k heads] --> C[352 numbers arrive]
    C[352 numbers arrive] --> D[A sorted map of runs]
    D[A sorted map of runs] --> E[Both keep the frontier]
```

</details>
