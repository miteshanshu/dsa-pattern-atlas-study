[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 328. Odd Even Linked List

Medium. The nodes in odd positions have to come first, in their order, then the nodes in even positions, in their order. Positions count from one, no new node may be made, and the chain holds between zero and ten thousand nodes.

## The examples

- One, two, three, four, five answers one, three, five, two, four.
- Two, one, three, five, six, four, seven answers two, three, six, seven, one, five, four.

## The solution

Two references walk the chain together. The odd reference takes the first node and the even reference takes the second, and each step moves the odd reference to the node after the even one and the even reference to the node after that. The even chain is remembered by its head, and when the even reference runs out the odd chain is joined to it.

Nothing is copied and nothing is sorted: every node stays where it was in memory and only the references between them change.

![Diagram: Odd even list](../diagrams/mid-solution-328.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Odd reference and even reference"]
 A --> B["Odd joins the next odd"]
 B --> C["Even joins the next even"]
 C --> D["Even chain closes"]
 D --> E["Odd chain joins even head"]
```

</details>

## What it costs

One pass over the chain, one write per node and no extra node. The loop stops when the even reference or its next reference is nothing, which is the same pair of tests the middle loop makes.

## How it relates to the row

This is the row's two-rate progress with the answer being where each reference stopped. The odd chain and the even chain are the two halves the middle loop walks over, taken apart instead of measured.

## Three hints

<details><summary>Hint 1</summary>

Every node is either an odd position or an even position. Ask what two references would look like if one of them only ever visited odd positions.

</details>

<details><summary>Hint 2</summary>

The even chain has to be remembered before it is walked away from. Ask what has to be saved on the first step.

</details>

<details><summary>Hint 3</summary>

The two chains have to become one again at the end. Ask which reference is standing on the last odd node when the loop stops, and what it has to point at.
</details>

## The accepted source

The class is kept in the chapter at native/odd-even/OddEven.java, and the judge adapter is judge/odd-even-linked-list/Solution.java.

```java
class Solution {
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;
        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;
    }
}
```
