[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Three readings of the order

## The loop, the iterator and the list

The order of a search tree can be produced three ways, and they differ in when the work happens and what is kept.

| Form | What it keeps | Work before the first value | Space |
| --- | --- | --- | --- |
| The loop over a stack | the pending left edge | the left edge | the height |
| The eager list | the whole order | every node | the size |
| The recursive walk | the call stack | the left edge | the height |

The loop and the iterator are the same machine: the loop finishes in one call, and the iterator stops between two values. The recursive walk is the same order with the stack kept by the language, which is why it cannot be paused without a thread or a rewrite.

## What each form is for

The loop answers a question about the whole order in one pass: a sum, a count, a comparison of neighbours. The iterator answers a sequence of questions about the next value: the first k values, a merge of two trees, a comparison with another sequence. The eager list answers questions that need the order more than once.

The recursive walk is the clearest to write and the least useful to pause, so a row that needs an iterator writes the loop with an explicit stack, which is what this row does.

## The cost that separates them

Over the whole walk every form costs one visit per node. The differences are the work before the first value and the space. The loop and the recursive walk keep the height; the eager list keeps the size. On a chain the difference is a factor of the size, and on a balanced tree it is a factor of the logarithm of the size.

## Where the iterator is the wrong tool

An iterator is not a snapshot. A tree that changes between two values breaks it, and a caller that needs a stable sequence should take the eager form or copy the values. That is the one case where the more expensive form is the right one.

![Diagram: three readings](../diagrams/it-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The loop finishes in one call] --> B[The iterator stops between values]
  B --> C[The eager list keeps the whole order]
  C --> D[All three cost one visit per node]
```

</details>

## Where to read next

[The stack](../explanations/it-stack.md) takes the iterator apart, and [the ledger](../worked-examples/it-ledger.md) holds the counts.
