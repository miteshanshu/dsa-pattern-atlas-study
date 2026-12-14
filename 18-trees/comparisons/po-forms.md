[Trees](../README.md) | [Repository root](../../README.md)

# Recursion against the stack

## One order, two engines

Both forms answer the same list. The recursion keeps the pending nodes in call frames, and the stack keeps them in an array; the order they come back in is the same, which is why the two forms can be checked against each other.

| Question | Recursion | Stack |
| --- | --- | --- |
| Where the pending nodes live | Call frames | One array |
| What limits the depth | The call stack | The heap |
| What the walk costs | One visit per node | One visit per node |
| What goes wrong first | A long chain overflows | A missed reversal reorders |

## Reading the table on the lesson tree

The six-node tree answers `1 2 4 5 3 6` either way. The recursion reaches a depth of three and the stack holds at most three nodes, so the two engines carry the same amount of pending work at their fullest. The difference is where that work lives: frames that the language limits, or an array that the machine limits.

The counters differ in what they count. The recursion reports visits and depth; the stack reports visits, pushes and the largest size it reached. Both report six visits, which is the one number that must agree whatever the engine.

## Which one to write

Write the recursion when the tree is known to be shallow or when the answer needs a value from each child, because the call structure carries that value back. Write the stack when the tree may be a chain, when the walk has to pause, or when the frontier itself matters. The two are interchangeable in order, so a check that runs both and compares is the cheapest test of either.

## Where it goes wrong

- Comparing the two by order alone and never checking the counters, which hides a walk that visits a node twice.
- Assuming the stack form is always faster, when it does the same number of visits and adds pushes.
- Assuming the recursion is always safer, when a chain is exactly what breaks it.

![Diagram: two engines, one order](../diagrams/po-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One order, two engines] --> B[The recursion uses call frames]
  B --> C[The stack uses one array]
  C --> D[Both visit the same nodes in the same order]
  D --> E[The stack can run out of nothing but memory]
```

</details>
