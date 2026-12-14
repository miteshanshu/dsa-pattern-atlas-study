[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 2058. Find the Minimum and Maximum Number of Nodes Between Critical Points

Medium. A critical point is a node that is larger than both of its neighbours or smaller than both. The answer is the smallest and the largest distance between two distinct critical points, and minus one and minus one when there are fewer than two. The chain holds between two and a hundred thousand nodes, and values are between one and a hundred thousand.

## The examples

- Three, one answers minus one and minus one, because a node needs both neighbours.
- Five, three, one, two, five, one, two answers one and three: the critical points are the third, the fifth and the sixth nodes.
- One, three, two, two, three, two, two, two, seven answers three and three.

## The solution

One walk with three references: previous, current and the next of current. A node is critical when it is larger than both neighbours or smaller than both, and a node on either end cannot be critical because it lacks a neighbour. The walk keeps the position of the first critical point, the position of the last one and the smallest gap between two neighbouring critical points; the largest gap is always the distance from the first to the last, because the points are visited in order.

That last fact is the whole trick: the maximum does not need to be tracked, because the first and the last are its ends.

## What it costs

One walk, constant extra space, and one comparison with each neighbour per node. Nothing is stored per node, which is why the answer does not need a list of critical points even though the distances do.

![Diagram: Three references and two answers](../diagrams/sel-solution-2058.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep previous and current"] --> B["Compare current with both neighbours"] --> C["Record the first critical point"] --> D["Track the smallest gap and the last point"] --> E["Answer the two distances"]
```

</details>

## How it relates to the row

This is the row's walk with a comparison that looks at three nodes at once, and it fits well. The best so far of the smallest search becomes the smallest gap, and the position counter that the last match needed becomes the position of the last critical point.

## Three hints

<details><summary>Hint 1</summary>

A critical point needs the node before it and the node after it, so the walk cannot start at the head. Ask which node the walk may start on.

</details>

<details><summary>Hint 2</summary>

The largest distance is between the first and the last critical point, because the points are in order. Ask why that means one of the two answers needs no tracking at all.

</details>

<details><summary>Hint 3</summary>

The smallest distance is always between two neighbouring critical points. Ask what has to be remembered to see it as the walk goes.

</details>

## The accepted source

The class is kept in the chapter at native/find-critical-points/CriticalPoints.java, and the judge adapter is judge/find-the-minimum-and-maximum-number-of-nodes-between-critical-points/Solution.java.

```java
class Solution {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int[] none = {-1, -1};
        if (head == null || head.next == null || head.next.next == null) {
            return none;
        }
        ListNode previous = head;
        ListNode current = head.next;
        int index = 1;
        int firstAt = -1;
        int lastAt = -1;
        int min = Integer.MAX_VALUE;
        while (current.next != null) {
            boolean peak = current.val > previous.val && current.val > current.next.val;
            boolean trough = current.val < previous.val && current.val < current.next.val;
            if (peak || trough) {
                if (firstAt < 0) {
                    firstAt = index;
                } else {
                    min = Math.min(min, index - lastAt);
                }
                lastAt = index;
            }
            previous = current;
            current = current.next;
            index++;
        }
        if (firstAt < 0 || firstAt == lastAt) {
            return none;
        }
        return new int[] {min, lastAt - firstAt};
    }
}
```
