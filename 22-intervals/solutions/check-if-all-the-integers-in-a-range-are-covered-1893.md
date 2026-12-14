# 1893. Check if All the Integers in a Range Are Covered

## The statement

Ranges of integers and a question range. Return whether every value from the question's left to its right lies inside at least one of the ranges.

## Hints

1. Clip each range to the question, because anything outside it cannot help.
2. Mark where a clipped range starts and one past where it ends.
3. Walk the question range with a running total; a position with no coverage fails.

## The solution

```java
    /** Whether every value from left to right is inside at least one of the ranges. */
    public static boolean isCovered(int[][] ranges, int left, int right) {
        int[] marks = new int[right + 2];
        for (int[] range : ranges) {
            int start = Math.max(range[0], left);
            int end = Math.min(range[1], right);
            if (start <= end) {
                marks[start] += 1;
                marks[end + 1] -= 1;
            }
        }
        int running = 0;
        for (int day = left; day <= right; day++) {
            running += marks[day];
            if (running <= 0) {
                return false;
            }
        }
        return true;
    }
```

## Why the marks are enough

A clipped range covers a contiguous stretch of the question, so it is exactly a range update by one. The running total at a position is how many ranges cover it, and a zero anywhere means the answer is false.

## What it costs

One step per range to write its two marks, then one step per value in the question, so the ranges plus the question's length, whatever the ranges' lengths are.

## The clipping

A range that ends before the question starts, or begins after it ends, contributes nothing, and the clip is what keeps the marks array the size of the question rather than the size of the largest range.

![Diagram: coverage of a range](../diagrams/bk-solution-1893.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Clip each range to the question] --> B[Mark the start and past the end]
    B[Mark the start and past the end] --> C[Walk the question range]
    C[Walk the question range] --> D[Any zero means uncovered]
```

</details>
