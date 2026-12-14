# Solution: Swap Nodes in Pairs (24)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 24](../diagrams/print-order-solution-24.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["No node or one node: return head"] --> B
 B["second is head.next"] --> C
 C["Call on the list after second"] --> D
 D["Link head to the swapped rest"] --> E
 E["Point second at head and return it"]
```

</details>

## Problem and contract

[Problem 24](https://leetcode.com/problems/swap-nodes-in-pairs/) asks to swap every two adjacent nodes of a linked list and return its head, without changing the values in the nodes. Official examples: `[1,2,3,4]` gives `[2,1,4,3]`, `[]` gives `[]`, `[1]` gives `[1]`, and `[1,2,3]` gives `[2,1,3]`. Official constraints: the list has `0` to `100` nodes and `0 <= Node.val <= 100`.

## Approach

A list with no node or one node is already swapped, so return it. Otherwise name the second node, call on the list that starts after it, and use the returned head as the next of the first node. That link is the post-order step, because it needs the answer of the call. Then point the second node at the first and return the second node, which is the new head of this part. Only links change, never values. For `n` nodes there are `n / 2 + 1` calls, at most `51`.

## Native code

```java
/** Standalone solution: the call on the list after the first pair runs before the pair is linked, so the second node points to the first and the first points to the already swapped rest. */
public final class SwapPairs {
    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode second = head.next;
        head.next = swapPairs(second.next);
        second.next = head;
        return second;
    }
}
```

## Complexity

Time O(n) and space O(n) for the calls, at most 51 waiting. A loop with a dummy head does the same in O(1) extra space, and the oracle class uses it.

## What was tested

The official examples above, node identity for a two-node list, and every length from 0 to 100 against a loop that relinks nodes, in the module tests, plus 30000 random lists up to 100 nodes from a separate harness (seed 1042) that checks each node of the result is the expected original node, so no value was copied.

## Mistakes to avoid

- Linking before the call. The first node would point at the second node's old next, and the rest would not be swapped.
- Forgetting to point the second node at the first. The list would lose the first node.
- Copying values instead of moving nodes. The problem forbids it.
- Missing the odd node at the end. The check `head.next == null` returns it unchanged.
