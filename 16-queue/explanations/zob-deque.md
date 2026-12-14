[Queue](../README.md) | [Repository root](../../README.md)

# Where a Step Goes

## What the deque holds

The deque holds node labels and nothing else, because a label finds the node's distance, its settled flag and its roads in the tables kept beside the deque. That is the same split the chapter's other rows make: the container moves small numbers, and the state that changes on every step stays in one place.

## Why a free step joins the front

- A free road costs nothing, so the node it reaches is exactly as far from the source as the node that reached it.
- The front of the deque is where the current distance ends, so a node of the same distance belongs there.
- Putting it at the front means it is taken before any node that costs one more, which keeps the deque ordered by cost without a comparison.
- A paid road costs one, so its node belongs behind everything at the current distance, which is the back.

## Why the order cannot break

- The deque only ever holds nodes of two costs, the cost of the node just taken and that cost plus one.
- Every push goes to one of those two ends, and nothing is ever inserted in the middle.
- A node that is taken with a higher cost than its own is already settled, and the walk skips it.
- So the costs of the pops rise by at most one at a time and never fall, which is the property a heap would otherwise have to maintain.

## What the counters show

- One push at the front per free road that improved a distance.
- One push at the back per paid road that improved a distance.
- One pop per entry, which is one per settled node plus one per stale entry.
- One road end read per settled node's degree, split by cost.

## What the numbers say

On the lesson the walk settles six nodes and pushes seven entries, three at the front and four at the back, and the seventh pop is the stale entry for node `2`. The road ends read are fourteen, six of them free and eight paid, which is the degree sum of the six nodes: two, three, three, two, three and one.

## Where it goes wrong

- Pushing every neighbour at the back, which is the breadth-first walk and gives a paid distance to a node a free road had already reached.
- Pushing at the front without testing whether the road improved anything, which grows the deque without bound.
- Marking a node as settled when it is pushed, so the free road that would have improved it is ignored.
- Comparing a node's distance with the distance of the node that reached it instead of with its own stored distance.
- Reading the front without skipping a settled node, so the same roads are read twice and the counters stop balancing.

![Diagram: the front for free, the back for paid](../diagrams/zob-deque.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the front node"]
 A --> B["Free road to the front"]
 B --> C["Paid road to the back"]
```

</details>
