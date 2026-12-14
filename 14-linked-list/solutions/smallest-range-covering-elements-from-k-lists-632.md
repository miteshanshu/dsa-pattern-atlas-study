[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 632. Smallest Range Covering Elements from K Lists

Hard. K lists arrive, each sorted, and the answer is the narrowest range that holds at least one value from every list. Narrowest means the smallest difference between the ends, and when two ranges are equally narrow the one with the smaller start wins. There can be up to three thousand five hundred lists of up to fifty values.

## The examples

- Four, ten, fifteen, twenty-four, twenty-six with zero, nine, twelve, twenty and five, eighteen, twenty-two, thirty answers twenty to twenty-four: twenty-four is in the first list, twenty in the second and twenty-two in the third.
- Three copies of one, two, three answer one to one, because the value one is in every list.

## The solution

The smallest value that has not been placed is always one list's head, so one head per list in a min heap is enough. Carry the current maximum alongside the heap: the range is the heap's minimum to that maximum. Poll the smallest, advance that list, update the maximum with the value just pushed, and stop when the polled list has no next value, because no range can cover a list that has run out.

![Diagram: Smallest range](../diagrams/mk-solution-632.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One head per list in a heap"]
 A --> B["Carry the current maximum"]
 B --> C["Poll the smallest"]
 C --> D["Stop when a list runs out"]
 D --> E["Keep the narrowest range"]
```

</details>

```java
import java.util.List;
import java.util.PriorityQueue;

class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
        PriorityQueue<int[]> frontier = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int maximum = Integer.MIN_VALUE;
        for (int list = 0; list < nums.size(); list++) {
            List<Integer> values = nums.get(list);
            frontier.add(new int[]{values.get(0), list, 0});
            maximum = Math.max(maximum, values.get(0));
        }
        int bestLow = frontier.peek()[0];
        int bestHigh = maximum;
        while (true) {
            int[] smallest = frontier.poll();
            List<Integer> values = nums.get(smallest[1]);
            int next = smallest[2] + 1;
            if (next == values.size()) {
                break;
            }
            frontier.add(new int[]{values.get(next), smallest[1], next});
            maximum = Math.max(maximum, values.get(next));
            int low = frontier.peek()[0];
            if (maximum - low < bestHigh - bestLow) {
                bestLow = low;
                bestHigh = maximum;
            }
        }
        return new int[]{bestLow, bestHigh};
    }
}
```

## What it costs

Each value is pushed at most once and polled at most once, so time is linear in the total number of values times the logarithm of the number of lists. The heap holds one entry per list, so space is linear in the number of lists, not in the values.

## How it relates to the row

The heap holds exactly the row's frontier: one head per list. What changes is the question. The row asks for the merged order; this asks for the narrowest window that touches every list at least once, which is a property of the frontier at each step. The merge code is the same loop with a different body.

## Three hints

<details>
<summary>Hint one</summary>

Any range must contain one value from each list, so its ends are values from lists, and the smallest end that can still work is a list's head.

</details>

<details>
<summary>Hint two</summary>

If you know the current minimum and the current maximum of the frontier, the range is fixed. Advancing the minimum is the only move that can improve it.

</details>

<details>
<summary>Hint three</summary>

When the list that supplied the minimum has no next value, no later range can cover it, so the loop ends there.

</details>
