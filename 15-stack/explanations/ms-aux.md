[Stack](../README.md) | [Repository root](../../README.md)

# The auxiliary stack

## The idea

Two stacks grow and shrink together. The first holds the values in the order they arrived. The second holds, at every height, the smallest value at or below that height in the first stack, so its top is always the minimum of the whole stack.

## The rules

- A push writes the value on the value stack and writes the smaller of the value and the current minimum on the minimum stack.
- A pop removes the top of both stacks, so their heights never drift apart.
- `top` reads the value stack and `getMin` reads the minimum stack, and both are a single peek.
- An equal value is pushed on the minimum stack as well, because the minimum has to survive the pop of the equal value above it.

## Why it is easy to get wrong

The minimum stack is not a stack of distinct minimums. It has one entry per value, so a pop only needs one removal from each stack, and the two stay aligned without any bookkeeping about how many times a value appears.

## The cost

Two entries per value and one peek per query, so the time is constant for every operation and the space is twice the stack.

![Diagram: two stacks that grow together](../diagrams/ms-aux.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two stacks grow together"]
 A --> B["One holds the values"]
 B --> C["One holds the minimum so far"]
 C --> D["The top answers at once"]
```

</details>

