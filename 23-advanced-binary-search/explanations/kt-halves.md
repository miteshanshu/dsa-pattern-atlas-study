# The cut that decides the other cut

## One choice, written twice

The lower part of the merged order has to hold exactly k elements. A cut of i from the first array therefore forces the second to give k minus i, so the pair of cuts is a single number with a second name. The walk searches that one number.

This is the difference between this row and a search over positions. A position search chooses an index and reads what is there; this walk chooses a split of two arrays and reads the four values that touch it, then moves the split.

## Why the shorter array is searched

The searched cut runs from zero to the length of the shorter array. Every cut in that range leaves a second cut that exists, because the second array is at least as long: taking k minus i elements from it needs k minus i to sit between zero and its length, and the shorter array's length is what keeps i small enough for that.

Searching the longer array instead would allow cuts where the shorter array is asked for more than it holds, and those candidates would have to be refused one by one. The method therefore swaps the arrays when the first is longer, once, before the walk begins.

## Why one test decides

The cut is right when the largest value of the lower part is at most the smallest value of the upper part. Written on both arrays, that is two comparisons: the last taken from the first at most the first left of the second, and the last taken from the second at most the first left of the first.

The two failures cannot both happen. If the first comparison fails, the lower value of the first array is above the upper value of the second, so too few elements are taken from the first array and the cut moves right; the second failing moves it left. A single walk therefore reaches the answer, and there is no state where both directions are open.

## The answer

Once the cut is right, the lower part holds exactly k elements and all of them are at most everything in the upper part. The largest of the lower part is the k-th value, which is the larger of the two lower values.

![Diagram: the cut that decides the other cut](../diagrams/kt-halves.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[One cut is chosen] --> B[k minus that cut]
    B --> C[Lower part holds k]
    C --> D[Each cut stays inside]
    D --> E[So one choice is free]
```

</details>

## Where to read next

- [Kth element of two sorted arrays](../notes/15-kth-element-of-two-sorted-arrays.md)
- [Where the cut can start and stop](../explanations/kt-bounds.md)
- [The practice route](../problem-sets/kt-practice.md)
- [Chapter 23](../README.md)
