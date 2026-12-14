[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# What the stack holds

## The loop in three steps

The loop repeats three steps until it has emitted k values:

1. Push the current node and move to its left child, until there is no left child.
2. Pop the deepest node and emit it, which is one visit.
3. Move to the popped node's right child and start again.

The stack therefore holds the ancestors whose own value has not been emitted yet, and it holds them in the order they have to come out: the deepest first.

## The first value of the lesson tree

The loop pushes fifty, thirty and twenty, then pops the twenty and emits it. The stack still holds fifty and thirty, which are the next two values in the order.

| Step | Stack | Emitted |
| --- | --- | --- |
| Push 50, 30, 20 | 50, 30, 20 | nothing |
| Pop 20 | 50, 30 | 20 |
| Pop 30 | 50 | 20, 30 |
| Push 40, pop 40 | 50 | 20, 30, 40 |

The third value is the forty, and it needed one more push, which is why the table of the note reports four pushes for three visits.

## Why the loop can stop

The loop stops as soon as the kth value is emitted, and it never reads a node that would only be emitted later. On the lesson tree the first value stops after three pushes and one pop, and the sixty, seventy and eighty are never touched.

The recursion can stop the same way, by returning the value up the calls as soon as the counter reaches k. Both forms read the same nodes and report the same visits.

## The empty tree and the short tree

An empty tree has no kth value for any k, so the question is refused rather than answered with a placeholder. A tree of one node answers k equal to one and refuses every larger k, and the refusal costs no visit at all on the empty tree.

![Diagram: the stack holds the ancestors](../diagrams/kth-stop.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Push the node and go left] --> B[Repeat until there is no left child]
  B --> C[Pop the deepest node and emit it]
  C --> D[Move to its right child]
  D --> E[The stack holds the ancestors not yet emitted]
  E --> F[Stop when the kth value is emitted]
```

</details>

## Where to read next

[What the kth value costs](kth-cost.md) separates visits from pushes, and [the forms](../comparisons/kth-forms.md) compares the loop, the recursion and the sort.
