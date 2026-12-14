# Solution: Points That Intersect With Cars (2848)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 2848](../diagrams/imos-solution-2848.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["+1 at each start"] --> B
 B["-1 one past each end"] --> C
 C["Running sum over 1..maxEnd"] --> D
 D["Count points above zero"]
```

</details>

## Problem and contract

[Problem 2848](https://leetcode.com/problems/points-that-intersect-with-cars/) gives cars as inclusive ranges `[start, end]` on a number line and asks for the number of integer points covered by any part of a car. Official examples: `[[3, 6], [1, 5], [4, 7]]` gives `7`, and `[[1, 3], [5, 8]]` gives `7`. Official constraints: `1 <= nums.length <= 100`, `nums[i].length == 2`, `1 <= start <= end <= 100`.

## Approach

Each car is a range, so it writes two marks: `+1` at its start and `-1` one past its end. One running sum over the points from `1` to the largest end gives the number of cars covering each point, and the answer counts the points above zero. The marks array has the largest end plus two cells so the farthest stop mark has a home. The limits are small enough for painting to pass too; this solution uses the sweep because it is the shape the next two problems need.

## Native code

```java
/** Standalone solution: count integer points covered by at least one car, from one Imos sweep over the line. */
public final class PointsIntersectCars {
    public int numberOfPoints(int[][] nums) {
        int maxEnd = 0;
        for (int[] car : nums) maxEnd = Math.max(maxEnd, car[1]);
        int[] diff = new int[maxEnd + 2];
        for (int[] car : nums) {
            diff[car[0]]++;
            diff[car[1] + 1]--;
        }
        int points = 0, run = 0;
        for (int i = 1; i <= maxEnd; i++) {
            run += diff[i];
            if (run > 0) points++;
        }
        return points;
    }
}
```

## Complexity

O(n + m) time for n cars and an axis of m points, and O(m) space for the marks.

## What was tested

The official examples above, a full-limit input of one hundred cars over the whole line, and 2000 random inputs against a direct point-marking oracle in the module tests, plus 30000 random cases from a separate harness.

## Mistakes to avoid

- Decrementing at `end` instead of `end + 1`: the last point of every car would drop out.
- Sizing the marks to `maxEnd + 1`: a car ending at the largest point then writes outside the array.
- Counting from zero: the points start at `1`, and position `0` carries no car.
