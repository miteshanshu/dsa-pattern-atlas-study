[Queue](../README.md) | [Repository root](../../README.md)

# The Path Behind the Distance

## What has to be remembered

A distance is one number and a path is the list of nodes it is made of. Keeping a path per node would mean copying a list at every step, so the walk keeps one number per node instead: the node that queued it, which is called its predecessor.

## How a path is read back

- A node's predecessor is the node that first reached it, so it is always one road closer to the start.
- Following predecessors from a node moves closer every time, because each one came out in an earlier layer, so the walk back cannot loop.
- The walk back ends at the start, whose predecessor is none, and what it collected is the path written backwards.
- Reversing it gives the path in the order the roads are walked.

## Why the predecessor is enough

- Every predecessor is at one less distance, so the chain is a run of steps that each exist as a road.
- The chain holds as many roads as the distance, which is the fewest possible, so the path it spells is a shortest path and not merely a path.
- A node that was never reached has no predecessor, so it is given no path rather than an empty one, because an empty path would read as the start itself.

## What the numbers say

On the lesson the path to 6 is 0 to 4 to 5 to 6, which is four nodes and three roads, and 6's distance is three. Node 2 has two routes from the start, two roads through 1 and three through 4 and 3, and the path kept is the two-road one. Node 7 has no predecessor and no path. On the chain of five the path to the last node is the whole chain, and on the lone start the path to itself is the single node it is.

## Where it goes wrong

- Writing the predecessor of a node that has already been seen, which replaces the shorter route with a longer one.
- Reading the path without reversing it, which lists it from the target back to the start.
- Returning an empty list for a node that cannot be reached, which is a path of no nodes and reads as no path at all.
- Copying a list per node while the walk runs, which costs a copy per step for something one number per node already holds.

![Diagram: the predecessor walked back and reversed](../diagrams/sp-path.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Keep the node that found it"]
 A --> B["Walk back from the target"]
 B --> C["Reverse to read the path"]
```

</details>
