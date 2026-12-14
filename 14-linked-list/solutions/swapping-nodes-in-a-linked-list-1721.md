[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 1721. Swapping Nodes in a Linked List

Medium. A chain and an integer k are given, and the values of the kth node from the beginning and the kth node from the end are swapped, with positions counted from one. The chain holds at most a hundred thousand nodes, k is between one and the length, and values are between zero and a hundred.

## The examples

- One to five with k of two answers one, four, three, two, five.
- Seven, nine, six, six, seven, eight, three, zero, nine, five with k of five answers seven, nine, six, six, eight, seven, three, zero, nine, five.

## The solution

Two walks, and a gap. The first walk moves k minus one steps from the head, which leaves a pointer on the kth node from the beginning; that node is held. The second walk starts a pointer at the head and moves it together with the held one until the held one reaches the last node, so the second pointer is the kth node from the end. Then the two values are swapped and the head is returned.

The gap is what makes one pass enough: the distance between the two pointers is fixed at the start and never changes, so when one reaches the end the other is exactly k nodes from it.

## What it costs

Two walks, of k minus one steps and of length minus k steps, so the chain is read once in total, and two values are written. No node is created, removed or relinked, which is why the answer is a value swap rather than a structural change.

![Diagram: The gap and the swap](../diagrams/sel-solution-1721.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk k minus one steps"] --> B["Hold that node"] --> C["Move both pointers to the end"] --> D["The second is the kth from the end"] --> E["Swap the two values"]
```

</details>

## How it relates to the row

This fits the row weakly, and the page says so: the search is by position rather than by value, so the walk counts nodes instead of comparing them. The gap is the same one the previous row's problem 19 used, and the difference is what happens at the end: there a node was removed, here two values are exchanged.

## Three hints

<details><summary>Hint 1</summary>

The kth node from the beginning is k minus one steps from the head. Ask what a second pointer at the head would need to be told so that it lands k nodes from the end.

</details>

<details><summary>Hint 2</summary>

The distance between the two pointers is fixed when the second starts, and moving both keeps it. Ask what it means when the first pointer is on the last node.

</details>

<details><summary>Hint 3</summary>

When k is the middle position the two pointers are on the same node, and the swap has to do nothing. Ask why a value swap needs no special case for that.

</details>

## The accepted source

The class is kept in the chapter at native/swapping-nodes/SwapNodes.java, and the judge adapter is judge/swapping-nodes-in-a-linked-list/Solution.java.

```java
class Solution {
    public ListNode swapNodes(ListNode head, int k) {
        ListNode first = head;
        for (int i = 1; i < k; i++) {
            first = first.next;
        }
        ListNode ahead = first;
        ListNode behind = head;
        while (ahead.next != null) {
            ahead = ahead.next;
            behind = behind.next;
        }
        int keep = first.val;
        first.val = behind.val;
        behind.val = keep;
        return head;
    }
}
```
