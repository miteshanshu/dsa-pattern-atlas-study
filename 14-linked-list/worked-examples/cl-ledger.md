[Linked List](../README.md) | [Repository root](../../README.md)

# The lesson chain, write by write

## The chain

Five nodes: seven, thirteen, eleven, ten, one. Four random links and one empty one. In the order the chain is walked, each node's random link lands on the index shown:

- seven: no random link
- thirteen: index zero, which is seven
- eleven: index four, which is one
- ten: index two, which is eleven
- one: index zero, which is seven

The shape string the tests compare is:

```
7:-1  13:0  11:4  10:2  1:0
```

## The map route

First pass: five copies, five pairs remembered. Second pass: for each original, two writes, one for the copy's next and one for the copy's random. Ten writes in total, five of them the random links.

The four random links resolve to the copies of seven, one, eleven and seven. The empty one writes nothing to a copy's random link, which is why the second pass counts ten writes and not five plus four.

## The interleaving route

Weave: five copies, ten writes, because each copy needs both of its links written as it is inserted. Wire: five writes, one per original with a random link, and the empty one is skipped. Split: ten writes, both chains rewired node by node.

Twenty five writes in three passes, and at the end the original chain reads exactly as it did at the start.

## The scan route

Build: five copies in a list, one pass. Then for each of the five originals, two scans of the original, one to find the next node's position and one to find the random target's position, each scan up to five steps. Eleven passes, ten writes, and the work is quadratic in the chain length.

![Diagram: The same five nodes at three prices](../diagrams/cl-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Five nodes, four randoms"]
 A --> B["Two passes, ten writes"]
 B --> C["Three passes, twenty five"]
 C --> D["Eleven passes, ten writes"]
 D --> E["No node is shared"]
```

</details>

## What the numbers say

- Two passes and ten writes is the map route, and the only thing it spends beyond the copy is five pairs.
- Three passes and twenty five writes is the interleaving route, and it spends nothing beyond the copy.
- Eleven passes and ten writes is the scan route, and the passes are what disqualify it.

The copy itself is five nodes on every route. What separates them is what they remember and how often they walk.
