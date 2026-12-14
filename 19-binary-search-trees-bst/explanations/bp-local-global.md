[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Why the cheap check fails

## The check that looks right

The rule of a search tree mentions a node and its two subtrees. The shortest version of it mentions only the two children: the left child is smaller, the right child is larger, and the same is asked of every node below. That version reads well, costs one visit per node, and accepts shapes that are not search trees.

## One shape that passes it

Ten sits at the root, five on its left and fifteen on its right, and six hangs under the fifteen as its left child.

- Ten against its children: five is smaller, fifteen is larger. Both sides pass.
- Fifteen against its child: six is smaller. That side passes as well.
- Five and six have no children, so there is nothing left to ask.

Every comparison the cheap check makes succeeds, and the tree is still wrong, because six is in the right subtree of ten and six is smaller than ten. A search for six from the root would look at ten, decide that six belongs on the left, and never reach it.

The walk in order shows the same thing without any rule at all: it reads five, ten, six, fifteen and twenty. Ten comes before six, so the order is not sorted, and a sorted order is exactly what the rule promises.

## Why the information is missing

The cheap check asks each node a question about its children, and the children are the only two nodes whose relation to it is fixed by the shape. The relation to everything else is not local: six is two edges away from ten, and the shape records nothing about the pair.

An ancestor therefore has to pass something down. What it passes is the interval its own ancestors allow, and that interval is what the deep node is compared against.

## The same failure with equal values

Duplicates fail in the same place for a different reason. Ten at the root with a ten as its left child passes the cheap check, because the comparison is written as "not greater" in some versions of it. A search tree keeps one order, so a value equal to a node has no side to go to, and the bounded reading refuses it by using an open interval at both ends.

## What to say instead

Say the rule once, over subtrees, and check it with an interval. The cheap check is worth knowing only because it is the mistake the next page repairs, and because an interviewer may ask which of the two a given piece of code is doing.

![Diagram: the cheap check against the interval](../diagrams/bp-local-global.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A node compares its two children] --> B[Every level can pass]
  B --> C[A value deep below is missed]
  C --> D[Ten at the root, six below]
  D --> E[Six is on the wrong side]
  E --> F[The interval from the root catches it]
```

</details>

## Where to read next

[How the interval travels](bp-bounds.md) writes the corrected check, and the [ledger](../worked-examples/bp-ledger.md) records what each reading costs on the lesson tree.
