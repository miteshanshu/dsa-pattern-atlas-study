[Linked List](../README.md) | [Repository root](../../README.md)

# Two routes to the same cut

## The routes

- Entry first. Find the meeting, walk one reference from the head and one from the meeting node until they agree, then walk round the loop to the closing link. On the sample chain that is three walk steps after the detection.
- Length first. Count the loop's nodes, move one reference that far ahead of the head, advance both until they agree, then walk round to the closing link. On the sample chain that is seven walk steps.

![Diagram: Two routes](../diagrams/rm-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Entry first, then the cut"]
 A --> B["Three walk steps on the sample"]
 B --> C["Length first, then the cut"]
 C --> D["Seven walk steps on the sample"]
 D --> E["Same chain, one write each"]
```

</details>

## What separates them

Both routes write exactly once and produce the same chain, which the tests check by running both on every loop position and comparing the results. The difference is the work after detection: the entry route needs the tail's length, and the length route needs the loop's length before it can align anything.

## Which one this row uses

The row teaches the entry route as the main one, because it reuses the row before this one directly, and keeps the length route as the alternative that a reader will meet in older explanations. The comparison page says which costs more and why.

## What both of them refuse

Neither route touches a chain with no loop, and neither writes anything when it finds one. That is worth stating because a remover that writes on a straight chain would be changing data for no reason, and the demo's straight line prints zero writes to make the point.
