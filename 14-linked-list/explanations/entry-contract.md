[Linked List](../README.md) | [Repository root](../../README.md)

# What the entry call promises

## The contract

The finder takes a chain and answers the loop's first node, or nothing when there is no loop. It does not change the chain, does not allocate a node and does not read a value. The length call and the tail call answer numbers from the same walk, and each of them repeats the first phase so that it can be used on its own.

![Diagram: The contract](../diagrams/ent-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: a chain"]
 A --> B["No loop answers nothing"]
 B --> C["Meeting node is not the entry"]
 C --> D["Second phase returns the entry"]
 D --> E["Length and tail are separate calls"]
```

</details>

## Each call, exactly

- meetPoint answers the node where the two references met, or nothing when there is no loop.
- cycleStart answers the loop's first node, or nothing. It runs the first phase, then the second phase, and returns where they agree.
- tailLength answers the number of nodes before the loop, or zero when there is no loop. It is the second phase's step count.
- cycleLength answers the number of nodes in the loop, or zero when there is no loop.

The three derived calls repeat the first phase rather than sharing it, which costs a second walk and keeps each call usable alone. The demo's counters are per call for that reason.

## What the chain must be

The chain must be built from nodes that are real or nothing, and no reference may be changed while the walk runs. The call cannot tell a chain that ends from a chain whose last reference points at a node the program no longer owns, and it makes no attempt to check.
