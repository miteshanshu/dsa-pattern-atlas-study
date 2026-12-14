[Linked List](../README.md) | [Repository root](../../README.md)

# The ledger of one removal

## The chain

Three, two, zero, minus four, with the last node pointing back at the second node. The loop holds three nodes and the tail holds one.

## The detection

Both references start on the three. The tortoise reaches the minus four after three steps and the hare, at twice the speed, arrives on the same node, so the walk reports a loop. The entry is then found by walking from the head and from the meeting node together: they agree on the two after one step.

![Diagram: The ledger](../diagrams/rm-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Chain three, two, zero, minus four"]
 A --> B["Loop at the second node"]
 B --> C["Entry is the two"]
 C --> D["The minus four points at it"]
 D --> E["Cut there: four nodes remain"]
```

</details>

## The cut

Starting at the entry, the two's next is the zero, the zero's next is the minus four, and the minus four's next is the two again. That last reference is the closing link, so it is set to nothing. One write, and the chain reads three, two, zero, minus four and ends.

The demo prints that line for every loop position. At the head the closing link is the minus four's, at the third node it is the zero's, and at the last node it is the minus four's again, because a loop at the last node is the node pointing at itself. Every case costs one write and leaves the same four values.

## The length route on the same chain

Counting the loop gives three. Moving a reference three steps ahead of the head puts it on the minus four, and advancing both until they agree brings them to the two after no further step, because the minus four's next is the two and the head's next is the two. The closing link is found from there and cut the same way. Seven walk steps against three, one write either way.

## The two practice problems

Neither problem removes a loop, and the practice page says so. Both are about pointer updates after a decision: 138 has to rebuild every next and random reference on brand new nodes, and 2807 has to insert a node between every pair of neighbours.
