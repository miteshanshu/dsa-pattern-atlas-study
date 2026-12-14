[Linked List](../README.md) | [Repository root](../../README.md)

# Why switching meets at the join

## The argument

Each pointer walks its own chain and then the other chain, and it never stops until the two pointers name the same node.

Suppose the first chain has a nodes before the join and the second has b, and the shared tail has c nodes. The first pointer walks a plus c nodes of its own chain, then b nodes of the other chain before reaching the join from the front. The second pointer walks b plus c of its own, then a of the other. Both totals are a plus b plus c, so both arrive at the join at the same moment.

That is the whole proof, and it never mentions which chain is longer.

![Diagram: Each pointer walks both chains](../diagrams/fi-switch.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pointer on each head"]
 A --> B["Both step one at a time"]
 B --> C["A pointer at the end switches"]
 C --> D["It continues on the other chain"]
 D --> E["The two meet at the join"]
```

</details>

## Why the null position matters

The argument needs the pointer to be allowed to stand on null, because that is where the switch happens. A pointer that falls off the end of its own chain is placed on the other chain's head, and the walk continues.

Two consequences follow. Two chains with no shared node still terminate: both pointers walk a plus b nodes and become null together, so the answer is nothing rather than an endless walk. An empty chain terminates immediately, because the pointer on it switches at once.

## What the argument costs

The argument is about distance, not about comparisons. The number of comparisons is the number of steps the slower pointer takes, which is a plus b minus the shared part, so unequal chains cost more comparisons than the alignment route does.

On the lesson chains, seven and five nodes sharing three, the switching route makes eleven comparisons where alignment makes three. The saving is the two length passes, and on equal-length chains that saving is the whole difference.

## The failure the argument catches

If only one pointer switches, the totals stop being equal and the two may pass each other without ever naming the same node. The tests check that both switches happen, by counting them: two switches on a pair with no shared node, which is the case where the argument is easiest to get wrong.
