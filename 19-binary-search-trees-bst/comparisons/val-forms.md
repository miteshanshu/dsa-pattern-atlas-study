[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The interval, the order and the loop

## Two readings of one rule

| Reading | Carries | Refuses |
| --- | --- | --- |
| Bounded | an interval | a value outside it |
| Ordered | the previous value | a value that does not grow |

Both refuse exactly the same shapes, and the row's tests check that on three hundred random shapes. They differ in what has to be remembered on the way down and in which node reaches the refusal first.

## Recursion against the loop

| Form | Space | Stops at |
| --- | --- | --- |
| Bounded recursion | the height | the first value outside its interval |
| Ordered recursion | the height | the first descent |
| Ordered loop | one stack | the first descent |

The loop and the recursion read the same nodes in the same order and report the same visits. The difference is where the pending work lives, which matters on a chain: the recursion holds one call per level and the loop holds one stack entry per level, so neither is worse in space, but the loop cannot overflow a call stack.

## Choosing

- Use the bounded reading when the question is about a subtree's limits, as the trim and the range sum of this chapter are.
- Use the ordered reading when the question is about the sequence, as the kth value and the recovery of two exchanged values are.
- Use the loop when the shape may be a long chain and the walk itself is the whole answer.
- Never use the children-only reading: it costs the same as the two correct readings and accepts shapes that are not search trees.

![Diagram: two readings, one rule](../diagrams/val-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One rule, two readings] --> B[The interval refuses a value outside it]
  B --> C[The order refuses a value that does not grow]
  C --> D[Both refuse the same shapes]
  D --> E[The loop keeps no pending calls]
```

</details>

## Where to read next

[Why the interval must travel](../explanations/val-bounds.md) and [what the order catches](../explanations/val-order.md) take the two readings apart, and the [note](../notes/06-validate-bst.md) holds the counters.
