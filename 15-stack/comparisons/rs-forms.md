[Stack](../README.md) | [Repository root](../../README.md)

# Three Ways to Reverse a Stack

## The same result, three costs

Reversing a stack means the value at the bottom becomes the top. There are three routes, and they differ in what they are allowed to use and what they pay.

The recursive form uses the call stack and nothing else. A second structure with random access uses extra memory and is linear. A second stack alone does not work at all, which is the trap the row is built around.

## The recursive form

- No second structure; the call frames hold the values.
- One pop per value while peeling, and one insertion per value on the way back.
- Each insertion costs one pop and one push per value above the bottom.
- Time is quadratic in the number of values, and depth is the height of the stack.
- Correctness rests on the base cases: an empty stack in `reverse`, and an empty stack in `insertAtBottom`.

## The second-stack form

- Pop every value into a second stack, then pop every value back.
- That is two reversals, so the order is exactly what it was at the start.
- The route is worth stating in an interview because it looks right and is not.
- A third structure, or a list, is needed before the second stack can do anything useful.

## The list form

- Read the stack into a list, reverse the list, and write it back.
- Time is linear and the extra space is one entry per value.
- It is the form to use when the rules allow a second structure, which the row's own question does not.

## Counting the lesson three ways

Push `1`, `2`, `3`, then reverse:

- The recursive form pays three pops while peeling and three more while inserting, so six pops, three placements and a depth of three.
- The second-stack form pays three pops and three pushes, and the stack comes back as it was.
- The list form pays three reads and three writes, and the stack comes back reversed.

## Choosing between them

Choose the recursive form when the question forbids extra structures, or when the insertion at the bottom is wanted in its own right. Choose the list form when the rules allow extra space, because it is linear and simpler to reason about. Never choose the second-stack form alone for a reversal.

## What all three must keep true

- The values are the same before and after, only their order changes.
- A `peek` after the reversal returns what the original `pop` would have returned first.
- An empty stack stays empty and raises nothing.
- The size is unchanged by a reversal.

![Diagram: the call stack holds what a second stack would](../diagrams/rs-callstack.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One frame per value"]
 A --> B["Each frame keeps its own top"]
 B --> C["The deepest frame places first"]
 C --> D["Unwinding restores the order"]
```

</details>
