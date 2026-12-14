[Trees](../README.md) | [Repository root](../../README.md)

# 28. Tree DP

## The problem in one line

A tree dynamic program returns a small answer from every subtree and lets the parent combine those answers, so each node is solved once and nothing below it is asked again.

## Two shapes of answer

The first shape is a set of states: a subtree reports which of a few situations it is in, and the parent decides from its children's states what its own is. The camera problem is the standard case, with three states: a node still needs a camera above it, a node is covered, and a node holds a camera.

The second shape is one aggregate: a subtree reports a single number, such as the sum of its values, and the answer comes from combining that number with something known at the top, such as the total.

## The camera states

Each node reads its two children and then decides.

- If either child still needs a camera, this node must hold one, because nothing above it can watch that child.
- Otherwise, if either child holds a camera, this node is covered.
- Otherwise this node still needs one, and its parent will have to provide it.

The root is the one node with no parent, so if it ends up needing a camera, one is added at the end.

## The subtree sums

The second shape reads a sum upward from every node and, once the total is known, compares every subtree's sum with the rest of the tree. For the largest product, the answer is the best of those products over all the edges.

## On the lesson tree

The lesson tree holds one at the root, two and three below it, and four, five and six under the two. It needs two cameras, and the walk visits its six nodes once. Its subtree sums, read from the leaves up, are four, five, eleven, six, nine and twenty-one, and the total is twenty-one. The best split is a subtree of eleven against the remaining ten, which multiplies to one hundred and ten, and there are six edges to try.

A five-node tree of the same shape needs two cameras as well, a single node needs one, and an empty tree needs none.

## The code

The three states, decided after both children are read:

```java
    private int watch(DpNode node) {
        if (node == null) {
            return COVERED;
        }
        visits++;
        int left = watch(node.left);
        int right = watch(node.right);
        if (left == NEEDS || right == NEEDS) {
            cameras++;
            return CAMERA;
        }
        if (left == CAMERA || right == CAMERA) {
            return COVERED;
        }
        return NEEDS;
    }
```

The engine with both shapes, the sums and the split is in [TreeDp](../src/main/java/atlas/attreedp/TreeDp.java) and the files beside it.

## What it costs

Both shapes visit every node once, so the time is linear and the extra space is the height for the recursion. The states are a constant per node, and the aggregate is one number per node, so neither adds more than that.

## Where it goes wrong

- Returning one number when the parent needs to tell several situations apart.
- Deciding the state before the children's states are known.
- Forgetting the root's own camera, since nothing above it can cover it.
- Taking the modulo before the best product is chosen.
- Asking a subtree for its sum more than once, which turns a linear pass into a quadratic one.

The [state page](../explanations/dp-states.md) and the [aggregate page](../explanations/dp-aggregate.md) take the two shapes apart, the [comparison](../comparisons/dp-forms.md) sets them side by side, the [dp ledger](../worked-examples/dp-ledger.md) follows every node of the lesson, and the guides carry both techniques: [include and exclude states](../../patterns/include-exclude-states.md) and [subtree aggregation](../../patterns/subtree-aggregation.md).

![Diagram: answers that travel up](../diagrams/28-tree-dp.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Read both children] --> B[Each reports a state]
  B --> C[The parent decides its own]
  C --> D[Or one number travels up]
  D --> E[Every node solved once]
```

</details>
