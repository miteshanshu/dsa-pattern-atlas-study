[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 1669. Merge In Between Linked Lists

Medium. Two lists are given. The nodes of the first from position a to position b are removed, and the whole second list takes their place. The positions are counted from zero, a is at least one and b is at most the second to last position, so there is always a node before the place and a node after it. The first list has at most ten thousand nodes, the second at most ten thousand, and the values are within the usual integer range.

## The examples

- The first list ten, one, thirteen, six, nine, five with a of three and b of four, and the second list of a million, a million and one, a million and two, answers ten, one, thirteen, then the three large values, then five.
- The first list zero to six with a of two and b of five, and the second list of five large values, answers zero, one, then the five large values, then six.

## The solution

Two walks and two writes. The first walk stops on the node before the place, which is the node at position a minus one. The second walk starts from that node and moves b minus a plus two times, which lands on the node after the removed stretch. Then the node before the place takes the second list as its next, and the last node of the second list takes the node after the stretch.

The order matters twice: the second list is joined before its own last node is found, and its last node is found by walking it, so the join at the far end happens only after the walk.

## What it costs

Two walks, of a minus one steps and of b minus a plus two steps, and two writes. Nothing is copied and no node of either list is cleared, so the removed nodes are simply no longer reachable.

![Diagram: The two joins](../diagrams/insert-solution-1669.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk to the node before the place"] --> B["Walk to the node after the stretch"] --> C["Join the second list"] --> D["Walk to its last node"] --> E["Join that node to the rest"]
```

</details>
## How it relates to the row

This is the row's middle insert with a whole chain as the thing inserted. The place is known by position rather than by value, so the walk is a count, and the two writes are the same two writes: the new chain's first node is joined before the tail of that chain is joined to the rest.

## Three hints

<details><summary>Hint 1</summary>

The nodes to remove are counted from zero, so the node before the place is at a minus one. Ask what the walk has to stop on before anything can be written.

</details>

<details><summary>Hint 2</summary>

The node after the removed stretch is b plus one, which is b minus a plus two moves from the node before the place. Ask why one walk cannot find both ends.

</details>

<details><summary>Hint 3</summary>

Join the second list first and then walk it to its last node, and only then join that last node to the node after the stretch. Ask what would be lost if the far join came first.

</details>


## The accepted source

The class is kept in the chapter at native/merge-in-between-linked-lists/MergeInBetween.java, and the judge adapter is judge/merge-in-between-linked-lists/Solution.java.

```java
class Solution {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode before = list1;
        for (int i = 0; i < a - 1; i++) {
            before = before.next;
        }
        ListNode after = before;
        for (int i = 0; i < b - a + 2; i++) {
            after = after.next;
        }
        before.next = list2;
        ListNode last = list2;
        while (last.next != null) {
            last = last.next;
        }
        last.next = after;
        return list1;
    }
}
```
