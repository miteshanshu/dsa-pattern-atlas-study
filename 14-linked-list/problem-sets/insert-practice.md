[Linked List](../README.md) | [Repository root](../../README.md)

# The practice route

## Three problems, one join

The three problems on this page each join a chain to another chain. The first joins a whole list into the middle of another, the second joins a child chain between a node and its successor, and the third joins a value into several sorted layers at once. None of them is an Easy problem, and the page says why rather than reaching for one.

![Diagram: The practice route](../diagrams/insert-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Join a chain into a chain"] --> B["1669: two walks, two joins"] --> C["430: a child chain and its tail"] --> D["1206: a join per layer"] --> E["Each checked against an independent reference"]
```

</details>
## Medium: 1669, Merge In Between Linked Lists

Two lists are given, with positions from a to b in the first. Those nodes are removed and the whole second list takes their place. The work is two walks: one to the node before the place, one from there to the node after the removed stretch, and then two joins. On the first official case the answer is ten, one, thirteen, then the three values of the second list, then five.

The page states its method: the joins are checked against an array built by copying the untouched prefix, then the second list, then the untouched suffix, on two hundred random pairs.

## Medium: 430, Flatten a Multilevel Doubly Linked List

Each node carries a child reference that may hold another doubly linked list of the same kind. Flattening puts every child chain directly after its parent node and before that node's successor, and clears every child reference. The work is the same two joins at every level, with the tail of the child chain needed as well, and it is the clearest case in this chapter of an insert into the middle that moves more than one reference.

The page states its method: the recursive splice is checked against an independent flatten that keeps a stack of the successors it postponed, on two hundred random multilevel lists.

## Hard: 1206, Design Skiplist

A skiplist is a stack of sorted chains, each a layer over the one below, with a search that drops a layer whenever the next node is too large. Adding a value joins it into every layer it reaches; erasing a value removes it from every layer it appears in. The row's own class keeps the layers as arrays of nodes and picks a height from a fixed seed, so the same calls always build the same structure and the counters can be checked.

The page states its method: the class is checked against a count of the values present, on the official example, on duplicates, and on two hundred random sequences of adds, erases and searches.

## What the three do not do

None of them is solved by copying the lesson class. The first walks two positions and joins a list, the second splices at every level and needs the child's tail, and the third keeps layers and removes a tower rather than one node. The solutions on the following pages are original and written for this row. No online verdict is claimed for any of them; they are checked against the official examples and against independent references, which each page describes.

## How to work through them

Start with 1669 and write down the two positions before writing any code: the node before the place and the node after the removed stretch. Then do 430 and note that the child's tail is needed before the join can be written. Leave 1206 last, and before reading the solution ask why one layer is not enough and what a duplicate value does to a tower.
