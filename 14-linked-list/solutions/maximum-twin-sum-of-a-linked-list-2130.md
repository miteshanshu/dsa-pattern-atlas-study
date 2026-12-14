[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 2130. Maximum Twin Sum of a Linked List

Medium. A chain of even length is given, and the twin of the node at position i is the node at the same distance from the other end. The answer is the largest sum of a node and its twin. The chain holds between two and a hundred thousand nodes, the count is even, and each value is between one and a hundred thousand.

## The examples

- Five, four, two, one answers six, because both pairs sum to six.
- Four, two, two, three answers seven, from the first node and the last.
- One and a hundred thousand answers a hundred thousand and one, which is the only pair there is.

## The solution

A slow reference moves one node at a time and a fast reference moves two, so when the fast one runs out the slow one stands at the first node of the second half. The row's loop reverses that half, which turns the far end of the chain into a walk that starts where the near half ends. One walk over the two halves then adds each node to its twin and keeps the largest sum.

The second half is reversed back before the call returns. That costs a second pass and it is worth it, because a caller that still holds the chain it passed in would otherwise find half of it backwards. The tests check the chain after every call.

![Diagram: Reverse the second half](../diagrams/rev-solution-2130.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Slow and fast find the middle"]
 A --> B["Reverse the second half"]
 B --> C["Pair the front with the back"]
 C --> D["Keep the largest sum"]
 D --> E["Reverse the half back"]
```

</details>

## What it costs

One pass to find the middle, two passes over the second half to reverse it and reverse it back, and one pass over the half to add the pairs. So two passes over the chain in all, with a constant number of references and no copy of the values.

## How it relates to the row

This is the row's reversal used to reach the other end, which is the same reason the third practice problem uses it. It also needs the middle-finding technique of a later lesson, and the page says so: the reversal is the half of the work this row owns.

## Three hints

<details><summary>Hint 1</summary>

A node and its twin are the same distance from opposite ends. Ask what a second reference moving twice as fast tells you about where the middle is.

</details>

<details><summary>Hint 2</summary>

Once the second half is reversed, its first node is the twin of the chain's first node. Ask what a single walk over the two halves then looks like.

</details>

<details><summary>Hint 3</summary>

The caller still holds the chain. Ask what the function has to do before it returns, and what it costs.

</details>

## The accepted source

The class is kept in the chapter at native/twin-sum/TwinSum.java, and the judge adapter is judge/maximum-twin-sum-of-a-linked-list/Solution.java.

```java
class Solution {
    public int pairSum(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode second = reverse(slow);
        int best = Integer.MIN_VALUE;
        ListNode front = head;
        ListNode back = second;
        while (back != null) {
            best = Math.max(best, front.val + back.val);
            front = front.next;
            back = back.next;
        }
        reverse(second);
        return best;
    }

    private ListNode reverse(ListNode head) {
        ListNode previous = null;
        ListNode current = head;
        while (current != null) {
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }
}
```
