[Linked List](../README.md) | [Repository root](../../README.md)

# Three recursive forms and the loop

## The forms

- The plain recursion. The call reverses the rest and rewires its own node on the way back: the node after it points at it, and its own next reference is cleared. On the five node chain that is five calls, eight writes and a stack of five.
- The accumulator form. The call carries the reversed part in as an argument and puts its own node in front of it before recursing. On the same chain that is six calls, five writes and a stack of six, because it walks into the empty chain before it stops.
- The first k form. The same plain recursion with a counter that stops the rewiring after k nodes, and the node after those k is the one the last rewired node points at. On the five node chain with k of two that is two calls and two writes, and the three nodes after them are untouched.
- The loop of the previous lesson. Three references, one write per node, no stack at all. On the same chain it is five visits and five writes.

![Diagram: Three forms and the loop](../diagrams/rec-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three ways to write it"]
 A --> B["Unwind: two writes a node"]
 B --> C["Accumulator: one write a node"]
 C --> D["First k: a counter stops it"]
 D --> E["Java keeps every frame"]
```

</details>

## When each one is the right one

The plain recursion is the form to write when the problem is already written recursively, for example when a caller wants a returned pointer rather than a changed chain. The accumulator form is the form to write when the caller wants one write per node and does not care about one more frame, which is the case when the chain is short. The first k form is the form to write when a prefix has to be turned round and the rest left alone. The loop is the form to write when the chain can be long, because it is the only one of the four that does not put a frame on the stack for every node.

## What the forms agree on

All four answer the same values in the same order for a whole-chain reversal, and the tests check that on three hundred random chains. All four leave every node where it is in memory and change only the links, and all four answer a chain that ends on nothing.

## What the forms do not agree on

They do not agree on memory or on writes. The two full recursive forms cost a frame per node, the accumulator form costs one frame more than the plain one, and the loop costs none. The plain form writes twice per node and the accumulator form writes once. The page states the difference rather than calling one of them better: the recursion is shorter to read and the loop is safer on a long chain.
