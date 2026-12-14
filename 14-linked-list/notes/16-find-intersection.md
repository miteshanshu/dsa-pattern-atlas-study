[Linked List](../README.md) | [Repository root](../../README.md)

# Find Intersection

## The row and what it asks

This row is the sixteenth of the chapter and the tenth about moving along a chain. It is mapped to two techniques, Two-Pointer Switching and Length Alignment, because the same question has two honest answers and they cost differently.

The question is where two chains become one. Two chains arrive, each with its own nodes, and somewhere near the end they may share a tail. The answer is the first node that both chains hold, not the first equal value: two nodes with the same value are still two nodes.

That distinction is the whole difficulty. A value comparison answers the wrong question, and every route in this row compares node identity.

![Diagram: Two chains and one shared tail](../diagrams/16-find-intersection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two chains, one shared tail"]
 A --> B["Count both lengths"]
 B --> C["Advance the longer one"]
 C --> D["Walk both together"]
 D --> E["First equal node wins"]
```

</details>

## Why the two chains cannot be walked together from the start

If both chains have the same length, the walk is trivial: move both pointers one step at a time and the first time they name the same node is the answer.

The chains rarely have the same length. The longer one has extra nodes in front, so its pointer arrives at the shared tail later than the other pointer does, and the two never meet even though the tail is shared.

Both techniques are ways to fix that difference. One measures it and removes it before the walk. The other never measures it and lets the pointers arrive by a longer route.

## Route one: measure both lengths

Walk each chain once to count its nodes, then advance the pointer on the longer chain by the difference. Both pointers now have the same number of nodes left, so a single walk in step finds the join.

On the lesson chains, seven nodes and five nodes sharing a tail of three, the two counts cost twelve moves, the difference costs two more, and the walk costs two joint moves. The route takes eighteen moves and three comparisons and answers the node with value seven.

The cost is predictable: one traversal of each chain, then one walk. It is the route to reach for when the chains are stable and the lengths are cheap to take.

## Route two: let the pointers switch

The second route never measures anything. Put one pointer on each head and move both one step at a time. When a pointer falls off the end of its own chain, put it on the head of the other chain and keep going.

Each pointer now walks its own chain and then the other's, so both have walked the same total distance by the time they meet, and the first node they both name is the join.

On the same lesson chains the route takes eighteen moves and eleven comparisons, with two switches, and answers the same node.

## What the switching route really buys

It buys the length pass, and that is all. It does not save moves: on the lesson chains both routes cost eighteen moves.

On chains of equal length it is much cheaper, because there is no difference to measure: two chains of four nodes sharing a tail of two take four moves and three comparisons by switching, against twelve moves and three comparisons by alignment.

On chains of very different lengths it pays in comparisons instead, because each pointer walks the private part of both chains. That trade is the row's honest finding, and the [forms page](../comparisons/fi-forms.md) puts the two side by side.

## The edges

- No shared node: both routes answer nothing. Switching terminates because both pointers become null at the same time, after both have switched once.
- An empty chain: the answer is nothing, and the alignment route still counts the other chain first.
- One chain that is the other: the answer is the head, and both routes compare once.

## Where it goes wrong

- Comparing values instead of nodes, which answers the first equal value rather than the first shared node.
- Advancing the longer chain by the wrong difference, which leaves the pointers one step apart for the whole walk.
- Switching only one pointer, which breaks the equal-total-distance argument.
- Forgetting that a null pointer is a legal position, so the walk stops early.
- Walking a chain that has a loop, which never ends.

## What to read next

- [Why switching meets at the join](../explanations/fi-switch.md) proves the equal-distance argument.
- [What alignment promises](../explanations/fi-align.md) fixes the preconditions and the answer.
- [Two routes and their costs](../comparisons/fi-forms.md) compares them on measured numbers.
- [One intersection, call by call](../worked-examples/fi-ledger.md) walks the lesson chains pointer by pointer.
- [Practice](../problem-sets/fi-practice.md) holds two problems that align two sequences of different lengths.
- The shared guides [Two pointers that switch](../../patterns/two-pointer-switching.md) and [Length alignment](../../patterns/length-alignment.md) write each technique once for any structure.
