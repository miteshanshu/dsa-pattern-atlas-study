# The practice route

Two problems carry this row. The first keeps the duplicates and drops the rotation. The second keeps the sorted array and changes the test from a comparison with a value to a comparison with a position.

## 34. Find First and Last Position of Element in Sorted Array

The statement gives a sorted array that may hold repeats and a target, and asks for the first and last index of the target, or two minus ones when it is absent.

This is the duplicate problem without the seam. Nothing has to be discovered about which half is sorted, so the midpoint comparison is enough and the direction is always known. The work is done twice, once keeping the earliest match and once the latest, which is why the answer is a pair rather than a position.

The interesting part is that the repeats make the answer a range, which is exactly the thing the row's own search throws away: 81 only says whether the target is there.

## 540. Single Element in a Sorted Array

The statement gives a sorted array where every value appears twice except one, and asks for that value.

Nothing here is rotated and nothing is searched for by value. The test is the parity of the positions: before the single value the pairs start on even positions, and after it they start on odd ones. Keeping the midpoint on an even position and comparing it with the next value tells which side the single value is on, and the interval halves.

So the pair walks the same halving with three different proofs behind the discard: the row finds a seam, 34 removes it, and 540 replaces it with position parity.

## What the two problems are not

Neither repeats a pick already in the atlas. The rotated search itself, 81, is already covered with 33 in the searching chapter, and the rotation minimum with 153 and 154, so this row takes the two problems that carry the duplicate and parity ideas without repeating those pages.

Both are free, and both statements, examples and constraints were read from their official records before either page was written. No online verdict is claimed for either.

![Diagram: the practice route](../diagrams/rs-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The row's search] --> B[34 where the value sits]
    A --> C[540 which value is alone]
    B --> D[Two boundary searches]
    C --> E[Pairs tell the side]
    D --> F[Same array, three questions]
    E --> F
```

</details>

## Where to read next

- [34. Find First and Last Position](../solutions/find-first-and-last-position-of-element-in-sorted-array-34.md)
- [540. Single Element in a Sorted Array](../solutions/single-element-in-a-sorted-array-540.md)
- [The row itself](../notes/18-search-rotated-sorted-array-with-duplicates.md)
- [Chapter 23](../README.md)
