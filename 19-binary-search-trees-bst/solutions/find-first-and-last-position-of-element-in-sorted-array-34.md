[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 34. Find First and Last Position of Element in Sorted Array

## The statement

Given a sorted array and a target, return the first and last positions of the target, or minus one and minus one when it is not there.

## Hints

1. The first position not below the target is the floor boundary, and it is the first occurrence when the value is there.
2. The first position above the target is the ceiling boundary, and one before it is the last occurrence.
3. When the first boundary holds a different value, the target is absent and both positions are minus one.

## The solution

```java
public final class Q34 {

    private Q34() {
    }

    /**
     * The first and the last position of a value, which are its floor and its ceiling in the array.
     *
     * <p>Two descents answer it. The first finds the first position whose value is not below the
     * target, which is the floor boundary, and the second finds the first position above it, whose
     * predecessor is the last occurrence.</p>
     */
    public static int[] searchRange(int[] nums, int target) {
        int first = lowerBound(nums, target);
        if (first == nums.length || nums[first] != target) {
            return new int[] {-1, -1};
        }
        return new int[] {first, upperBound(nums, target) - 1};
    }

    /** The first index whose value is not below the target, or the length when there is none. */
    static int lowerBound(int[] nums, int target) {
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

    /** The first index whose value is above the target, or the length when there is none. */
    static int upperBound(int[] nums, int target) {
        int low = 0;
        int high = nums.length;
        while (low < high) {
            int middle = low + (high - low) / 2;
            if (nums[middle] <= target) {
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

Two halvings of the array, each logarithmic in its length, so the time is logarithmic and the space is constant.

## On the official examples

- In `[5, 7, 7, 8, 8, 10]` the target eight occupies positions three and four.
- The target six is absent, so the answer is minus one and minus one, and so is the answer for an empty array.

## What to watch

- Searching for the value once and then walking outwards, which costs the length of the run in the worst case.
- Using the ceiling boundary as the first position, which is one past the last occurrence.
- Forgetting the absence check, which returns the boundary of a neighbouring value.

![Diagram: two boundaries](../diagrams/fc-solution-34.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Halve to the first value not below] --> B[Check that value is the target]
  B --> C[Halve to the first value above]
  C --> D[One before it is the last position]
```

</details>

## Where to read next

[35](search-insert-position-35.md) asks for the same boundary without the second one.
