[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 55. Jump Game

## The statement

Every index of an array holds the longest jump that may be made from it. Starting at the first index, return whether the last index can be reached.

## Hints

1. From an index the reading may land on any index up to that index plus its jump, so the reachable indexes are a stretch that starts at the first.
2. One number, the furthest index reachable, describes that stretch completely.
3. Walk the array from the front, raise the number with each index, and return false the moment the walk reaches an index past it.

## The solution

```java
package atlas.greedy;

/** LeetCode 55. Jump Game. */
public final class Q55 {

    private Q55() {
    }

    /**
     * Returns whether the last index can be reached from the first.
     *
     * @param nums the maximum jump length at every index
     * @return true when the last index is reachable
     */
    public static boolean canJump(int[] nums) {
        int reach = 0;
        for (int at = 0; at < nums.length; at++) {
            if (at > reach) {
                return false;
            }
            int landing = at + nums[at];
            if (landing > reach) {
                reach = landing;
            }
            if (reach >= nums.length - 1) {
                return true;
            }
        }
        return true;
    }
}
```

## What it costs

One pass over the array and two counters, so the indexes once and no extra space. The walk usually stops before the last index, because the reach covers it earlier.

## On the official examples

- 2, 3, 1, 1, 4 reaches the end: the first index promises three places, the second promises four, and the reach covers the last index after two steps.
- 3, 2, 1, 0, 4 does not: the first index promises three places, the walk reaches index 3, and its jump of zero leaves the reach at 3 while the walk needs 4.

## Why the walk is safe

The walk reads every index inside the reach, not only the ones a particular sequence of jumps would land on, and that is deliberate: every index inside the reach is reachable, so whatever it promises is available to the answer, and reading it costs one step. An index outside the reach is not reachable, so nothing it promises is available, and the walk can stop there.

That is the exchange argument of this row in one line: the walk never gives anything up by reading an index, and it never gains anything by reading one outside the reach.

![Diagram: Keep the furthest reach and stop when the walk passes it](../diagrams/jmp-solution-55.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep the furthest reach] --> B[Stop when the walk passes it]
  B[Stop when the walk passes it] --> C[Return true at the last index]
```

</details>

## Where to read next

- [Maximum Reach Tracking](../../patterns/maximum-reach-tracking.md)
- [Jump Game VII](jump-game-vii-1871.md)
- [The row that teaches the reading](../notes/07-jump-game-i.md)
