[Trees](../README.md) | [Repository root](../../README.md)

# Two ways to the same ancestor

| | Recursion | Parent map |
| --- | --- | --- |
| Walks | down | up |
| Needs | nothing extra | a map of parents |
| Per query | one full walk | two climbs |
| Best when | one query | many queries |

## What stays the same

Both answer with a node, both treat a node as a descendant of itself, and both cost one visit per node the first time. The [ledger](../worked-examples/lca-ledger.md) walks one tree through them.

## What changes

The recursion carries the answer back up the call stack and needs no memory of its own. The parent map pays a map once and then answers cheaply, which matters when the same tree is asked many times.

![Diagram: two forms](../diagrams/lca-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Recursion reports upward] --> B[The parent map walks upward]
  B --> C[One needs no extra space]
  C --> D[The other needs a map]
```

</details>
