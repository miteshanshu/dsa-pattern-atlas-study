[Linked List](../README.md) | [Repository root](../../README.md)

# Why the back half is reversed

## The order the answer wants

The answer reads the first node, then the last, then the second, then the second last, and stops in the middle. Written as a pairing, it takes node i of the front half and node i of the back half read backwards.

A chain reads forwards only. So the route turns the back half round once, and after that both halves read forwards: the front in its own order, the back from the old last node towards the middle.

![Diagram: The pairing the answer wants](../diagrams/ro-half.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The answer takes last, then first"]
 A --> B["So the back half walks backwards"]
 B --> C["Reversing makes it walk forwards"]
 C --> D["Two pointers then interleave"]
```

</details>

## Where the middle lands, and which half is longer

The slow pointer takes one step for every two of the fast pointer, so the slow pointer is at the middle when the fast pointer cannot move.

- Odd length, five nodes: the fast pointer makes two double steps and the slow pointer lands on the third node, which is the middle. The front half is three nodes, the back half two.
- Even length, four nodes: the fast pointer makes one double step and the slow pointer lands on the second node. Both halves are two nodes.

The route cuts after the slow pointer, so on an odd length the middle node stays with the front half. That is why the merge ends differently for the two parities: on an odd length the front half has a node left over, and on an even length both halves run out together.

## Why the cut comes before the reversal

Reversing from the middle without cutting first would reverse the front half as well, because the middle node's next reference is the only thing that separates the halves.

Cutting first also makes the reversal terminate: the back half is a chain of its own that ends in nothing, so the reversal has a natural end and the front half is untouched.

## What the argument does not promise

It does not promise that the in place route writes less than copying the values out. On the five node chain it writes seven references against five for the array route, because the cut and each merge step write two references each.

What it promises is that no node is allocated and no value is copied: the chain is reordered in place, and the only memory the route needs is three pointers. The [forms page](../comparisons/ro-forms.md) measures the trade and the [merge page](ro-merge.md) shows the bookkeeping that keeps every node.
