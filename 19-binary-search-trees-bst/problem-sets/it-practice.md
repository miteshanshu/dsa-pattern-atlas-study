[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Practice route: the iterator and the value seen first

Both problems are free on the judge. The first is the row's own iterator. The second adds the one thing a caller asks for next: a way to see the next value without consuming it.

## 173. Binary Search Tree Iterator

- Difficulty: Medium.
- What it teaches: the walk in order can be stopped between two values with one stack that holds the pending left edge.
- What to watch: pushing the left edge of the right subtree rather than of the popped node, and a `next` called after the values run out.

## 284. Peeking Iterator

- Difficulty: Medium.
- What it teaches: a value seen without being consumed is one reference, and every later call has to respect it.
- What to watch: `hasNext` must count the remembered value, and `next` must hand it back before asking the source for another.

## The order to try them

1. Read [the note](../notes/14-bst-iterator.md) and write the stack's contents after the first three values from memory.
2. Do 173 first, because it is the row's own machine.
3. Do 284 second, because it is the same design question one level up: what does the caller need to see?
4. Compare both against the [ledger](../worked-examples/it-ledger.md) numbers before moving to the next row.

![Diagram: the practice route](../diagrams/it-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[173: one stack holds the left edge] --> B[The walk stops between values]
  B --> C[284: a value seen before it is used]
  C --> D[One reference remembers it]
```

</details>

## Where to read next

173 and 284 each have three hints before their solution.
