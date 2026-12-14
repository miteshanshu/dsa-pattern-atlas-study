[Linked List](../README.md) | [Repository root](../../README.md)

# Reverse Recursively

## The row and what it asks

This row is the eighth lesson of the chapter and the second about turning a chain round. The source row is Reverse Recursively with one technique, Recursive Pointer Reversal. The previous lesson kept three references in a loop; this one keeps no reference at all and lets the call stack hold them instead.

## The shape of the recursion

One call takes one node. If the node is nothing, or its next reference is nothing, the call answers the node and stops: that is the last node, and it becomes the new head. Otherwise the call reverses the rest of the chain first, and only when that answer comes back does it repoint the current node: the node after it now points back at it, and its own next reference is set to nothing.

The two writes happen on the way back, not on the way down. That is the whole difference from the loop: the loop knows the node before it because it carried it, and the recursion knows the node after it because that node is the frame it is returning from.

## One chain, three forms

The demo runs three forms on the chain three, one, four, one, five, and every number below is printed by it.

- The plain recursion. Five calls, eight writes and a deepest stack of five. The eight writes are two per node for the four nodes that have a node after them, and the last node writes nothing.
- The accumulator form. Six calls, five writes and a deepest stack of six. It carries the reversed part into each call instead of waiting to unwind, so it writes once per node, and it pays one more call because it walks into the empty chain before it stops.
- The first k form. Two calls and two writes for the first two nodes, and the rest of the chain stays attached where it was. A count of zero or one makes one call and writes nothing.

A single node makes one call and writes nothing, and the empty chain makes one call, answers nothing, and writes nothing. The empty chain costing a call is worth remembering: the recursion always reaches nothing before it stops.

![Diagram: The recursive unwind](../diagrams/08-reverse-recursively.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reach the last node"]
 A --> B["Unwind one frame at a time"]
 B --> C["Point the next node back"]
 C --> D["Clear the old next"]
 D --> E["The last node is the head"]
```

</details>

## The stack is the cost

The plain recursion and the accumulator form both keep a frame for every node, so a chain of ten thousand nodes needs ten thousand frames. Java does not turn the accumulator form into a loop, and the demo shows it: the accumulator form is one frame deeper than the plain one, not one frame shallower. The form saves writes, not memory.

This is the honest difference between the two lessons. The loop of the previous lesson uses three references and no stack, and the recursion of this one uses no references and a stack as deep as the chain. A chain long enough will overflow the stack in either recursive form, and no amount of rewriting the recursion will change that in Java.

## What the row does not promise

It does not promise a cheaper reversal: the recursion visits every node once and writes at most twice per node, exactly as the loop does. It does not promise constant space, and it says plainly that the stack is the length of the chain. It does not create a node, does not sort, and does not say anything about a chain that is shared or circular.

## Where the numbers come from

The demo prints every number above and the official examples of the three practice problems. The tests check the calls, the writes and the deepest stack call by call, and an array reference agrees with the chain on five families of two hundred random rounds of the plain recursion, the accumulator form, the first k form, the digit addition, the reordering and the tree flattening. The standalone natives pass 2,000 checked cases from a separate harness, and every reordered chain is checked to end on nothing.
