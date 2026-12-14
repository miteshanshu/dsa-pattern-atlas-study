[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 630. Course Schedule III

## The statement

Given courses, each with a length and a last day, return the most courses that can be finished, one at a time, starting on day one.

## Hints

1. A course that ends later can always wait, so the courses have to be considered in the order of their last day.
2. Keeping a running total of the lengths chosen says whether the current last day is met.
3. A max heap of the chosen lengths lets the longest course be dropped when the total passes the last day, which keeps the same number of courses in less time.

## The solution

```java
import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 630. Course Schedule III. */
public final class Q630 {

    private Q630() {
    }

    /**
     * The most courses that can be finished by their last day.
     *
     * <p>Taking the courses in the order of their last day is the only order that can be right,
     * because a course that ends later can always wait. A max heap keeps the lengths of the courses
     * already chosen, and whenever the running total passes the current last day the longest course
     * is dropped, which leaves the same number of courses finished in less time.</p>
     */
    public static int scheduleCourse(int[][] courses) {
        Arrays.sort(courses, (x, y) -> Integer.compare(x[1], y[1]));
        PriorityQueue<Integer> chosen = new PriorityQueue<>((x, y) -> Integer.compare(y, x));
        int total = 0;
        for (int[] course : courses) {
            total += course[0];
            chosen.add(course[0]);
            if (total > course[1]) {
                total -= chosen.poll();
            }
        }
        return chosen.size();
    }
}
```

## What it costs

One sort of the courses and at most one heap step per course, so the work is the count times the logarithm of the count and the space is the number of courses chosen.

## On the official examples

- The four courses 100 by 200, 200 by 1300, 1000 by 1250 and 2000 by 3200 give three, because the long course of 2000 cannot fit.
- A single course of one day by day two gives one.
- The pair 3 by day 2 and 4 by day 3 gives nothing, because the first course already ends too late.

## Why dropping the longest never costs a course

When the total passes the current last day, one course has to go, and dropping the longest leaves the same count of courses in the least possible time. That keeps the door open for every course that comes later, because the later ones end on or after the current last day.

![Diagram: drop the longest course](../diagrams/kc-solution-630.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the courses by their last day] --> B[Add each length to a max heap]
  B --> C[Add the length to the running total]
  C --> D[When the total passes the last day drop the longest]
  D --> E[The heap size is the answer]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/bounded-max-heap.md)
- [Furthest Building You Can Reach](furthest-building-you-can-reach-1642.md)
- [The row that teaches the reading](../notes/10-k-closest-points.md)
