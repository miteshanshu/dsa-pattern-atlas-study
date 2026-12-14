# The practice route

## 215. Kth Largest Element in an Array

An unsorted array and a rank. A min heap held at size k keeps the k largest values seen so far, so its root is the answer once the array has been read.

[The solution](../solutions/kth-largest-element-in-an-array-215.md)

## 1046. Last Stone Weight

Stones with weights, and the two heaviest smashed together each round until at most one is left. A max heap gives the two heaviest in two reads, and the difference goes back in.

[The solution](../solutions/last-stone-weight-1046.md)

## Why these two

Every obvious heap-greedy pick in the practice index is already used by an earlier row, so the picks carry the row's heap mechanics in both directions. 215 is a min heap held at a fixed size, which is the row's structure with a bound instead of a day, and 1046 is the same repeated best-first choice with the order reversed. Both are free and both are new to the atlas.

![Diagram: the practice route](../diagrams/mev-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[215 heap held at size k] --> B[The root is the answer]
    B[The root is the answer] --> C[1046 max heap smashes two]
    C[1046 max heap smashes two] --> D[The difference goes back]
```

</details>
