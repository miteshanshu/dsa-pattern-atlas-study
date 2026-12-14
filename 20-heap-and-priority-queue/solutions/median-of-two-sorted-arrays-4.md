[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 4. Median of Two Sorted Arrays

## The statement

Two sorted arrays are given, and the median of the whole of them is wanted: the middle value when the total count is odd, and the mean of the two middle values when it is even.

## Hints

1. The median is a place in the merged order, so the merge only has to reach that place and not the end.
2. Two cursors at the fronts of the arrays are enough: the smaller front is the next value of the merged order.
3. The two values around the middle are all that has to be kept, so no merged array is needed at all.

## The solution

```java
/** LeetCode 4. Median of Two Sorted Arrays. */
public final class Q4 {

    private Q4() {
    }

    /**
     * The median of two sorted arrays, found by walking their fronts.
     *
     * <p>The median is the middle value of the merged order, so the merge only has to reach that
     * place: two cursors walk the fronts of the arrays, the smaller front is taken, and the two
     * values around the middle are kept rather than the whole merged array. An even total takes the
     * mean of the two middle values.</p>
     */
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int total = nums1.length + nums2.length;
        int wanted = total / 2;
        int i = 0;
        int j = 0;
        int previous = 0;
        int current = 0;
        for (int taken = 0; taken <= wanted; taken++) {
            previous = current;
            if (i < nums1.length && (j >= nums2.length || nums1[i] <= nums2[j])) {
                current = nums1[i++];
            } else {
                current = nums2[j++];
            }
        }
        if (total % 2 == 1) {
            return current;
        }
        return (previous + current) / 2.0;
    }
}
```

## What it costs

The walk stops at the middle, so the work is half the total count and the space is four indexes. That is the honest baseline of this row: two arrays need no heap, because one comparison already settles which front comes next.

## On the official examples

- The arrays 1, 3 and 2 have three values in all, so the median is the second of the merged order, which is 2.
- The arrays 1, 2 and 3, 4 have four values, so the median is the mean of the second and third, which is 2.5.
- An empty first array with the single value 1 has one value in all, so the median is 1, and the walk simply takes from the array that still has values.

## Why the middle is enough

Nothing after the middle place can change the median, so the walk never has to reach the end. That is the same reason the kth rows of this chapter stop after k places, and it is why the merge here costs half the count rather than the whole of it.

![Diagram: walk to the middle of the merged order](../diagrams/ma-solution-4.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Two sorted arrays] --> B[Walk both fronts]
  B --> C[Take the smaller front]
  C --> D[Keep the two values around the middle]
  D --> E[An even total takes their mean]
```

</details>

## Where to read next

- [The guide this row reuses](../../07-sorting-algorithms/patterns/one-head-per-source.md)
- [K-th Smallest Prime Fraction](k-th-smallest-prime-fraction-786.md)
- [The row that teaches the reading](../notes/12-merge-k-sorted-arrays.md)
