[Linked List](../README.md) | [Repository root](../../README.md)

# Clone Random Pointer List

## The row and what it asks

This row is the twenty fourth of the chapter and the eighteenth about moving along a chain. The source maps it to two technique labels, HashMap and Interleaving Nodes, and both are answers to the same awkwardness: each node of this chain carries a second link, a random one, that points at any node of the chain or at nothing, and a copy has to point at the copy of that node.

The question is a chain where every node holds a value, a next link and a random link, and the answer is a deep copy: new nodes with the same values, next links that follow the same order, and random links that land on the copy of the node the original's random link lands on. Not one node of the copy may be a node of the original, and not one random link of the copy may point into the original. Those two sentences are the whole difficulty. A plain copy is one walk and one write per node; the random links are what make a second pass necessary.

The row's own problem, 138 Copy List with Random Pointer, is already held in this chapter's solution set, so the practice slots go to two problems that walk links without cloning anything.

![Diagram: A value, a next and a random link](../diagrams/24-clone-random-pointer-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A value, a next, a random"]
 A --> B["The random points anywhere"]
 B --> C["A copy needs its own nodes"]
 C --> D["Random targets must be copies"]
 D --> E["Remember, or interleave"]
```

</details>

## Why a second pass is needed

A copy of a node can be made in one walk, but its random link cannot be wired on that same walk. When the walk reaches a node, the node its random link points at may not be copied yet, and even when it is, the walk has no way to find that copy from the original node unless something was remembered.

So either the walk remembers something, or the walk arranges the chain so that the copy is reachable from the original without a map. The first idea is the HashMap label: remember the original to copy pair for every node, and read it back when a random link is wired. The second is the Interleaving Nodes label: put each copy directly after its original, so the copy of any node is the original's own next link, and the random link can be read as random's next without remembering anything.

## The lesson chain

The chain has five nodes, values seven, thirteen, eleven, ten and one. Four of them carry a random link and one carries none: thirteen points back at seven, eleven points at one, ten points at eleven, and one points at seven. Written as value and the index its random link lands on, with minus one for no link, the chain reads:

```
7:-1  13:0  11:4  10:2  1:0
```

Four random links is enough to break every wrong route. A route that wires a random link to the original node passes a shape check and fails the disjointness check. A route that copies the random index but rebuilds the chain in a different order passes both and fails the shape check. The tests check all three: the shape, that no copy node is an original node, and that no random link of the copy leaves the copy.

## Three routes and what they cost

A pass is one walk over a chain and a write is one assignment to a link of a copy, which is the unit the ledger uses for the rest of the chapter.

- The map route walks once to copy the nodes and remember each original to copy pair, then walks again to wire both links from the map. Two passes, ten writes, five remembered pairs.
- The interleaving route walks once to weave a copy after every node, once to wire the random links from the neighbours, and once to split the two chains apart. Three passes, twenty five writes, nothing remembered.
- The scan route walks once to build the copies in a list, then for each node finds the position of its random target by scanning the original and again for its next. Eleven passes on five nodes, ten writes, nothing remembered, and the work grows with the square of the chain length.

The map route is the cheapest and the plainest. The interleaving route costs more writes and no memory, which matters when the chain is long and memory is short. The scan route is the one to recognize and reject: it is correct and it does not scale.

## What the copy has to keep true

- Every node of the copy is a new node, checked by comparing references rather than values.
- Every random link of the copy lands inside the copy, checked by walking the copy.
- The shape reads the same as the original's, with each value followed by the index its random link lands on.
- The original is untouched, which the interleaving route has to earn by splitting the two chains apart again.
- An empty chain answers an empty copy, and a single node whose random link points at itself answers one node pointing at itself.

## The shape of the work

- An empty chain: no nodes, no writes, and the answer is nothing.
- One node with no random link: one copy, one pass.
- One node whose random link points at itself: the copy's random link points at the copy, which is where a shallow copy would point at the original.
- A chain where every random link is empty: the second pass writes nothing.
- A chain where every random link points at the last node: the map route is unchanged, and the scan route pays the most.
- A chain long enough that remembering every pair is the largest thing in memory: the interleaving route is what the row offers instead.
