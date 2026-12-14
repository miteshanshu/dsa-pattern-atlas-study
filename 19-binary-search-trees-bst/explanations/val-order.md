[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# What the order catches

## A search tree reads sorted

The walk in order visits the left subtree, then the node, then the right subtree, and the rule says everything on the left is smaller and everything on the right is larger. So the walk of a search tree returns its values in increasing order, and a walk that does not increase is proof that the shape is not a search tree.

That turns the question into a comparison of neighbours: each value only has to be larger than the one before it, and no interval has to be carried.

## The wrong shape, read in order

The wrong shape walks as five, ten, six, fifteen and twenty. The six comes after the ten and is smaller, which is the only descent in the sequence, and the row reports it as `6 after 10`.

The ordered reading reaches the six after three visits: the walk goes left to the five, back to the ten, and then to the six. The bounded reading needs four visits for the same refusal, because it reaches the six through the fifteen. Neither is cheaper in general; on this shape the order arrives one visit sooner.

## Two values that are far apart

When two values have been exchanged and they are far apart in the order, the walk breaks twice: once where the larger value sits too early and once where the smaller sits too late. That is why the practice problem of this row keeps the first break's larger value and the last break's smaller value rather than the first pair it meets. On a shape where the two exchanged values are neighbours in the order, there is only one break, and the pair it names is the pair to exchange back.

## The loop form

The recursion keeps the pending calls on the stack. The loop keeps them in an explicit stack and holds the previous value in a variable, so a chain of three hundred nodes is walked without three hundred pending calls. The row's test does exactly that: a chain of three hundred values is walked by the loop in three hundred visits.

![Diagram: the walk must increase](../diagrams/val-order.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A search tree walks sorted] --> B[So each value beats the one before]
  B --> C[The six comes after the ten]
  C --> D[That descent is the proof]
  D --> E[The loop keeps the previous value]
  E --> F[No pending calls on a chain]
```

</details>

## Where to read next

[Why the interval must travel](val-bounds.md) catches the same six from above, and [the forms](../comparisons/val-forms.md) compares the two readings side by side.
