[Queue](../README.md) | [Repository root](../../README.md)

# Distances From One Start

## What a distance is here

A road has no length, so a path's length is the number of roads in it, and a node's distance is the smallest number of roads between the start and that node. Distance zero is the start itself, distance one is every node beside it, and distance k is every node that needs exactly k roads.

## Why the first arrival is the fewest

- The queue takes nodes in the order they were queued, and everything queued during one pass is at the same distance, so the passes come out in increasing distance.
- Everything taken in a pass can only reach nodes one step further out, so the frontier moves outward a step at a time and never skips a step.
- So when a node is reached for the first time, the node reaching it is at the smallest distance that could reach it, and every later arrival is at least as far.
- That is why a distance is written once, when the node is queued, and never lowered afterwards.

## What the counters show

- One enqueue per node queued, which is one per node reached, because the start is queued once and every other node is queued the moment it is first seen.
- One dequeue per node taken, which ends equal to the enqueues.
- One edge read for every road end of every node taken, so the roads of the reached part are read twice, once from each end.
- One layer per pass, with its width, which is where the widest layer comes from.

## What the numbers say

On the lesson the four passes have widths of one, two, three and one, so there are four layers and the widest is three. Seven nodes are reached, so there are seven enqueues and seven dequeues, and those seven nodes hold fourteen road ends between them, so fourteen edges are read. The eighth node has no road, so it adds nothing to any count and keeps the unknown distance.

## Where it goes wrong

- Lowering a distance that has already been written, which a queue never needs and which turns the walk into something slower.
- Marking a node when it is taken rather than when it is queued, so two neighbours of one node queue it twice and the counts stop matching.
- Counting passes instead of reading distances, which gives the same answer on a chain and a wrong one on a graph with a node that has no road.
- Reporting the distance of a node never reached as a large number rather than as unknown, which hides that no path exists.

![Diagram: each layer one road further out](../diagrams/sp-distances.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Distance zero at the start"]
 A --> B["Each layer adds one"]
 B --> C["The first distance is kept"]
```

</details>
