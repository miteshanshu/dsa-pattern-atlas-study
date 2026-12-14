# 88. Merge Sorted Array

## The statement

Two integer arrays sorted in non-decreasing order, and counts m and n. Merge the second into the first in place, where the first has room for both.

## Hints

1. Writing from the front overwrites values still to be read.
2. The largest value still unplaced is at one of the two ends.
3. Fill from the back, taking the larger end each time, and stop when the second array is placed.

## The solution

```java
    /** Merges nums2 into the first m places of nums1, which has room for all of it. */
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int write = m + n - 1;
        int left = m - 1;
        int right = n - 1;
        while (right >= 0) {
            if (left >= 0 && nums1[left] > nums2[right]) {
                nums1[write--] = nums1[left--];
```

## Why filling from the back is safe

The largest value still unplaced has to be the last value of the first array's first m places or the last value of the second array. Writing it at the back of the room can only overwrite a place that is already past every value still to be read, so nothing unread is lost.

## What it costs

One pass over the two arrays together, with no extra space.

## On the official examples

The first array 1, 2, 3 with room for three more and the second 2, 5, 6 answer 1, 2, 2, 3, 5, 6. The first array 1 on its own with an empty second array answers 1.

## Where to read next

- [Practice](../problem-sets/plt-practice.md)
- [The lesson](../notes/08-minimum-platforms.md)

![Diagram: Merge Sorted Array](../diagrams/plt-solution-88.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Point at both ends] --> B[Take the larger value]
    B[Take the larger value] --> C[Write it at the back]
    C[Write it at the back] --> D[Stop when the second is placed]
```

</details>
