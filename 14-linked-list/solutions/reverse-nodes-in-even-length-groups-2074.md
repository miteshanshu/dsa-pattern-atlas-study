[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 2074. Reverse Nodes in Even Length Groups

Medium. A chain is cut into groups of growing size, one node, then two, then three, and every group with an even length is reversed while the odd groups keep their order. The last group may be shorter than its size. The chain holds at most a hundred thousand nodes and each value is between zero and a hundred thousand.

## The examples

- Five, two, six, three, nine, one, seven, three, eight, four answers five, six, two, three, nine, one, four, eight, three, seven. The first group is one node and stays, the second is two and turns round, the third is three and stays, the last is four and turns round.
- One, one, zero, six answers one, zero, one, six. The second group of two turns round and the last group of one stays.
- One, one, zero, six, five answers one, zero, one, five, six. Here the last group has two nodes, so it turns round as well.

## The solution

Each group is measured before anything is written, so the loop knows its length and knows where the next group starts. An even group is reversed with the row's three references and then joined at both ends: the node before the group points at the new first node, and the group's old first node, which is now its last, points at the node after the group. An odd group is not reversed, and the node the next join starts from is its last node, not its first.

The last group is the case that catches a first attempt. It can be shorter than its size and it can be even, and when it is even it is reversed like any other even group. When it is odd and short, the loop ends with the chain already whole, because the group before it was joined to this group's first node.

![Diagram: Groups of growing size](../diagrams/rev-solution-2074.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Group sizes 1, 2, 3"]
 A --> B["Measure the group"]
 B --> C["Even: reverse and splice"]
 C --> D["Odd: keep it and step past"]
 D --> E["The last group may be short"]
```

</details>

## What it costs

One pass over the chain to measure each group, which is one visit per node, and one pass over the nodes of the even groups to reverse them, which is at most one visit per node. So at most two visits per node, and a constant number of references. The writes are one per reversed node plus two joins for every even group that is not the first.

## How it relates to the row

This is the row's segment reversal where the segments are chosen by a rule instead of by positions. The rule is what makes it a different problem: the reversal loop is unchanged, and everything that is new is in how a group is measured and how it is joined.

## Three hints

<details><summary>Hint 1</summary>

The size of the next group is one more than the size of the last one, and the last group may be shorter than its size. Ask what the loop needs to know about a group before it decides anything.

</details>

<details><summary>Hint 2</summary>

An odd group is not reversed, so the node to join the next group in front is its last node. Ask why the first node of that group is the wrong answer.

</details>

<details><summary>Hint 3</summary>

After a group is reversed, its old first node is its last. Ask which node has to point at the node after the group, and when that write can be made.

</details>

## The accepted source

The class is kept in the chapter at native/reverse-even-groups/EvenGroups.java, and the judge adapter is judge/reverse-nodes-in-even-length-groups/Solution.java.

```java
class Solution {
    public ListNode reverseEvenLengthGroups(ListNode head) {
        ListNode before = null;
        ListNode current = head;
        int size = 1;
        while (current != null) {
            int length = 0;
            ListNode probe = current;
            ListNode groupLast = current;
            while (probe != null && length < size) {
                groupLast = probe;
                probe = probe.next;
                length++;
            }
            ListNode groupTail = current;
            if (length % 2 == 0) {
                ListNode previous = null;
                ListNode node = current;
                for (int i = 0; i < length; i++) {
                    ListNode next = node.next;
                    node.next = previous;
                    previous = node;
                    node = next;
                }
                if (before == null) {
                    head = previous;
                } else {
                    before.next = previous;
                }
                groupTail.next = probe;
                before = groupTail;
            } else {
                before = groupLast;
            }
            current = probe;
            size++;
        }
        return head;
    }
}
```
