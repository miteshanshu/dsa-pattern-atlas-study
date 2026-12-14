[Linked List](../README.md) | [Repository root](../../README.md)

# Keeping the Return Points

## Why a stack

The recursive route keeps the node to resume at in the call stack. Written as a loop, that pile of return points becomes an explicit stack: when a node has a child, the node's next is pushed and the walk steps into the child; when a run ends, the next resume point is popped.

The order the answer comes out in does not change. Only where the return points live changes, and with it the number of writes.

![Diagram: Push the next, step into the child, pop at the end](../diagrams/fl-stack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push the next node"]
 A --> B["Step into the child"]
 B --> C["Chain nodes as you go"]
 C --> D["Pop when a run ends"]
 D --> E["Nothing left to visit"]
```

</details>

## How the loop runs

The loop carries the node it is on and the node it chained last. Each step writes both links of the current node, then decides where to go next: into the child if there is one, pushing the next node first; forward if there is a next; and to the stack when the run ends.

Because every node is chained as it is visited, the route writes a prev link for every node and a next link for all but the last, plus one write for each child link it clears. On the twelve node lesson chain that is twelve prev writes, eleven next writes and two child clears, twenty five in all.

## What the stack holds

The stack holds the nodes to resume at, which are the nodes that had a child and a next. A node that had a child and no next pushes nothing, because there is nothing to come back to. That is why the count of pushes is not the count of children.

## Where the loop can go wrong

- Pushing after stepping into the child, which loses the next node.
- Popping when the run has a next node, which skips the rest of the run.
- Forgetting the last node's next, so the chain ends at a node that still points somewhere.
- Clearing the child link after pushing, so the child is walked twice.

## What it costs against the recursion

The stack route writes more because it writes both links of every node rather than only the joins. On the lesson chain that is twenty five writes against ten. It buys a loop with no recursion depth, which matters when a chain can nest deeper than the call stack allows.
