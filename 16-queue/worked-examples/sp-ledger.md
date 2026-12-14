[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Eight Nodes, Seven Roads

## The script

The graph has eight nodes and seven roads: a ring of five nodes numbered 0 to 4, a tail running 4 to 5 to 6, and node 7 with no road at all.

```
roads: 0-1, 1-2, 2-3, 3-4, 0-4, 4-5, 5-6
start: 0
```

The walk is written down pass by pass, the counters are read from the run itself, and the relaxation oracle runs beside it.

## Pass by pass

- The queue holds node 0, so the width is one. Taking it queues 1 and 4, both at distance 1.
- The queue holds 1 and 4, so the width is two. Taking 1 queues 2, and taking 4 queues 3 and 5, all three at distance 2.
- The queue holds 2, 3 and 5, so the width is three. Only 5 has an unseen neighbour, which is 6 at distance 3.
- The queue holds 6, so the width is one. Taking it finds nothing unseen, and the queue is then empty.

The order the nodes came out in is 0, 1, 4, 2, 3, 5, 6, and the distances are 0, 1, 2, 2, 1, 2, 3 for those nodes, with `-1` for node 7.

## What the counters say

- Seven enqueues and seven dequeues: node 0 and the six nodes it reaches, each queued once and taken once.
- Fourteen edges read, which is the seven roads counted from both ends.
- Four layers, with widths of one, two, three and one.
- A widest layer of three, which is the middle ring.
- Seven nodes reached, which matches the enqueues, the dequeues and the length of the order.
- The oracle's distances equal the walk's, and the oracle reaches them by sweeping the graph until a sweep changes nothing.

## The paths

- The path to 6 is 0, 4, 5, 6, which is four nodes and three roads, and 6's distance is three.
- Node 2 can be reached in two roads through 1, or in three through 4 and 3. The walk keeps the two-road route, so its path is 0, 1, 2.
- The path to 7 is nothing at all, because no road leads there and the walk never queued it.

## The start with no road

Starting from node 7 gives one layer of width one, no edge read and one node reached, which is 7 itself at distance zero. Its own path is the single node 7, and every other node stays unknown.

## The two problems, traced

The first problem asks for the fewest steps from an entrance to a border cell of a maze.

- On the first official maze the entrance has a border cell one step away and another two steps away, so the answer is one.
- On the second the entrance sits at the left end of a corridor of empty cells that runs to a border cell, so the answer is two.
- On the third the entrance is itself a border cell of a two-cell maze whose other cell is a wall, so there is no other border cell and the answer is `-1`.

The second problem asks how many one-letter changes turn one gene into another, using only genes from a bank.

- With the end gene in the bank and one letter away from the start, the answer is one.
- With two genes in between, the walk needs two changes, and the order of the bank does not matter because the layer decides.
- With an empty bank the end gene can never be used, so the answer is `-1`.

![Diagram: eight nodes and the roads between them](../diagrams/sp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Eight nodes, seven roads"]
 A --> B["Seven reached, one not"]
 B --> C["A path of three roads"]
```

</details>
