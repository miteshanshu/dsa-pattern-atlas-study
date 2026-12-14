[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 86. Partition List

Medium. Every node with a value below a given number has to come before every node with a value at or above it, and the order inside each part has to be the order the nodes already had. The chain holds between zero and two hundred nodes and the values are between minus a hundred and a hundred.

## The examples

- One, four, three, two, five, two with the number three answers one, two, two, four, three, five.
- Two, one with the number two answers one, two.

## The solution

Two chains are built behind two dummy heads, one for the values below the number and one for the rest. One pass reads each node and joins it to the chain it belongs to, and at the end the more chain is closed on nothing and the less chain is joined to the head of the more chain. The answer is the node after the less dummy.

The dummy heads are what remove the special case: the first node of either chain is joined the same way as every other node, and no branch has to ask whether the chain is still empty.

![Diagram: Partition list](../diagrams/mid-solution-86.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two dummy heads"]
 A --> B["Node below x joins less"]
 B --> C["Node at or above joins more"]
 C --> D["More chain closes on nothing"]
 D --> E["Less chain joins more"]
```

</details>

## What it costs

One pass, one write per node and two extra nodes for the dummies, which are not part of the answer. The order inside each part is kept because each node is appended to the end of its chain in the order it is read.

## How it relates to the row

This is the row's two-rate progress with a different rule: instead of one reference taking every second node, each node is sent to one of two chains by its value. The join at the end is the same kind of join the odd even solution makes.

## Three hints

<details><summary>Hint 1</summary>

The two parts have to keep their internal order, so a node cannot be inserted at the front of its part. Ask where in its part each node has to go.

</details>

<details><summary>Hint 2</summary>

The first node of either part is a special case unless something sits in front of it. Ask what two dummy nodes remove.

</details>

<details><summary>Hint 3</summary>

The more chain may end on a node that still points somewhere. Ask what has to be written before the two chains are joined, and check it on a chain whose last value is below the number.
</details>

## The accepted source

The class is kept in the chapter at native/partition/Partition.java, and the judge adapter is judge/partition-list/Solution.java.

```java
class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode lessDummy = new ListNode(0);
        ListNode moreDummy = new ListNode(0);
        ListNode less = lessDummy;
        ListNode more = moreDummy;
        for (ListNode node = head; node != null; node = node.next) {
            if (node.val < x) {
                less.next = node;
                less = node;
            } else {
                more.next = node;
                more = node;
            }
        }
        more.next = null;
        less.next = moreDummy.next;
        return lessDummy.next;
    }
}
```
