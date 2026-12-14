[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1642. Furthest Building You Can Reach

## The statement

Given the heights of buildings in a row, a number of bricks and a number of ladders, return the furthest building index reachable. A climb costs one ladder or as many bricks as the climb, and a step down costs nothing.

## Hints

1. Every climb has to be paid for, so the only decision is which climbs get a ladder.
2. A ladder is worth most on the largest climb, so the ladders should be promised to the largest climbs seen so far.
3. A min heap of the climbs the ladders cover answers that: when the heap holds more than there are ladders, the smallest climb in it is paid for with bricks instead.

## The solution

```java
import java.util.PriorityQueue;

/** LeetCode 1642. Furthest Building You Can Reach. */
public final class Q1642 {

    private Q1642() {
    }

    /**
     * The furthest building index reachable with the given bricks and ladders.
     *
     * <p>A climb has to be paid for, by a ladder or by bricks, so the ladders are worth most on the
     * largest climbs. A min heap keeps the climbs the ladders have been promised to, and when it
     * holds more than there are ladders the smallest of them is paid for with bricks instead. When
     * the bricks run out, the journey stops at the building before the climb that could not be paid.</p>
     */
    public static int furthestBuilding(int[] heights, int bricks, int ladders) {
        PriorityQueue<Integer> climbs = new PriorityQueue<>();
        for (int i = 0; i + 1 < heights.length; i++) {
            int climb = heights[i + 1] - heights[i];
            if (climb <= 0) {
                continue;
            }
            climbs.add(climb);
            if (climbs.size() > ladders) {
                bricks -= climbs.poll();
                if (bricks < 0) {
                    return i;
                }
            }
        }
        return heights.length - 1;
    }
}
```

## What it costs

One pass over the buildings and at most one heap step per climb, so the work is the count times the logarithm of the ladders and the space is the number of ladders.

## On the official examples

- Heights 4, 2, 7, 6, 9, 14, 12 with five bricks and one ladder reach building 4, because the ladder pays for the climb of 3 and the bricks pay for the climb of 5.
- Heights 4, 12, 2, 7, 3, 18, 20, 3, 19 with ten bricks and two ladders reach building 7.
- Heights 14, 3, 19, 3 with seventeen bricks and no ladder reach building 3, and the heap stays empty because there are no ladders to promise anything to.

## Why the smallest climb leaves the heap

The heap holds the climbs the ladders are promised to. When a new climb arrives and the heap would hold more climbs than there are ladders, the smallest of them is the one a ladder gains least by covering, so it is paid for with bricks and the ladder moves to the larger climb.

![Diagram: the ladders cover the largest climbs](../diagrams/kc-solution-1642.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the buildings once] --> B[A climb goes into a min heap]
  B --> C[When the heap holds more than the ladders]
  C --> D[The smallest climb is paid for with bricks]
  D --> E[When the bricks run out the journey stops]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/bounded-max-heap.md)
- [Course Schedule III](course-schedule-iii-630.md)
- [The row that teaches the reading](../notes/10-k-closest-points.md)
