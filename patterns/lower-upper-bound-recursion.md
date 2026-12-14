[Patterns](../README.md) | [Repository root](../README.md)

# Lower-Upper Bound Recursion

## Central idea and why it works

A rule about subtrees cannot be checked by comparing a node with its children, because a value deep in a subtree can be on the wrong side of an ancestor far above it. The bound recursion turns the rule into a range that travels down: each call carries the smallest and the largest value its subtree is allowed, and a node outside that range is refused before its children are read.

The rules:

- Start with a range open at both ends, because the root may hold any value.
- Pass the node's own value as the new ceiling to the left child, and as the new floor to the right child.
- Keep the range open, so a value equal to an ancestor is refused.
- Refuse at the node, not below it, because nothing under a refused node can be right.
- Carry two numbers rather than a stored field, so the tree is not changed and one shape can be judged twice.
- Read the same range as a question when the problem asks for a sum or a count inside it, and as a refusal when the problem asks whether the shape obeys the rule.

## Complexity and when to choose it

Every node is read once on a shape that obeys the rule, so the time is the size of the tree. A shape that breaks the rule stops at the first node outside its range, which can be much earlier. The space is the height of the recursion, because each level holds one pair of bounds.

Choose the bounds when the question is about limits: whether a shape is a search tree, what a window keeps, or which values of a range are added. Choose a walk in order when the question is about the sequence rather than about the limits.

## Template implementation

The row's bounded reading, which carries the interval down as two numbers:

```java
    public boolean bounded(BstNode root) {
        return bounded(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean bounded(BstNode node, long low, long high) {
        if (node == null) {
            return true;
        }
        visits++;
        if (node.value <= low || node.value >= high) {
            return false;
        }
        return bounded(node.left, low, node.value) && bounded(node.right, node.value, high);
    }
```

The same bounds used as a question rather than a refusal, from the row's practice:

```java
        if (root.value < low) {
            return rangeSumBST(root.right, low, high, reads);
        }
        if (root.value > high) {
            return rangeSumBST(root.left, low, high, reads);
        }
```

## Where it goes wrong

- Comparing a node with its two children only, which accepts a value that is wrong for an ancestor.
- Using a closed range, which accepts a value equal to an ancestor.
- Passing the node's value to the wrong child, which narrows the range in the wrong direction.
- Carrying the range only on one side, which leaves half the tree unchecked.
- Refusing the children of a refused node, which reads more than it must.
- Reading both children of a value outside the range, which costs the whole tree for a range question.
- Using an int bound at the edge of the type, where a value equal to the limit cannot be represented.

The bounds are taken apart on the [sixth lesson](../19-binary-search-trees-bst/notes/06-validate-bst.md), and [why the interval must travel](../19-binary-search-trees-bst/explanations/val-bounds.md) shows the shape that needs them.

![Diagram: the range travels down](diagrams/lower-upper-bound-recursion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Start with a range open at both ends] --> B[The left child takes the node as ceiling]
  B --> C[The right child takes it as floor]
  C --> D[The range narrows on the way down]
  D --> E[A value outside it is refused]
  E --> F[The bounds also answer a range question]
```

</details>
