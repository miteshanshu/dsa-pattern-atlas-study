[Linked List](../README.md) | [Repository root](../../README.md)

# Why the two walks meet at the entry

## The claim

Let the tail hold t nodes before the loop and let the loop hold m nodes. At the meeting, the tortoise has walked t plus r steps for some r between zero and m minus one, and the hare has walked twice as many. Their difference is a whole number of turns round the loop, so t plus r is congruent to zero modulo m once the hare's extra turn is accounted for.

Now put one reference on the head and one on the meeting node. Both are t steps from the entry: the head is t steps before it by definition, and the meeting node is t steps after it, counting forward round the loop. Advancing both one step at a time keeps them the same distance apart, so they arrive at the entry on the same step.

![Diagram: The invariant](../diagrams/ent-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Tail of t nodes, loop of m"]
 A --> B["Meeting after t plus r steps"]
 B --> C["Both stand t steps before entry"]
 C --> D["Head is t steps before entry"]
 D --> E["Walking both meets at entry"]
```

</details>

## What each call assumes

- The first phase ran to a meeting, so a loop exists. Without a meeting there is no entry and the call answers nothing.
- The two references advance one step each in the second phase. Advancing them at different rates breaks the argument, because the equal-distance claim only holds while they move together.
- Node identity is what is compared. A value that appears twice on the chain is not a loop, and the row's tests include a chain of three nodes that all hold three and answer no.
- The chain is not changed while the walk runs. The second phase reads next references it did not read in the first phase.

## Why the step count is the tail's length

The second phase's step count is t, which is the number of nodes before the entry. The demo prints it for every loop position on the four node chain: none at the head, one at the second node, two at the third, three at the last. That count is the cheapest way to see the claim holding on real numbers rather than in an argument.
