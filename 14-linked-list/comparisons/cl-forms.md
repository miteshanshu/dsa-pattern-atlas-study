[Linked List](../README.md) | [Repository root](../../README.md)

# Three ways to copy a random chain

## The three routes

- The map route remembers each original to copy pair and wires both links from the map. Two passes, ten writes, one entry per node.
- The interleaving route weaves the copies into the chain, wires the random links from the neighbours, and splits. Three passes, twenty five writes, no extra memory.
- The scan route builds the copies in a list and finds each random target by scanning the original for its position. Eleven passes on five nodes, ten writes, and time that grows with the square of the length.

## The numbers on the lesson chain

The chain is five nodes, values seven, thirteen, eleven, ten and one, with four random links. All three routes produce the same shape, `7:-1 13:0 11:4 10:2 1:0`, with no shared nodes.

- Map: two passes, ten writes, five remembered pairs.
- Interleaving: three passes, twenty five writes, nothing remembered.
- Scan: eleven passes, ten writes, nothing remembered.

![Diagram: Three routes to the same copy](../diagrams/cl-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three routes"]
 A --> B["Map of copies"]
 B --> C["Weave and split"]
 C --> D["Scan for the position"]
 D --> E["Same chain, different cost"]
```

</details>

## Reading the table as a trade

The map route spends memory to save writes. The interleaving route spends writes to save memory. The scan route spends time to save both, and that is the trade that does not hold: two passes over five nodes is eleven walks, and the same route on a thousand node chain is a thousand scans of a thousand nodes.

The two routes worth choosing are the first two, and the choice between them is one question: is a table of pairs affordable. In an interview it is, so the map route is the answer, and the interleaving route is the answer to the follow-up that asks for constant space.

## Which one to write first

Write the map route. It has one idea, it is hard to get wrong, and it shows the two passes plainly. Then say what the memory costs and offer the interleaving route, because the follow-up is almost always about memory.

The scan route is worth knowing for one reason: it is the route a first attempt usually lands on, and recognizing it as quadratic is faster than writing it.
