[Linked List](../README.md) | [Repository root](../../README.md)

# Three ways to answer the same question

## The forms

- Mark as you go. Give every node a visited flag and set it as you pass. The first node already marked is the start of the loop. It answers the question in one pass and needs one flag per node.
- Remember what you saw. Put every visited node into a set. The first node already in the set is the start of the loop. It also answers in one pass and needs one entry per node.
- Two rates. Walk with a tortoise and a hare. A meeting proves the loop and needs no storage beyond the two references.

![Diagram: Three forms](../diagrams/cyc-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Mark each node visited"]
 A --> B["Needs one flag per node"]
 B --> C["Store nodes in a set"]
 C --> D["Needs one entry per node"]
 D --> E["Two rates, no extra memory"]
 E --> F["One pass, one answer"]
```

</details>

## What separates them

The first two forms answer a slightly stronger question: they name the first node of the loop directly, without a second phase, because the first repeat they see is that node. The two-rate walk needs the second phase to name it. On a chain of a million nodes the first two forms need a million flags or a million set entries, while the two-rate walk needs two references.

The first form also changes the nodes, which matters when the chain is shared or when the same chain is checked twice. The set form leaves the nodes alone but pays for a structure whose size grows with the chain.

## Which one this row uses

This row uses the two-rate walk, because the question it asks is only whether a cycle exists and the row's guide is about the two-rate idea. The chapter's other chain rows keep using it for the same reason: it answers shape questions about a chain without touching the nodes and without storage that grows with the chain.
