[Linked List](../README.md) | [Repository root](../../README.md)

# The circle and the cut

## Two writes, whatever the length

The rotation is done by two writes, and neither of them depends on the length of the chain.

- The last node is pointed at the head, which closes the chain into a ring.
- The node before the new head is pointed at nothing, which opens the ring at the cut.

Everything else the route does is walking. That is the whole reason to learn this technique: a rotation of a chain looks like it should cost a rewrite per node, and it costs two writes.

![Diagram: Close the ring, then cut it](../diagrams/rt-circle.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Close the chain"]
 A --> B["Walk to the new tail"]
 B --> C["Cut one link"]
 C --> D["Two writes, any k"]
```

</details>

## Why closing the ring makes the wrap free

The nodes that fall off the end of the chain are exactly the nodes that have to come back at the front. Before the ring is closed, those nodes are the last ones in the chain and there is nothing after them. Once the last node points at the head, they are already joined to the front: walking past the old last node arrives at the head without any further write.

So the wrap is not a second step. It is what the first write creates, and the cut is what decides how much of the ring becomes the new chain.

## Where the cut lands

The cut lands on the node before the new head. Counting from the head, that is the node at length minus shift minus one steps, so the route walks that many times from the head and stops.

- A shift of three on seven nodes: three steps from the head, so the cut is after the fourth node and the answer starts at the fifth.
- A shift of one on seven nodes: five steps, so the cut is after the sixth node and the answer starts at the seventh.
- A shift of six on seven nodes: zero steps, so the cut is after the head itself and the answer starts at the second node.

The off by one is the whole difficulty of the route, and it is why the walk counts steps rather than nodes.

## Why the ring must not be left closed

A ring is not a chain. Every walk over the answer would never end, and every count would run forever. The second write is what makes the answer a chain again, and it is not optional: the route returns a chain, so the ring exists only between the two writes.

That is also the failure to look for in a broken implementation. A route that closes the ring and returns the new head without cutting produces an answer that prints the right first values and then never stops, which is why the tests compare the node count after the rotation with the count before it.

## What the two writes cost against the alternatives

The array route writes every value out, every value back and every node again, which is twenty one writes on the seven node chain. The three reversal route writes nineteen. The circular route writes two, and that number does not change with the length or the shift.

What the circular route spends instead is walking: nine moves against fourteen for the array route on the lesson chain, and twenty five for the reversal route. The [note](../notes/20-rotate-linked-list.md) has the full numbers.
