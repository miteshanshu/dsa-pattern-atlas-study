[Trees](../README.md) | [Repository root](../../README.md)

# The two minimum depth forms side by side

| | Queue | Recursion |
| --- | --- | --- |
| Stops | first leaf | never |
| Space | widest level | height |
| Cases | leaf or not | three |
| Trap | reads past | one child |

## What stays the same

Both answer the same number and both are linear in the worst case, which is why a check that runs one against the other is cheap. The [ledger](../worked-examples/mind-ledger.md) walks the lesson tree through both.

## What changes

The queue can stop as soon as it meets a leaf, so on a tree with one short branch it reads far fewer nodes than the recursion, which must finish both sides of every node. The recursion needs the one-child case written out, and the queue does not, because a queue only ever sees nodes that exist.

![Diagram: two forms, one depth](../diagrams/mind-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The queue stops at the first leaf] --> B[The recursion reads the whole tree]
  B --> C[Both answer the same depth]
  C --> D[The queue can be much cheaper on a bushy tree]
```

</details>
