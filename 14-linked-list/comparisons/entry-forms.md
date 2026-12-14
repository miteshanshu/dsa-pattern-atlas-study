[Linked List](../README.md) | [Repository root](../../README.md)

# Three ways to find the entry

## The forms

- Mark as you go. Set a visited flag on each node and answer the first node already marked. It names the entry in one pass and needs one flag per node.
- Remember what you saw. Put each visited node in a set and answer the first node already in it. Same answer, one entry per node.
- Two phases, two references. Find the meeting, then walk one reference from the head and one from the meeting node. No storage, and the entry comes out of the second phase.

![Diagram: Three forms](../diagrams/ent-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Mark the first repeated node"]
 A --> B["One flag per node"]
 B --> C["Second phase, two references"]
 C --> D["No storage at all"]
 D --> E["Same entry, different cost"]
```

</details>

## What separates them

The first two forms name the entry directly and need storage that grows with the chain. The third needs two references and no storage, and it pays with a second pass over part of the chain. On a chain of a million nodes the difference is a million flags or entries against two references.

The first form also writes to the nodes, which matters when the chain is shared or when the same chain is checked twice.

## Which one this row uses

This row uses the two-phase form, because the question is about a chain's shape and the row's guide is about the arithmetic of the second phase. The chapter's other chain rows use it for the same reason: no storage that grows with the chain and no writes to the nodes.
