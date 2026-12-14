[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Why the interval must travel

## One comparison cannot see an ancestor

The rule of a search tree is written over subtrees: every value below a node on its left is smaller than the node, and every value below it on the right is larger. A check that reads a node and its two children is a check of three values, and the rule talks about whole subtrees, so the two are not the same statement.

On the row's wrong shape the six hangs on the left of the fifteen and is smaller than the ten above them both. Nothing in the three values six, fifteen and twenty is out of place: six is smaller than fifteen, twenty is larger, and the shape passes the cheap reading. The ten is the value that rules the six out, and the ten is two levels above.

## The interval is the rule, kept as two numbers

The bounded reading does not compare a node with its parent. It carries the range that the ancestors have already allowed, and asks whether the node is inside it.

- The root may be anything, so its interval is open at both ends.
- The left child must be smaller than the node, so it keeps the floor and takes the node as its ceiling.
- The right child must be larger than the node, so it takes the node as its floor and keeps the ceiling.
- A node outside its interval is refused, and nothing below it needs to be read.

The six is asked whether it lies between ten and fifteen, and the answer is no, which is the rule applied to the whole path rather than to one step of it.

## Open, not closed

The interval is open at both ends, so a value equal to an ancestor is refused. A repeated value would otherwise pass a closed interval, and a shape with a repeated value cannot be a search tree: the two equal values would sit on one side of each other with no way to say which is larger.

The row's repeated shape is ten, ten and fifteen, and it is refused at the second visit with the message `value 10 outside (none below, 10)`.

## The cost of carrying it

The interval costs two numbers on the call stack, and nothing in the tree changes. On a valid shape every node is read once, because no node can be refused; on a wrong shape the reading stops at the first refusal, which on the row's shape is the fourth visit.

![Diagram: the interval narrows](../diagrams/val-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The root may be anything] --> B[The left child must be smaller]
  B --> C[So it takes the node as its ceiling]
  C --> D[The right child must be larger]
  D --> E[So it takes the node as its floor]
  E --> F[The six lies outside ten to fifteen]
```

</details>

## Where to read next

[What the order catches](val-order.md) reaches the same six by a different route, and [the ledger](../worked-examples/val-ledger.md) records every count this row prints.
