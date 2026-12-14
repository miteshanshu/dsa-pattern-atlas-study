[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The loop, the recursion and the sort

## Three ways to the kth value

| Form | Visits on k = 3 | Space |
| --- | --- | --- |
| Loop over a stack | 3 | the height |
| Recursion with a counter | 3 | the height |
| Read everything, then sort | 7 | one list |

The loop and the recursion emit the same values in the same order and stop at the same visit, so they report the same count. The difference is where the pending left sides live: an explicit stack or the pending calls. The sort answers the same question and pays for the whole tree, which is the price of not trusting the order.

## Loop against recursion

| Question | Loop | Recursion |
| --- | --- | --- |
| Where the pending work lives | a stack | the calls |
| Stops at the kth visit | yes | yes |
| Safe on a long chain | yes | depends on the call stack |
| Easiest to read | the three steps | the in-order shape |

Both are honest in-order walks. The loop is the safer of the two on a chain, and the recursion is the shorter to read when the shape is shallow.

## Choosing

- Use the walk when the question is a position in the order, such as the kth value or the first k values.
- Use the loop when the tree may be a chain and the walk has to stop early.
- Use the sort only when the order cannot be trusted, which is the case for a shape that is not a search tree.
- Never walk the whole tree for the kth value when the walk can stop at k.

![Diagram: three ways to one value](../diagrams/kth-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One question, three forms] --> B[The loop keeps a stack]
  B --> C[The recursion keeps its calls]
  C --> D[Both stop at the kth visit]
  D --> E[Sorting pays for the whole tree]
```

</details>

## Where to read next

[What the stack holds](../explanations/kth-stop.md) follows the loop step by step, and the [note](../notes/07-kth-smallest-element.md) holds the counters.
