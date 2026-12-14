# 26. Remove Duplicates from Sorted Array

## The statement

A sorted array, compacted in place so that each value appears once, with the number of values kept returned.

## Hints

1. The array is sorted, so equal values sit together.
2. Keep a write pointer behind a read pointer.
3. Write only when the value read differs from the last value written.

## The solution

```java
    /** Keeps one copy of each value in place and returns how many places are used. */
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
```

## Why the write pointer is safe

The write pointer never passes the read pointer, so it only ever overwrites a position whose value has already been read. The kept values stay in order because they are written in the order they are read.

## What it costs

One pass over the array and constant extra space.

## On the official examples

The array 1, 1, 2 keeps two values, 1 and 2. The array 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 keeps five, 0 through 4.

## Where to read next

- [Practice](../problem-sets/uni-practice.md)
- [The lesson](../notes/10-interval-union-length.md)

![Diagram: Remove Duplicates from Sorted Array](../diagrams/uni-solution-26.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Read pointer walks the array] --> B[Compare with the last written]
    B[Compare with the last written] --> C[Write only a new value]
    C[Write only a new value] --> D[Return the write count]
```

</details>
