[Linked List](../README.md) | [Repository root](../../README.md)

# What the removal promises

## The contract

The remover takes a chain, finds the loop if there is one, cuts the closing reference and answers the loop's first node, or answers nothing when there is no loop. It writes at most one reference and it keeps every node.

![Diagram: The contract](../diagrams/rm-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: a chain"]
 A --> B["No loop answers nothing"]
 B --> C["Removal writes one reference"]
 C --> D["Every node stays in the chain"]
 D --> E["The entry is returned"]
```

</details>

## Each call, exactly

- hasCycle answers a boolean and writes nothing.
- entry answers the loop's first node, or nothing.
- loopLength answers the loop's node count, or zero.
- removeByEntry finds the entry, walks round the loop to the closing link, cuts it and answers the entry.
- removeByLoopLength measures the loop, aligns two references to reach the entry, then cuts the closing link the same way.

The write counter is per call, and the demo prints it so that a reader can see the row's central claim as a number: one write when there is a loop and none when there is not.

## What the chain must be

The chain must be walked from its head, which is the only way to reach the loop. A chain whose loop is reachable only from some other node is not a chain this row can help with, and a caller that hands over the loop's middle as if it were a head will get an answer about the wrong shape.
