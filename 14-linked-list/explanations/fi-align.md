[Linked List](../README.md) | [Repository root](../../README.md)

# What alignment promises

## The precondition

The route counts both chains, so both chains must end. A chain with a loop has no length, and the counting pass never finishes. That is the one precondition, and the tests never build a loop.

The route also needs the nodes to stay where they are while it runs: the counts and the walk are separate passes, and a chain that changes between them makes the difference wrong.

## The answer

The answer is the first node both chains hold, compared by identity. Two nodes with the same value are not the same node, and the route must not answer the first equal value.

![Diagram: Measuring the difference first](../diagrams/fi-align.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Length of first and second"]
 A --> B["Drop the difference"]
 B --> C["Both start level"]
 C --> D["One walk to the join"]
```

</details>

## The steps and the cost

- Count the first chain: one move per node.
- Count the second chain: one move per node.
- Advance the longer chain by the difference: one move per node of the difference.
- Walk both in step until they name the same node: two moves per step.

On the lesson chains that is twelve moves to count, two to align, and four in the walk, which is eighteen moves, with three identity comparisons.

The cost is linear in the total length and it is spent in three separate places, which is what makes the route predictable and also what makes it need three passes over the data.

## What it promises that switching does not

The number of comparisons is small and it does not depend on the length difference: it is the length of the shorter chain's walk, which is the shared part plus the shorter private part.

That is why alignment is the route to choose when the chains are long and the difference is large, and why switching wins when the chains are the same length.
