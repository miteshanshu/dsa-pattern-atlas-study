[Linked List](../README.md) | [Repository root](../../README.md)

# Flatten Linked List

## The row and what it asks

This row is the twenty third of the chapter and the seventeenth about moving along a chain. The source maps it to the technique label Merge Sorted Lists / DFS, and the route it teaches is the depth first one: a chain whose nodes can carry a child chain has to become one flat chain, with every child run spliced in at the node that holds it and the walk carrying on after the child's tail.

The question is a multilevel chain, where a node may hang a whole chain off its child link, and the answer is the same nodes in one level, in the order a depth first walk reaches them. No value is copied out and no node is created. The child links are cleared as they are used, so the answer is a plain chain with no leftover edge into a level that is no longer separate.

![Diagram: Three levels spliced into one chain](../diagrams/23-flatten-linked-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three levels, twelve nodes"]
 A --> B["A child hangs under its node"]
 B --> C["Splice the child run in"]
 C --> D["Carry on after its tail"]
 D --> E["One flat chain"]
```

</details>

## Why depth first is the order the answer needs

A depth first walk reads a node, then everything hanging under it, then the node's next. That is the same order the flatten asks for, and it is not the order a level by level walk gives. The lesson chain of three levels and twelve nodes reads one two seven eight eleven twelve nine ten three four five six depth first, and one two three seven four eight five nine eleven six ten twelve level by level. Only the first is a flatten.

The lesson chain is the official shape of the multilevel problem: a top chain of one to six, a child run of seven to ten hanging under the two, and a second child run of eleven and twelve hanging under the eight. The two runs are the two splices the row has to make, and the twelve nodes are the same twelve at the end.

## What one splice does

A splice takes the node that holds a child and joins three things: the child run's tail to the node's next, the node to the child run's head, and the child link cleared. The child run is flattened first, by the same rule, so its tail is the last node of the deepest level under it.

That is five writes: one to clear the child link, two to join the tail to the next node, and two to join the node to the child head. On the lesson chain two splices cost ten writes and the whole flatten costs nothing else, because no other link has to change.

## Three ways to get there

The recursive route splices as it returns from each child run. The stack route keeps the node to resume at on an explicit stack, so the recursion becomes a loop with a pile of return points. The collect route reads the depth first order into a list first and then relinks every node in that order.

All three give the same chain, and they cost differently. On the lesson chain the recursive route makes ten writes, the stack route twenty five and the collect route twenty six. The recursive route is cheapest because the child run's own links are already in the right order and only the two joins are written; the stack route writes both links of every node as it goes, which is twelve prev writes and eleven next writes plus the two child clears; the collect route does the same and adds the closing null.

## What the walk has to keep true

- Every prev link points back at the node that points forward to it, which the tests check on every route.
- No child link survives, or the answer is not one level.
- Every node is still there, so the count before and after matches.
- The order is the depth first one, which is checked against an order read from the chain without touching a link.

## The shape of the work

- An empty chain or a single node: already flat, with no splice and no write.
- A chain with no child anywhere: flat already, and the recursive route writes nothing.
- One child run under the first node: one splice, and the answer is the child run followed by the rest.
- A child run under the last node: one splice, and its tail has no next to join to.
- Three levels: the inner splice happens first, and the outer one joins to the inner run's tail.
- A child run under every node: one splice per node, and the walk never returns to a node twice.

## Where it goes wrong

- Joining the node to the child but not the child's tail to the next, which cuts the rest of the chain off.
- Joining the tail to the next but not the node to the child, which leaves the child run unreachable.
- Forgetting to clear the child link, which leaves the answer looking flat while a level still hangs off it.
- Splicing before the child run is flattened, so the tail joined is the child's head and the deeper level is lost.
- Walking into the child without remembering the next node, which is what the stack route exists to avoid.
- Relinking level by level, which gives a flat chain in the wrong order.
- Rebuilding nodes, which copies the chain instead of flattening it.

## What to read next

- [Splicing a child run](../explanations/fl-route.md) takes the five write splice apart.
- [Keeping the return points](../explanations/fl-stack.md) turns the recursion into a loop.
- [Three routes and their costs](../comparisons/fl-forms.md) compares the three and shows the level by level order is not the answer.
- [One flatten, node by node](../worked-examples/fl-ledger.md) walks the lesson chain to the flat order.
- [Practice](../problem-sets/fl-practice.md) holds two problems that carry a value down a tree, without a chain.
- The shared guide [Merge Sorted Lists and Depth First Order](../../patterns/merge-sorted-lists-dfs.md) writes the technique once for any sequence.
- The earlier lesson [Flatten a Multilevel Doubly Linked List](../solutions/flatten-a-multilevel-doubly-linked-list-430.md) is the same problem in the chapter's own solution set.
