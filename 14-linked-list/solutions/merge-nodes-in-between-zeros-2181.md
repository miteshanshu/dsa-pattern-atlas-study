[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 2181. Merge Nodes in Between Zeros

Medium. A list holds values separated by zeros, with a zero at each end. Every run of values between two zeros becomes one node holding their sum, and the zeros are dropped. The answer is the head of the new list.

## The examples

- The list zero, three, one, zero, four, five, two, zero answers four, eleven, because three plus one is four and four plus five plus two is eleven.
- The list zero, one, zero, three, zero, two, two, zero answers one, three, four.

## The solution

Walk from the node after the head, because the head is a zero that starts the first run. Keep a running total. At every zero the run has ended: make a node holding the total, link it after the last output node, and set the total back to zero. Non zero values are added to the total.

The output chain is built behind a dummy head, so the first output node needs no special case, and the answer is the node after the dummy.

## What it costs

One walk over the list, one new node per run, and no change to any node of the input list. The number of nodes in the answer is the number of runs, which is at most half the input length.

## How it relates to the row

It is the row's traversal with a write at every boundary. The walk never rewrites an input link, which is the safe shape when the answer has a different length from the input: a reader who builds a new chain cannot lose the rest of the old one. The dummy head is the same trick the row uses when the front of a result is created late.

![Diagram: Merge the runs](../diagrams/list-walk-solution-2181.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Skip the leading zero"] --> B["Add until a zero"] --> C["Start a node per run"] --> D["Return the new head"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

The head is a zero, so the first value to read is the node after it. Ask what a zero means once the walk has started.

</details>

<details>
<summary>Hint 2</summary>

A zero ends a run. Ask what has to happen at that moment, and what has to be reset before the next value is read.

</details>

<details>
<summary>Hint 3</summary>

Build the answer behind a dummy head so the first node needs no special case, and return the node after the dummy.

</details>

## The accepted source

The class is kept in the chapter at native/merge-nodes-in-between-zeros/MergeZeros.java, and the judge adapter is judge/merge-nodes-in-between-zeros/Solution.java.

```java
class Solution {
    public ListNode mergeNodes(ListNode head) {
        if (head == null) {
            return null;
        }
        ListNode guard = new ListNode(0);
        ListNode tail = guard;
        int running = 0;
        for (ListNode node = head.next; node != null; node = node.next) {
            if (node.val == 0) {
                if (running > 0 || tail != guard) {
                    tail.next = new ListNode(running);
                    tail = tail.next;
                }
                running = 0;
            } else {
                running += node.val;
            }
        }
        return guard.next;
    }
}
```
