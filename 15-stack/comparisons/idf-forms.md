[Stack](../README.md) | [Repository root](../../README.md)

# Recursion, a Stack and a Queue

## The same walk, three containers

Depth first can be written with the call stack, with an explicit stack, or not at all. The three forms differ in what they cost and in what they can survive, not in the order they produce.

## The recursive form

- The pending work is the call stack, one frame per node.
- The code is three lines and reads like the definition of the order.
- The depth is limited by the thread's stack, so a chain of a hundred thousand nodes overflows it.
- The counts of pushes and pops are invisible, which makes the cost hard to teach from the code.

## The explicit stack form

- The pending work is a `Deque`, so the memory is heap memory and the depth is limited by the heap.
- The order is decided by where the recording happens and in which order children are pushed, which makes the mechanism visible.
- The counts are exact and can be reported, which is what this row's stats do.
- The code is longer, and the mirrored order is easy to write by accident.

## The queue form

- A queue hands back the oldest waiting node, so the same loop gives breadth first.
- The order is level by level, which is a different question and a different answer.
- The memory is the widest level rather than the deepest path, which is worse on a wide tree and better on a deep one.
- Nothing about the code changes except which end is taken from, which is the clearest demonstration that the container decides the order.

## Counting the lesson three ways

On the nine node lesson tree:

- The recursion makes nine calls and returns nine times, and the deepest chain of frames is four.
- The explicit stack makes nine pushes and nine pops, and the stack never holds more than three nodes, because siblings wait together.
- A queue would hold at most four nodes at once, the widest level, and would answer level by level instead.

## Choosing between them

Choose the recursion when the depth is bounded and the code should read like the definition. Choose the explicit stack when the depth is unknown, when the order has to be built from pushes and pops, or when the walk has to pause and resume, which a frame cannot do. Choose the queue when the question is about levels rather than paths.

## What all three must keep true

- Every node is visited exactly once.
- The parent is visited before its children in preorder and after them in postorder.
- The answer for an empty tree is empty, not an error.
- The order is reproducible, so the same tree always gives the same answer.


![Diagram: recursion, a stack and a queue](../diagrams/idf-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Recursion uses the call stack"]
 A --> B["An explicit stack does the same"]
 B --> C["A queue would give breadth first"]
 C --> D["The order is the difference"]
```

</details>
