[Trees](../README.md) | [Repository root](../../README.md)

# The two depth forms side by side

| | Recursion | Queue |
| --- | --- | --- |
| Direction | top down, asking below | level by level |
| Extra space | the height | the widest level |
| Answer | one plus the larger subtree | the number of levels |
| Risk | a deep tree overflows the stack | a wide level fills memory |

## What stays the same

Both visit every node once, so both are linear, and both answer the same number, which is why a check that runs one against the other is cheap. The [ledger](../worked-examples/md-ledger.md) walks the lesson tree through both.

## What changes

The recursion's cost is the height, because that is how deep the calls go, and the queue's cost is the widest level, because that is the most it holds. On a chain the recursion is the expensive form; on a complete tree the queue is. Neither is wrong, and the choice is about which shape the tree has.

![Diagram: two forms, one number](../diagrams/md-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The recursion asks each subtree] --> B[The queue counts the levels]
  B --> C[Both visit every node once]
  C --> D[The recursion uses the height as stack]
  D --> E[The queue uses the widest level as space]
```

</details>
