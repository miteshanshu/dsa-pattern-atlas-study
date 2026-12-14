[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 16. Construct BST From Preorder

## The problem in one line

The order that visits each node before its subtrees is enough to rebuild a search tree, because one upper bound decides where every subtree ends.

## The order carries the shape

A preorder gives the root first, then the whole left subtree, then the whole right subtree. Two facts follow.

- The first value of any slice is the root of that slice.
- Every value after it that is not above the root belongs to the left subtree, and the first value above the root starts the right subtree.

So a pointer that walks the sequence once and a bound that says how large a value may still be are enough: the pointer never goes back, and the bound never needs a lower end, because the pointer has already passed every smaller value.

## The lesson tree

The sequence is 50, 30, 20, 40, 70, 60 and 80.

| Reading | Value |
| --- | --- |
| The order in order | 20, 30, 40, 50, 60, 70, 80 |
| The order before | 50, 30, 20, 40, 70, 60, 80 |
| Values read | 7 |
| Recursive calls | 15 |
| Comparisons against a bound | 13 |

The calls are one per slot of the shape, including the eight empty ones, and the comparisons are one per value plus one per empty slot that is still inside a bound.

## One bound instead of two

A range reading carries both ends of the interval down the recursion. The preorder makes the lower end unnecessary: a value that reaches a call is already known to be above everything the pointer has passed, so only the upper end can still refuse it.

| Form | What it carries | What it does with the sequence |
| --- | --- | --- |
| Upper bound | one number and a pointer | reads each value once |
| Range | two numbers and a pointer | reads each value once |
| Insertion | nothing | compares along a path for each value |

## The code

```java
private BstNode build(int bound) {
    calls++;
    if (index == values.length) {
        return null;
    }
    boundChecks++;
    if (values[index] > bound) {
        return null;
    }
    BstNode node = new BstNode(values[index]);
    index++;
    node.left = build(node.value);
    node.right = build(bound);
    return node;
}
```

The left call takes the node's own value as its bound and the right call keeps the bound it was given, which is the whole of the rule.

## What it costs

| Build | Time | Space |
| --- | --- | --- |
| Upper bound | one read per value | the height, for the recursion |
| Insertion | a path per value | the height |

On the lesson sequence the insertion build makes 10 comparisons against the recursion's 13, because the tree is balanced and short paths win. On a chain of seven values the insertion build makes 21 comparisons and the recursion still makes 13, which is the case the row is about.

![Diagram: the bound that decides a subtree](../diagrams/16-construct-bst-from-preorder.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The first value is the root] --> B[Walk the sequence with a pointer]
  B --> C[One upper bound decides the subtree]
  C --> D[A value above the bound ends it]
  D --> E[The left call takes the node's value]
  E --> F[The right call keeps the bound]
```

</details>

## Where to read next

- [Why one bound is enough](../explanations/pre-bound.md)
- [The cost on two shapes](../explanations/pre-cost.md)
- [Three builds of the same tree](../comparisons/pre-builds.md)
- [The ledger of this row](../worked-examples/pre-ledger.md)
- [Practice route](../problem-sets/pre-practice.md)
- [The guide this row writes](../../patterns/upper-bound-recursion.md)
