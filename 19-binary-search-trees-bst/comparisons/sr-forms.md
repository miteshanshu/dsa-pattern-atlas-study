[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The loop, the recursion and the walk

## Two forms of one descent

| Form | Space | Fails on |
| --- | --- | --- |
| Loop | one reference | nothing |
| Recursion | the depth | a long chain |

Both compare once per level, write the same path and stop at the same place. The loop keeps the pending reference in a variable and the recursion keeps it in a call frame, so the only real difference is what a chain does to the stack.

## The descent and the walk

| Question | Reads | Cost |
| --- | --- | --- |
| One value | one path | the depth |
| A range or rank | part of the tree | the depth plus the hits |
| Everything in order | every node | the size |

The descent is cheaper when the question names one value, and the walk is the only option when the question needs the order. A range sits between them: it uses the rule to skip sides and still reads the nodes it keeps.

## Choosing

- Search a value with the loop, and write the path when the path is the answer.
- Use the recursion when the same function has to continue into both children, as an insert or a delete does.
- Read the order when the question mentions sorted output, a neighbour, a rank or a merge.
- Collect the order first when two trees have to be merged, because a tree cannot be walked in two places without a stack.

![Diagram: the two forms](../diagrams/sr-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A loop keeps one reference] --> B[A recursion keeps the call stack]
  B --> C[Both cost the depth]
  C --> D[A path needs the comparisons]
  D --> E[An order needs every node]
  E --> F[Pick by the question asked]
```

</details>

## Where to read next

[The order](../explanations/sr-order.md) shows the pruning in full, and [the ledger](../worked-examples/sr-ledger.md) records the counts of every form.
