[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 725. Split Linked List in Parts

Medium. A list is split into k consecutive parts whose lengths differ by at most one, with the earlier parts never shorter than the later ones, and parts that have no nodes are empty. The official limits are up to a thousand nodes, values from zero to a thousand, and k from one to fifty.

## The examples

- The list one, two, three split into five parts answers one, two, three and two empty parts.
- The list one to ten split into three parts answers one to four, five to seven, and eight to ten.

## The solution

The length is counted first, because no part can be cut before the sizes are known. With a length and a k, every part takes the length divided by k nodes, and the first length modulo k parts take one more.

The cut is then one walk per part: the part keeps its first node, the walk moves to its last node, the last node's next reference is set to nothing, and the next part starts at the node that followed it.

The order of the work matters. Counting first turns a question about sizes into arithmetic, and the cuts afterwards are the same single write each that a removal uses.

## What it costs

One walk to count and one walk to cut, so two passes over the list, with no extra memory beyond the array of parts.

## How it relates to the row

This is the row's count without the circle. The length is the same number that ends every walk in a circular list, and the page says plainly that the fit is partial: nothing here is circular, and the shared idea is the count that has to come before any walk can stop.

![Diagram: The split](../diagrams/circle-walk-solution-725.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count the length"] --> B["Part sizes differ by at most one"] --> C["Cut after each part"] --> D["Empty parts stay null"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

The parts cannot be chosen one at a time without knowing how many nodes there are. Ask what one walk over the list buys, and what the two numbers length divided by k and length modulo k mean.

</details>

<details>
<summary>Hint 2</summary>

The earlier parts take the extra nodes. Ask how many parts take one more, and what a part of size zero looks like in the answer.

</details>

<details>
<summary>Hint 3</summary>

Cut each part by walking to its last node and setting that node's next reference to nothing, then continue from the node that followed it. Parts beyond the length are empty.

</details>

## The accepted source

The class is kept in the chapter at native/split-linked-list-in-parts/SplitList.java, and the judge adapter is judge/split-linked-list-in-parts/Solution.java.

```java
class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {
        int length = 0;
        for (ListNode node = head; node != null; node = node.next) {
            length++;
        }
        int base = length / k;
        int extra = length % k;
        ListNode[] parts = new ListNode[k];
        ListNode node = head;
        for (int part = 0; part < k; part++) {
            int take = base + (part < extra ? 1 : 0);
            if (take == 0) {
                parts[part] = null;
                continue;
            }
            parts[part] = node;
            for (int step = 1; step < take; step++) {
                node = node.next;
            }
            ListNode following = node.next;
            node.next = null;
            node = following;
        }
        return parts;
    }
}
```
