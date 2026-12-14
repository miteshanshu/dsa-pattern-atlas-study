[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 35. Search Insert Position

## The statement

Given a sorted array of distinct values and a target, return the index where the target belongs, which is its index when it is present.

## Hints

1. Every value before the answer is smaller than the target and every value from the answer on is not smaller.
2. That is the first position not below the target, which is the ceiling of the target in the array.
3. Halve the range until the two ends meet, and the meeting point is the answer.

## The solution

```java
public final class Q35 {

    private Q35() {
    }

    /**
     * The index where the target belongs, which is the first position not below it.
     *
     * <p>That position is the ceiling of the target in the array: every value before it is
     * smaller, every value from it on is not smaller, and the index itself is the answer whether
     * the value is present or not.</p>
     */
    public static int searchInsert(int[] nums, int target) {
        int low = 0;
        int high = nums.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (nums[middle] < target) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }
}
```

## What it costs

One halving of the array, logarithmic in its length, with constant space.

## On the official examples

- In `[1, 3, 5, 6]` the target five is at position two.
- The target two belongs at position one, and the target seven belongs at position four, one past the last value.

## What to watch

- Returning the position of the last smaller value instead of the first not smaller one, which is one short.
- Stopping the halving when the ends cross rather than when they meet, which can lose the position.
- Treating an empty array as an error instead of answering zero.

![Diagram: the first position not below](../diagrams/fc-solution-35.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Halve the range] --> B[Middle below the target: go right]
  B --> C[Middle not below: keep it as the answer]
  C --> D[The ends meet at the position]
```

</details>

## Where to read next

[34](find-first-and-last-position-of-element-in-sorted-array-34.md) adds the second boundary to the same question.
