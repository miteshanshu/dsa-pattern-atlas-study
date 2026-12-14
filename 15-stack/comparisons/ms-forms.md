[Stack](../README.md) | [Repository root](../../README.md)

# Auxiliary stack or encoded minimum

## The auxiliary stack

Two stacks of the same height, one holding values and one holding the minimum so far. Every operation is a push, a pop or a peek on both stacks, and nothing has to be computed.

## The encoded minimum

One stack whose entries are either the value itself or a negative number that encodes the change of minimum. Every operation is a push, a pop or a peek, plus one arithmetic step when the minimum changes.

## The scan reference

A plain list that finds the minimum by walking it. It needs no extra memory and costs the height of the stack per query, which is the cost both forms are trying to remove.

## Choosing between them

- Take the auxiliary stack when clarity matters and the extra stack is affordable, which is almost always.
- Take the encoded minimum when the space has to be one stack and the values fit the doubled range.
- Take neither when the minimum is asked once: a single scan at the end is simpler than carrying anything.

![Diagram: both forms answer in one step](../diagrams/ms-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Auxiliary stack"]
 A --> B["Encoded minimum"]
 B --> C["Both answer in one step"]
```

</details>

