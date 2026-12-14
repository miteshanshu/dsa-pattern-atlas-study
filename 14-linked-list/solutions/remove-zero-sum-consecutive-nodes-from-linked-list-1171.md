[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 1171. Remove Zero Sum Consecutive Nodes from Linked List

Medium. The head of a list is given. Consecutive runs of nodes whose values sum to zero are removed, repeatedly, until no such run is left, and the head of the final list is returned. Any list with the same values is accepted where more than one reduction is possible. The list holds between one and a thousand nodes, and each value is between minus a thousand and a thousand.

## The examples

- One, two, minus three, three, one answers three, one, and the statement accepts one, two, one as well.
- One, two, three, minus three, four answers one, two, four, because three and minus three leave together.
- One, two, three, minus three, minus two answers one, because the last four nodes sum to zero.

## The solution

Two walks and a map from a prefix sum to the last node where it was seen. The first walk starts at a dummy node whose value is zero, so that a run beginning at the head is recorded like any other, and records for every prefix sum the last node that produced it. The second walk starts again at the dummy with the same running sum, and sets each node's next reference to the node after the last occurrence of that sum. Everything between two equal prefix sums sums to zero, so it is skipped in one write.

The last occurrence matters: pointing at the last one skips every run between, which is what makes the repeated removal a single pass rather than a loop of passes. A node whose own run is empty points at its own successor, which changes nothing.

## What it costs

Two walks and one map entry per node, so time and space are both linear in the length of the list. No node is cleared and no second list is built; the removed nodes are simply no longer reachable.

![Diagram: The two walks](../diagrams/del-solution-1171.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Add a dummy in front"] --> B["Record the last node per prefix"] --> C["Walk again with the same sums"] --> D["Point each node past its own run"] --> E["Answer after the dummy"]
```

</details>

## How it relates to the row

This fits the row weakly, and the page says so: the removal itself is the row's one write, but finding the stretch to remove is a prefix sum argument, not a pointer walk. The dummy node is the row's own trick, and it is what makes a run starting at the head ordinary.

## Three hints

<details><summary>Hint 1</summary>

Two nodes have the same running sum exactly when the nodes between them sum to zero. Ask what that means for a node whose sum was seen again later.

</details>

<details><summary>Hint 2</summary>

If a sum appears three times, the last occurrence is the one that matters. Ask why pointing at the last one also removes the runs between the first two.

</details>

<details><summary>Hint 3</summary>

A dummy node with value zero lets a run that starts at the head be treated like any other run. Ask what the answer is when the whole list sums to zero.

</details>

## The accepted source

The class is kept in the chapter at native/remove-zero-sum-consecutive-nodes/RemoveZeroSum.java, and the judge adapter is judge/remove-zero-sum-consecutive-nodes-from-linked-list/Solution.java.

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public ListNode removeZeroSumSublists(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        Map<Integer, ListNode> lastSeen = new HashMap<>();
        int prefix = 0;
        for (ListNode node = dummy; node != null; node = node.next) {
            prefix += node.val;
            lastSeen.put(prefix, node);
        }
        prefix = 0;
        for (ListNode node = dummy; node != null; node = node.next) {
            prefix += node.val;
            node.next = lastSeen.get(prefix).next;
        }
        return dummy.next;
    }
}
```
