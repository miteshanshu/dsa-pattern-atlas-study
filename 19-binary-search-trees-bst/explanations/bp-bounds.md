[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# How the interval travels

## One pair of numbers per node

Every node is allowed a range of values, and the range comes from its ancestors. The root is allowed everything. A node that goes left must be smaller than its parent, so the top of its range becomes the parent's value. A node that goes right must be larger, so the bottom of its range becomes the parent's value.

The two ends move independently, which is what makes the check work several levels down. A node three edges below the root on the left and then on the right keeps the root's value as its ceiling and its grandparent's value as its floor.

## The rule in three lines

- A missing child is fine, so an empty subtree always passes.
- A value outside the open interval fails at that node, before either child is read.
- Otherwise the left child inherits the same floor and the node's value as its ceiling, and the right child inherits the node's value as its floor and the same ceiling.

The two ends are open. A value equal to its ceiling fails, because it would have to be smaller than the ceiling to belong on that side.

## Why the recursion is the natural form

The interval is created by the walk, not stored in the tree. A node does not know its own range; the call that reaches it does. A recursion passes the range as two arguments, so no extra structure is needed and the extra space is the height of the tree.

The same walk written with a stack carries a pair per entry instead of a pair per call. It costs the same time and a little more space, and it removes the risk of a deep recursion on a chain.

## The first violation

The same interval answers a stronger question than yes or no: which node broke the rule, and what was it allowed. The walk goes left first, so the answer is the first offending node in the order of the tree, and the message can name the value and both ends.

On the shape from the previous page the answer is the six, outside the interval between ten and fifteen. On a tree that repeats the root's value on its left, the answer is the repeated value, outside the interval that ends just below the root.

## What it costs

One visit per node, so linear time, and the space is the height of the recursion. The check reads no node twice, and it never needs the sorted order, which is why it works on a tree that has no order to read.

![Diagram: the interval travelling down](../diagrams/bp-bounds.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The root allows everything] --> B[The left child lowers the top]
  B --> C[The right child raises the bottom]
  C --> D[A value must sit inside both]
  D --> E[Equal to a bound is refused]
  E --> F[A node far below keeps its interval]
```

</details>

## Where to read next

The [comparison](../comparisons/bp-forms.md) sets the two readings beside each other, and the [ledger](../worked-examples/bp-ledger.md) records the counts this row's demo prints.
