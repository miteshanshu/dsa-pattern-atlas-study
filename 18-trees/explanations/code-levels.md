[Trees](../README.md) | [Repository root](../../README.md)

# The level code

## Why a queue writes it

A level walk holds the nodes whose children have not been written yet. Writing a node appends its two children, in order, so the text lists a row and then the next row, and a reader that keeps the same queue consumes the tokens in the same pairs.

## Writing

The writer starts with the root in the queue. Each step takes a node, writes its value, and appends its two children, writing a marker for a missing one. The markers at the very end are dropped, because the reader would create nothing from them.

## Reading

The reader takes the first token as the root and keeps a queue of nodes that still need children. Each step takes a node from the queue and reads two tokens, one for each child. A marker leaves that side empty; a value becomes a node and joins the queue. The text ends when the tokens do.

## The counting

The lesson's tree costs eleven tokens before trimming and seven after, and the writer visits five nodes. A tree that leans to the left trims more, because its missing right children sit at the end. A single node costs one token, since both of its children are trimmed.

## Space

The reader's queue holds one row of nodes at a time, so its extra space is the widest row rather than the height. That is the trade against the depth-first code, whose reader holds the whole text but no queue.

![Diagram: the level code](../diagrams/code-levels.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Queue the root] --> B[Write a value or a marker]
  B --> C[Append both children]
  C --> D[Trim the tail]
  D --> E[Read two tokens per node]
```

</details>
