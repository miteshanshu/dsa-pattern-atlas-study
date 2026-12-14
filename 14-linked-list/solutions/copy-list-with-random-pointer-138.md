[Linked List](../README.md) | [Repository root](../../README.md)

# LeetCode 138. Copy List with Random Pointer

Medium. Each node holds a value, a next reference and a random reference that may point at any node or at nothing. The question asks for a deep copy: brand new nodes, the same order, the same random targets, and no reference in the copy pointing at an original. The chain holds up to a thousand nodes.

## The examples

- Seven, thirteen, eleven, ten, one with random targets at none, zero, four, two and zero.
- One, one and two, one: two nodes whose random references point at the first and second respectively.
- Three, three, three with random targets at none, zero and none.

## The solution

Decide the structure first, then write references. One pass creates a copy of every node and records it against the original, a second pass sets each copy's next and random through that record. Nothing is guessed and nothing is shared, because every reference is looked up rather than reused.

![Diagram: Copy with random pointers](../diagrams/rm-solution-138.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One pass makes the copies"]
 A --> B["Second pass wires next"]
 B --> C["Same pass wires random"]
 C --> D["No copy points at an original"]
```

</details>

## What it costs

Two passes of the chain and one map entry per node, so time is linear and space is linear. A form that weaves the copies into the original chain uses no map and three passes; the map version is the one this row keeps because it makes the two passes explicit.

## How it relates to the row

This problem does not detect anything. It is the row's second half without the first: writing references deliberately, with the structure decided before the write. It is on this page because that separation is the row's real subject.

## Three hints

<details>
<summary>Hint one</summary>

Copying values into a new chain is easy. The hard part is that a random reference has to point at the copy of its target, not at the target.

</details>

<details>
<summary>Hint two</summary>

If you record every copy as you make it, the second pass can look up any target in constant time.

</details>

<details>
<summary>Hint three</summary>

Check the empty chain and a single node whose random points at itself; both are in the tests.

</details>

## The accepted source

The accepted source uses the two passes and a map from original to copy, and the suite checks the copy's values, its random indices, and that no node in the copy is a node of the original.
