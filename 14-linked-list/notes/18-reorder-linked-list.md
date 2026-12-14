[Linked List](../README.md) | [Repository root](../../README.md)

# Reorder Linked List

## The row and what it asks

This row is the eighteenth of the chapter and the twelfth about moving along a chain. It is mapped to one technique, Middle + Reverse + Merge, and that is exactly what it teaches: find the middle, cut the chain there, reverse the back half, then interleave one node from each half.

The question is the order one, last, two, second last, three, and so on to the middle. On an array it is a walk from both ends. On a chain the back half has to be walked backwards, and a chain only walks forwards, so the back half is reversed first.

This chapter already holds the same problem by another route. The recursion lesson solved it by unwinding to the last node and pairing on the way back, and that page says the iterative walk with a reversed second half is the constant space alternative with more code. This row writes that alternative and measures it.

![Diagram: Three steps to the reordered chain](../diagrams/18-reorder-linked-list.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A chain to reorder"]
 A --> B["Find the middle"]
 B --> C["Cut and reverse the back half"]
 C --> D["Merge one from each half"]
 D --> E["Stop when the back half ends"]
```

</details>

## Why the back half is reversed

The answer takes the last node second, the second last fourth, and so on. Those nodes are at the end of the chain, and nothing walks backwards, so the route turns the back half round once and then reads it forwards like the front half.

After the reversal the chain has two halves that both walk forwards: the front half in its own order, and the back half from the old last node to the middle. Interleaving them produces the answer.

## The three steps, with their costs

On the five node chain one, two, three, four, five, the demo prints these numbers and the tests assert them.

- Find the middle: two double steps of a fast pointer against one of a slow pointer, which costs four moves and leaves the slow pointer on the third node.
- Cut and reverse: one write to cut, then one write and one move per node of the back half, which is two nodes here.
- Merge: two writes and two moves per pair, until the back half runs out.

The whole route costs ten moves and seven writes and answers one, five, two, four, three.

## What the copying routes cost

Two other routes answer the same order and the row measures them, because the obvious guess is that the in place route writes least. It does not.

- The array route reads the chain once and rebuilds it in the new order: ten moves and five writes, plus five new nodes.
- The stack route counts the chain, cuts it and pushes the back half, then merges from the stack: twelve moves and five writes, plus two references.

So on this chain the in place route writes more than either copying route, seven against five, and what it saves is the allocation. The [forms page](../comparisons/ro-forms.md) sets the three side by side.

## The edges

- One node: handed back untouched, with no moves and no writes.
- An empty chain: the same, and the answer is the empty chain.
- Two nodes: three moves and four writes, because the cut, the reversal and both merge writes all happen.
- An even length: both halves come out the same length, so the last pair empties both and the merge ends when the front pointer runs out.
- An odd length: the front half has one node more, and the merge ends with the front pointer on the last node, which the cut already closed.

## Where it goes wrong

- Merging without saving both next references first, which loses the rest of one half.
- Merging before cutting, which leaves the last front node pointing into the back half and turns the chain into a loop.
- Cutting at the middle instead of after it, which drops the middle node from both halves.
- Reversing the front half instead of the back half, which produces the mirror of the answer.
- Treating the middle walk as a length count, then walking again to find the middle, which pays a pass for nothing.
- Reusing the recursion route's cursor state in the iterative one, which needs no shared cursor at all.

## What to read next

- [Why the back half is reversed](../explanations/ro-half.md) proves the pairing and settles which half is longer.
- [The merge that cannot lose a node](../explanations/ro-merge.md) writes the pointer bookkeeping that keeps every node.
- [Three routes and their costs](../comparisons/ro-forms.md) compares them on measured numbers.
- [One reorder, call by call](../worked-examples/ro-ledger.md) walks the five node chain step by step.
- [Practice](../problem-sets/ro-practice.md) holds two problems that interleave and reverse without a chain.
- The shared guide [Middle, reverse, merge](../../patterns/middle-reverse-merge.md) writes the technique once for any chain.
- The recursion lesson's [143 Reorder List](../solutions/reorder-list-143.md) is the same problem by the unwind, for comparison.
