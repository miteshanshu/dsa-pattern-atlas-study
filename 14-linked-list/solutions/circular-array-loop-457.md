[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 457. Circular Array Loop

Medium. An array of non-zero jumps is walked from an index: a positive value moves forward, a negative one moves backward, and both wrap at the ends. A cycle is a walk that returns to an index it has already seen, of length more than one, where every jump points the same way. The official limits are up to five thousand indices and jumps up to a thousand.

## The examples

- The array two, minus one, one, two, two answers true, because zero, two, three and back to zero is a cycle that only moves forward.
- The array minus one, minus two, minus three, minus four, minus five, six answers false.
- The array one, minus one, five, one, four answers true, because three, four and back to three is a cycle that only moves forward, while zero and one change direction and are not a cycle.

## The solution

Two walkers start at the same index and move at different speeds inside one direction. The slow walker takes one jump and the fast walker takes two, and before each landing the direction is checked against the direction of the start: a landing that points the other way ends the walk from this start, because a cycle may not change direction.

If the two walkers land on the same index, the walk has closed on itself. The one case that is not a cycle is a single index that jumps back to itself, which the problem excludes, so that case is checked and skipped.

Trying every index as a start costs a walk per start, and each walk stops as soon as it changes direction or closes.

## What it costs

One walk of at most the length of the array per start, with no extra memory beyond two indices. The array is never changed, so a second call on the same array answers the same thing.

## How it relates to the row

This is the row's circle with computed next nodes. The walk stops by returning to where it began rather than by a size, and the direction check is the rule that makes the circle a legal one.

![Diagram: The jump cycle](../diagrams/circle-walk-solution-457.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Start at an index"] --> B["Two walkers, one direction"] --> C["A landing that turns back ends it"] --> D["A meeting is a cycle"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

A cycle has to stay inside one direction. Ask what a walk should do the moment a jump points the other way, and why that ends only the walk from this start.

</details>

<details>
<summary>Hint 2</summary>

Two walkers at different speeds find a loop without marking anything. Ask what a meeting means, and which single index loop has to be excluded.

</details>

<details>
<summary>Hint 3</summary>

Take one jump for the slow walker and two for the fast one, check the direction after each landing against the direction of the start, and treat a meeting on an index that jumps to itself as no cycle.

</details>

## The accepted source

The class is kept in the chapter at native/circular-array-loop/CircularArrayLoop.java, and the judge adapter is judge/circular-array-loop/Solution.java.

```java
class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;
        for (int start = 0; start < n; start++) {
            if (nums[start] == 0) {
                continue;
            }
            boolean forward = nums[start] > 0;
            int slow = start;
            int fast = start;
            while (true) {
                slow = next(nums, slow);
                if ((nums[slow] > 0) != forward) {
                    break;
                }
                fast = next(nums, fast);
                if ((nums[fast] > 0) != forward) {
                    break;
                }
                fast = next(nums, fast);
                if ((nums[fast] > 0) != forward) {
                    break;
                }
                if (slow == fast) {
                    if (slow == next(nums, slow)) {
                        break;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private int next(int[] nums, int index) {
        int n = nums.length;
        return ((index + nums[index]) % n + n) % n;
    }
}
```
