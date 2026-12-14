[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 20. Range Sum of BST

## The problem in one line

A search tree says where every value in a subtree stands, so a range rules a whole subtree out without entering it, and the sum is found by walking only the parts of the tree the range can reach.

## What the ordering rule decides

At a node the walk compares one value with the two ends of the range, and the answer is three cases.

| Case | What the walk does | What it skips |
| --- | --- | --- |
| The value is below the low end | adds nothing, goes right | the whole left subtree, because every value there is smaller |
| The value is above the high end | adds nothing, goes left | the whole right subtree, because every value there is larger |
| The value is inside the range | adds it, visits both sides | nothing |

The third case is why the walk cannot be replaced by a descent: inside the range both sides can still hold values, so both are entered. The rule prunes the subtrees it can rule out and nothing else.

## The lesson tree

The tree reads 50 at the root, 30 and 70 below it, then 20 and 40 under the 30 and 60 and 80 under the 70.

| Reading | Sum | Visits | Prunes |
| --- | --- | --- | --- |
| Range 30 to 60 | 180 | 6 | 2 |
| The same range, full walk | 180 | 7 | 0 |
| Range 10 to 90 | 350 | 7 | 0 |
| Range 100 to 200 | 0 | 3 | 3 |
| One value, 7 to 7 | 7 | 1 | 0 |
| An empty tree | 0 | 0 | 0 |

The range of 30 to 60 rules out the 20 and the 70 and still visits the 60, which is the last value it needs. A range that covers everything prunes nothing, and a range that covers nothing prunes every node it meets.

## The chain, and why pruning is not a promise

A chain of seven values, one to seven, with the range 6 to 7, sums to 13 after seven visits and prunes five subtrees. Every node is still visited, because the walk has to reach the 6 and the chain gives it no shortcut. The counts say what pruning bought on that shape: five subtrees never entered, and no visit saved.

| Shape | Visits | Prunes |
| --- | --- | --- |
| Lesson tree, range 30 to 60 | 6 | 2 |
| Chain of seven, range 6 to 7 | 7 | 5 |

So the walk visits no more nodes than a full traversal and never more than the tree holds, and on a balanced tree a narrow range visits about the path to the range plus the range itself.

## The code

```java
private void walk(BstNode node, int low, int high) {
    if (node == null) {
        return;
    }
    visits++;
    if (node.value < low) {
        prunes++;
        walk(node.right, low, high);
        return;
    }
    if (node.value > high) {
        prunes++;
        walk(node.left, low, high);
        return;
    }
    sum += node.value;
    walk(node.left, low, high);
    walk(node.right, low, high);
}
```

The two early returns are the whole pattern: each one replaces a pair of recursive calls with one, because the rule has already said that one side holds nothing the range can use.

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| A range on a balanced tree | the path to the range plus the values inside it | the height, for the recursion |
| A range on a chain | every node, because there is no side to skip | the height |
| The full walk it replaces | one visit per node, always | the height |

![Diagram: the rule that rules a subtree out](../diagrams/20-range-sum-of-bst.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Compare the value with the range] --> B[Below the low end means the left subtree is below too]
  B --> C[So the walk goes right and skips it]
  C --> D[Above the high end mirrors the rule to the left]
  D --> E[Inside the range the value is added and both sides are visited]
```

</details>

## Where to read next

- [The rule that rules a subtree out](../explanations/rs-report.md)
- [What pruning saves](../explanations/rs-cost.md)
- [The pruned walk or a full traversal](../comparisons/rs-forms.md)
- [The ledger of this row](../worked-examples/rs-ledger.md)
- [Practice route](../problem-sets/rs-practice.md)
- [The guide this row writes](../../patterns/dfs-bst-pruning.md)
