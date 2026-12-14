[Stack](../README.md) | [Repository root](../../README.md)

# The chain stack, link by link

## The head is the top

A chain stack holds one reference, the head, and the head is the top of the stack. A push makes a node whose next reference is the old head and then makes that node the head. A pop reads the head's value and moves the head to the head's next node.

Two writes for a push and one for a pop, and neither depends on how many values are held. There is no block, so there is nothing to grow and nothing to copy, and the stack is never full.

## Why two writes and not one

The two writes are the new node's link and the head reference. The order matters: the node's link is set first, pointing at the old head, and only then does the head point at the new node. Written the other way round, the head would point at a node whose link was not yet set, and the rest of the chain would be unreachable.

A pop is one write because the value is read first and the head then moves along. The popped node is not deleted, it simply stops being reachable from the stack, which is what a chain means by removal.

![Diagram: The chain, the head and the two writes](../diagrams/st-linked.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A chain whose head is the top"]
 A --> B["Push writes two links"]
 B --> C["Pop moves the head"]
 C --> D["No copying at all"]
 D --> E["One node per value"]
```

</details>

## What the chain does well

The chain never copies. A push allocates one node and writes two links, whatever the stack already holds, and the total work of a hundred pushes is exactly a hundred times that. There is no moment where two structures exist, and no operation whose cost depends on the size.

It also grows one value at a time, so a stack that never holds more than a few values never reserves room for more. The array pays for its capacity in advance and the chain pays for its nodes as they arrive.

## What it pays

A node is larger than a slot, because it holds a link as well as a value, and the values are scattered rather than contiguous, so walking them is slower than looping over a block. On the six operation lesson the chain writes nine times where the array writes four, and it holds four nodes for three values.

That is not a defect, it is the trade: the chain buys the absence of copying with more writes and more memory per value.

## When to choose it

Choose the chain when a copy is unacceptable, which is the case when the stack is large enough that doubling it would need a block nobody wants to allocate, or when the values must not move because something else refers to them.

Choose the array in every other case. The comparison page in this chapter puts the two side by side on the lesson and on two hundred operations, and the numbers are the argument rather than the opinion.

## What the tests check

The tests run both implementations on the same script and compare every answer and the final contents against a library deque, on the lesson and on two hundred random scripts. They also check the chain's own costs, two writes per push and one per pop, and that an empty chain refuses a pop and a peek.
