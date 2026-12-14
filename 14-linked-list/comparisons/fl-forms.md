[Linked List](../README.md) | [Repository root](../../README.md)

# Three Routes and Their Costs

## What is being compared

The same twelve node lesson chain, flattened three ways: by recursing into each child run, by keeping the return points on a stack, and by reading the depth first order into a list and then relinking the nodes in that order. All three give one flat chain and the same order.

![Diagram: Three routes, one order](../diagrams/fl-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three routes"]
 A --> B["Recurse into the child"]
 B --> C["Keep a stack of returns"]
 C --> D["Collect then relink"]
 D --> E["Same order, costs differ"]
```

</details>

## The three routes

- The recursive route splices as each child run returns. It writes the child clear, the tail join and the node join, and leaves every other link alone.
- The stack route walks the chain once, chaining each node as it visits it and pushing the node to resume at. It writes both links of every node.
- The collect route reads the order first, then relinks every node in that order and closes the last next.

## The costs on the lesson chain

- Recursive: ten writes and twelve visits. Two splices at five writes each, and no other link touched.
- Stack: twenty five writes and twelve visits. Twelve prev writes, eleven next writes, two child clears.
- Collect: twenty six writes and twelve visits. The same links as the stack, plus the closing null.

The recursive route is the cheapest because a child run's internal links are already in the order the answer wants. The other two rewrite links that were already correct.

## Why the stack route still exists

The recursive route's cost is paid in call stack depth, which is the nesting depth of the chain. A chain nested a few thousand levels deep would run out. The stack route keeps the same order with a heap stack and pays for it in writes.

## The order a level by level walk gives

Walking level by level, chaining every node and queueing its next and its child, gives a flat chain too, and the wrong one: one two three seven four eight five nine eleven six ten twelve instead of one two seven eight eleven twelve nine ten three four five six.

The chain is flat and every link is consistent, which is exactly why the order has to be checked against the depth first order rather than against the shape of the links.
