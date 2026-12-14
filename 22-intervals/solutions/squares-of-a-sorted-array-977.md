# 977. Squares of a Sorted Array

## The statement

A sorted array of integers, and the squares of its values in ascending order.

## Hints

1. Squaring loses the order, because a large negative becomes a large positive.
2. The largest square is at one of the two ends.
3. Fill the answer from the back, taking the larger square each time.

## The solution

```java
    /** The squares of a sorted array, in ascending order. */
    public static int[] sortedSquares(int[] nums) {
        int[] out = new int[nums.length];
        int left = 0;
        int right = nums.length - 1;
        for (int write = nums.length - 1; write >= 0; write--) {
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];
            if (leftSquare > rightSquare) {
                out[write] = leftSquare;
                left++;
```

## Why the ends hold the largest square

The values are sorted, so the one with the largest absolute value is at one of the two ends. Its square is therefore the largest square, and writing it at the back of the answer leaves the same question about the remaining stretch.

## What it costs

One pass over the array and one answer array of the same length.

## On the official examples

The array -4, -1, 0, 3, 10 answers 0, 1, 9, 16, 100. The array -7, -3, 2, 3, 11 answers 4, 9, 9, 49, 121.

## Where to read next

- [Practice](../problem-sets/plt-practice.md)
- [The lesson](../notes/08-minimum-platforms.md)

![Diagram: Squares of a Sorted Array](../diagrams/plt-solution-977.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Point at both ends] --> B[Compare the two squares]
    B[Compare the two squares] --> C[Write the larger at the back]
    C[Write the larger at the back] --> D[Move that end inward]
```

</details>
