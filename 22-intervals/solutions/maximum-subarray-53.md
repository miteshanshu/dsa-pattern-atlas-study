# 53. Maximum Subarray

## The statement

An integer array, and the largest sum of a non-empty contiguous stretch of it.

## Hints

1. Every stretch ends somewhere, so ask for the best sum ending at each position.
2. The best sum ending here is the value alone or the previous best plus the value, whichever is larger.
3. The answer is the largest of those, and the array may be all negative.

## The solution

```java
    /** The largest sum of a non-empty contiguous stretch. */
    public static int maxSubArray(int[] nums) {
        int best = nums[0];
        int endingHere = nums[0];
        for (int i = 1; i < nums.length; i++) {
            endingHere = Math.max(nums[i], endingHere + nums[i]);
            best = Math.max(best, endingHere);
```

## Why the running reading is right

A stretch ending at a position either starts there or continues the best stretch ending at the position before. Since only the best continuation can help, keeping one value per position is enough, and the answer is the largest of them.

## What it costs

One pass over the array and constant extra space.

## On the official examples

The array -2, 1, -3, 4, -1, 2, 1, -5, 4 answers 6, from the stretch 4, -1, 2, 1. The single value 1 answers 1.

## Where to read next

- [Practice](../problem-sets/cnc-practice.md)
- [The lesson](../notes/11-maximum-concurrent-events.md)

![Diagram: Maximum Subarray](../diagrams/cnc-solution-53.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Best sum ending here] --> B[Value alone or the previous plus it]
    B[Value alone or the previous plus it] --> C[Track the best seen]
    C[Track the best seen] --> D[Report the best]
```

</details>
