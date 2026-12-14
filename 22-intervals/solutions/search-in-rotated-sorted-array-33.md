# 33. Search in Rotated Sorted Array

## The statement

A sorted array of distinct values that was rotated, and a target. Return its index, or -1 when it is absent.

## Hints

1. A rotated array is two sorted runs, so one of the two halves around the middle is always sorted.
2. Compare the middle with the low end to say which half that is.
3. Keep the half that can contain the target and drop the other, which keeps the search logarithmic.

## The solution

```java
    /** The index of the target, or -1 when it is not in the array. */
    public static int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[low] <= nums[mid]) {
                if (nums[low] <= target && target < nums[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if (nums[mid] < target && target <= nums[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }
```

## Why one half is always sorted

A rotation moves a prefix to the back, so the array has at most one descent. The middle sits on one side of that descent, which makes the stretch from the low end to the middle sorted or the stretch from the middle to the high end sorted, and the comparison with the low end says which.

## What it costs

The logarithm of the array per search, with no extra space, and the same number of comparisons as a plain binary search.

## The absent target

A target outside every range ends with the two ends crossed, and the search then reports -1, which is why no separate check is needed for an empty array.

![Diagram: searching a rotated array](../diagrams/wis-solution-33.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Compare the middle with the target] --> B[Which half is sorted]
    B[Which half is sorted] --> C[Is the target in that half]
    C[Is the target in that half] --> D[Keep that half only]
```

</details>
