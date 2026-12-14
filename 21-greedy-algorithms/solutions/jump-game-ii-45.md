[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 45. Jump Game II

## The statement

Every index of an array holds the longest jump that may be made from it, and the last index is known to be reachable. Return the fewest jumps that reach it.

## Hints

1. The indexes reachable in one jump form a range, and the indexes reachable in two form the union of the ranges those indexes offer.
2. That union is again a range, so the rounds of a shortest-path search are contiguous and need no queue.
3. Keep the end of the current range and the furthest index it reaches, and count one jump each time the walk arrives at the end.

## The solution

```java
package atlas.greedy;

/** LeetCode 45. Jump Game II. */
public final class Q45 {

    private Q45() {
    }

    /**
     * Returns the fewest jumps that reach the last index.
     *
     * @param nums the maximum jump length at every index
     * @return the fewest jumps, or zero when the first index is the last
     */
    public static int minJump(int[] nums) {
        int last = nums.length - 1;
        int levels = 0;
        int end = 0;
        int furthest = 0;
        for (int at = 0; at < last; at++) {
            int landing = at + nums[at];
            if (landing > furthest) {
                furthest = landing;
            }
            if (at == end) {
                levels++;
                end = furthest;
                if (end >= last) {
                    return levels;
                }
                if (end == at) {
                    return -1;
                }
            }
        }
        return levels;
    }
}
```

## What it costs

One pass over the array and two counters, so the indexes once and no extra space. The walk stops as soon as the last index is covered by the range it has just closed.

## On the official examples

- 2, 3, 1, 1, 4 takes two jumps: the first index reaches 1 and 2, and from there the reach covers the last index.
- 2, 3, 0, 1, 4 also takes two: the zero at index 2 costs nothing, because the range of one jump already runs past it.

## Why the count is the fewest

Each time the walk closes a range it has read every index reachable in that many jumps and no index that needs more, so the count at that moment is exactly the number of jumps needed to reach the far end of the range. Since the ranges cover the array in order, the first time the reach covers the last index the count is the fewest jumps to it, and no shorter sequence exists because every index that could shorten it would have been inside an earlier range.

![Diagram: Close the range and count](../diagrams/rng-solution-45.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep the end of the level] --> B[Raise the furthest reach]
  B[Raise the furthest reach] --> C[Close the level and count]
```

</details>

## Where to read next

- [Greedy Range Expansion](../../patterns/greedy-range-expansion.md)
- [Video Stitching](video-stitching-1024.md)
- [The row that teaches the reading](../notes/08-jump-game-ii.md)
