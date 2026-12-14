[Trees](../README.md) | [Repository root](../../README.md)

# A few states per subtree

## Why one number is not enough

A subtree's answer often depends on what its parent can still do. A node that holds a camera can cover its parent, and a node that needs one must be covered from above, so the parent has to know which of those it is looking at. One number would hide the difference.

## The three states of the camera problem

Every subtree reports exactly one of three things.

- A camera sits at its root, so the root watches its parent and its children.
- No camera sits at the root, but the root is watched by one of its children.
- Nothing watches the root yet, so the parent has to place a camera.

## The order of the decisions

The states are read from the children first, and the parent decides afterwards.

- A child that needs a camera forces one at the parent, because the parent is the only node left that can watch it.
- A child with a camera covers the parent, so the parent is covered without one of its own.
- Two covered children leave the parent unwatched, so it asks its own parent for a camera.

## Why the choice is forced

At each node there is no choice to weigh: the states of the children decide what the node must do. That is what makes the pass linear, and it is why the three states are enough.

## The root

The root has no parent, so a root that still needs a camera gets one. That single check at the end is the difference between an answer that is one short and a correct one.

![Diagram: the three states](../diagrams/dp-states.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A child needs a camera] --> B[The parent takes one]
  B --> C[A child has one]
  C --> D[The parent is covered]
  D --> E[The root adds its own if needed]
```

</details>
