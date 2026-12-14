[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 480. Sliding Window Median

## The statement

A window of k values slides over an array one place at a time, and the median of every window is wanted, in order.

## Hints

1. Consecutive windows share all but one value, so rebuilding each window throws away work.
2. Two heaps hold the halves of the window, as in the row before this one, and only the values entering and leaving change.
3. A heap cannot lose a value from its middle, so a value that leaves is marked and thrown away only when it reaches a front.

## The solution

```java
/** LeetCode 480. Sliding Window Median. */
public final class Q480 {

    private Q480() {
    }

    /**
     * The median of every window of k values, as the window slides one place at a time.
     *
     * <p>The window is the reading of this row: two heaps hold its two halves, and a value that
     * leaves is recorded as delayed rather than removed from the middle of a heap, so a slide costs a
     * constant number of heap steps and one or two delayed values thrown away when they reach a
     * front. The answer holds one median per window, taken after each slide.</p>
     */
    public static double[] medianSlidingWindow(int[] nums, int k) {
        WindowMedian window = new WindowMedian();
        double[] answer = new double[nums.length - k + 1];
        for (int i = 0; i < nums.length; i++) {
            window.add(nums[i]);
            if (i >= k) {
                window.remove(nums[i - k]);
            }
            if (i >= k - 1) {
                answer[i - k + 1] = window.median();
            }
        }
        return answer;
    }
}
```

## What it costs

Each slide adds one value and marks one, and each of those is a constant number of heap steps, so a slide costs the logarithm of the window and the answer holds one median per window.

## On the official examples

- The values 1, 3, -1, -3, 5, 3, 6, 7 with a window of three answer 1, -1, -1, 3, 5 and 6, and the two windows that look equal are the ones holding -3, -1 and 5 and holding -3, 3 and 5.
- The pair 1, 2 with a window of two answers 1.5, because an even window takes the mean of its two fronts.
- The values 4, 2, 9 with a window of one answer 4, 2 and 9, because every window of one holds a single value.

## Why the window object does the work

The reading is the one the row teaches, so the problem is a wrapper around it: the window takes a value, marks a value as leaving and answers its median. Keeping the reading in one class is what makes the marked values and the true counts live in the same place, which is where the row's trap lives.

![Diagram: add, mark, tidy, balance, read](../diagrams/wm-solution-480.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Add the new value] --> B[Mark the leaving value as delayed]
  B --> C[Throw away delayed fronts]
  C --> D[Balance the two halves by their true sizes]
  D --> E[Read the median]
```

</details>

## Where to read next

- [The guide this row reuses](../../patterns/two-heaps-lazy-deletion.md)
- [Dinner Plate Stacks](dinner-plate-stacks-1172.md)
- [The row that teaches the reading](../notes/14-sliding-window-median.md)
