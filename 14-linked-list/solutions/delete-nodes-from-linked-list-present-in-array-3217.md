[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 3217. Delete Nodes From Linked List Present in Array

Medium. An array of values and the head of a list are given. Every node whose value appears in the array is removed, and the rest keep their order. The array holds between one and a hundred thousand values, all unique, and every value is between one and a hundred thousand. The list holds at least one node whose value is not in the array, so the answer is never empty. Node values are between one and a hundred thousand.

## The examples

- The array one, two, three with the list one to five answers four, five.
- The array one with the list one, two, one, two, one, two answers two, two, two.
- The array five with the list one, two, three, four answers the list unchanged, because no node holds five.

## The solution

A table of a hundred thousand and one flags is filled from the array, so the question about a value costs one array read instead of a search. A dummy node is put in front of the head, and the walk keeps previous on the dummy and current on the head. When the current value is marked, previous.next takes current.next and previous stays where it is; when it is not marked, previous moves to current. Current moves on in both cases, so the walk visits each node once.

The dummy node is what makes the first node ordinary: if the first nodes are marked, the reference that changes is the dummy's, and the answer is whatever the dummy points at.

## What it costs

One pass over the array to fill the table, one pass over the list, and one write for each removed node. The table is a fixed hundred thousand flags whatever the input, which is the price of the constant time question.

![Diagram: The filter walk](../diagrams/del-solution-3217.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Mark the values of the array"] --> B["Walk with previous and current"] --> C["Skip a marked node"] --> D["Advance on every node"] --> E["Answer after the dummy"]
```

</details>

## How it relates to the row

This is the row's remove every match shape with the comparison replaced by a table lookup. The saved successor is not needed, because current moves to current.next before the write can affect it: the write is on previous, and previous is never current.

## Three hints

<details><summary>Hint 1</summary>

The values are at most a hundred thousand, so a table indexed by the value answers the membership question in one read. Ask what the table costs and whether that is acceptable here.

</details>

<details><summary>Hint 2</summary>

A dummy node in front of the head removes the special case where the first nodes are removed. Ask which reference changes when the first node leaves.

</details>

<details><summary>Hint 3</summary>

previous moves only when the node stays, and current moves always. Ask why previous must not move when a node is removed.

</details>

## The accepted source

The class is kept in the chapter at native/delete-nodes-from-linked-list-present-in-array/DeleteNodes.java, and the judge adapter is judge/delete-nodes-from-linked-list-present-in-array/Solution.java.

```java
class Solution {
    public ListNode modifiedList(int[] nums, ListNode head) {
        boolean[] present = new boolean[100001];
        for (int value : nums) {
            present[value] = true;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode previous = dummy;
        ListNode current = head;
        while (current != null) {
            if (present[current.val]) {
                previous.next = current.next;
            } else {
                previous = current;
            }
            current = current.next;
        }
        return dummy.next;
    }
}
```
