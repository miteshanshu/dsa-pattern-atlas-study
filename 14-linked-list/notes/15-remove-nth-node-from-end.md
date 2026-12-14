[Linked List](../README.md) | [Repository root](../../README.md)

# Remove Nth Node From End

## The row and what it asks

This row is the fifteenth of the chapter and the ninth about moving along a chain. It is mapped to one technique, Two Pointers With Gap, and the whole lesson is in that word: two pointers, and the distance between them.

The job is a deletion by position counted from the wrong end. A chain has no back pointer, so the position cannot be counted from the end without first knowing where the end is. The row is about buying that knowledge without walking the chain twice: hold the second pointer exactly where it needs to be when the first one runs out.

The nodes are the ones already in the chain. Nothing is copied, so the answer is a chain of the same nodes with one reference changed, and the node that is dropped is simply no longer reachable.

![Diagram: Remove the n th node from the end](../diagrams/15-remove-nth-node-from-end.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Chain and n"]
 A --> B["Lead moves n plus one"]
 B --> C["Trail follows the lead"]
 C --> D["Trail sits before the node"]
 D --> E["Unlink trail next"]
```

</details>

## Route one: count the length, then walk

The obvious route is two passes. Walk once to count the nodes, which gives the length. The node to drop sits at position length minus n counting from the front, so walk a second time to the node before it and point that node past it.

It is correct and it is what most people write first. Its cost on the lesson chain, nine nodes with the third from the end removed, is fifteen pointer moves across two passes and one write.

The problem is the two passes. A chain that arrives from a stream, a file or a scanner can be read once and only once, and the length pass would consume it.

## Route two: hold a gap

The second route never asks for the length. Put a dummy node in front of the head, so that removing the head is the same write as removing anything else. Start the lead pointer at the dummy and move it n plus one steps. Then start the trail pointer at the dummy and move both together, one step each, until the lead leaves the chain.

When the lead is gone, the trail is standing on the node before the one to drop, whatever the length turned out to be. One write finishes the job.

The lesson chain takes sixteen moves and one pass. That is one move more than the two-pass route, which is the honest trade: the gap route buys a single pass with one extra pointer move.


## Why the gap has to be n plus one

The gap is set one node wider than the position, because the trail must stop *before* the node that is dropped. If the lead starts n steps ahead, the trail ends on the node to drop, and then the previous node is out of reach.

The proof is a count. After the lead has moved n plus one steps it is n plus one nodes ahead of the trail. Both then move together, so the distance never changes. When the lead falls off the end, the trail is n plus one nodes from the end, which puts its next node exactly n from the end.

That single sentence is the whole technique, and it holds for every n from one to the length.

## The edges are not special cases

The two edges that cost people the most are the head and the tail, and the gap handles both without a branch.

- When n equals the length, the lead runs off the end immediately, the loop never runs, and the trail is still on the dummy, so the head is dropped.
- When n is one, the loop runs to the end and the trail stops on the second to last node, so the tail is dropped.
- A single node chain with n equal to one leaves the dummy pointing at nothing, and the answer is an empty chain.


## Three forms of the same answer

The row compares three routes, all of which must agree: the two-pass walk, the gap, and a route that copies the values out, drops one and builds a fresh chain. The third is what a language without pointers forces you to do, and it writes a new node per survivor.

On the lesson chain the gap costs sixteen moves and one write, the two-pass route fifteen moves and one write, and the value route nine moves and eight writes. The value route looks cheapest in moves because reading an array is one move per value, and it is the most expensive in writes because every survivor is a new node.

The full comparison, and when each route is the right one, is on the [forms page](../comparisons/rn-forms.md).

## Where it goes wrong

- Advancing the lead n steps instead of n plus one, which leaves the trail on the node to drop and no way back.
- Advancing the lead but moving only one pointer in the loop, which changes the gap as the loop runs.
- Forgetting the dummy, which forces a separate branch for n equal to the length.
- Copying the next node's value over the node to drop and skipping it, which works for every position except the last node.
- Counting distinct values instead of nodes, so duplicates move the answer.

## What to read next

- [Why the gap holds the answer](../explanations/rn-invariant.md) states the count as an invariant.
- [What the operation promises](../explanations/rn-contract.md) fixes the range of n and what happens to the chain.
- [Three forms and their costs](../comparisons/rn-forms.md) puts the routes side by side.
- [One removal, call by call](../worked-examples/rn-ledger.md) walks the lesson chain pointer by pointer.
- [Practice](../problem-sets/rn-practice.md) holds two problems that hold two pointers a fixed distance apart on an array.
- The shared guide [Two pointers with a gap](../../patterns/fixed-gap-two-pointers.md) is the technique written once for any structure.
