[Stack](../README.md) | [Repository root](../../README.md)

# The Stack Holds What Is Still To Visit

## The shape

`IterativeDfs` keeps one `ArrayDeque` per walk and counts three things: the pushes, the pops and the visits, plus the deepest the stack ever got. A node goes on the stack when it is discovered and comes off when it is visited, so the stack always holds nodes that have been found but not yet read.

That is exactly what a recursive walk keeps in its frames. The difference is where the memory lives: call frames are limited by the thread's stack, and a `Deque` grows until the heap runs out, which is why a chain of a hundred thousand nodes is a problem for the recursion and not for this form.

## A walk, step by step

- Push the root. The stack holds one node.
- Pop the top and record its value. This is the visit.
- Push its children, right first and then left, so the left child is on top.
- Repeat until the stack is empty.

Nothing marks a node as seen, because a tree has one path to every node. A graph does, which is why the graph walk in the same class keeps a `boolean` array and marks a node when it is pushed rather than when it is popped: marking on the push is what stops the same node being queued twice.

## Why the children go on in reverse

The stack hands back the last value pushed. To visit the left child before the right one, the right child has to go on first, so it ends up underneath. For an n-ary node with a list of children, the loop runs from the last child to the first for the same reason.

Getting this backwards is the single most common mistake in the whole technique: the walk still visits every node, so it looks right on a count, and the order is mirrored.

## The cost

Every node is pushed once and popped once, so the time is linear in the number of nodes. The space is the deepest the stack gets, which is the height of the tree for a balanced one and the node count for a chain. Both are smaller than the recursion's cost in practice, because the frames here hold a reference and an integer rather than a whole call.

## Where it goes wrong

- Pushing the left child before the right, which visits the tree mirrored.
- Marking a graph node when it is popped instead of when it is pushed, which lets the same node sit on the stack several times.
- Forgetting the empty tree, which pushes a null and fails on the first pop.
- Reading the stack's size at the end as the depth, when the depth is the maximum it ever reached.
- Treating the stack as a queue by removing from the tail, which gives breadth first and a different order.


![Diagram: one push, one pop, one visit](../diagrams/idf-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push the root"]
 A --> B["Pop the top and visit it"]
 B --> C["Push its children"]
 C --> D["The stack holds the rest"]
```

</details>
