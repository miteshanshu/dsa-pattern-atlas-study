[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The three arrangements of a pair

## Below, above and apart

At any node, each of the two values is either smaller than the node, larger, or equal to it. Three of the nine combinations decide the descent, and the row collapses them into three cases.

| Case | The node's decision | Example on the lesson tree |
| --- | --- | --- |
| Both smaller | the answer is on the left | 20 and 40 at fifty |
| Both larger | the answer is on the right | 60 and 80 at fifty |
| Apart, or one equal | this node is the answer | 20 and 70 at fifty |

The case is decided by two comparisons at most, and the pair cannot be split across cases at the same node: if one value is smaller and the other larger, the node is the answer, and there is nothing to look for below it.

## Why the split node is the lowest one

The subtree of a node holds only values on that node's side. When the pair parts at a node, one value is below the left side and the other below the right side, so no child of the node holds both. Every ancestor of the node holds both, because an ancestor's interval contains the node's whole interval. The node therefore holds both and no deeper node does, which is the definition of the lowest common ancestor.

The same argument covers the equal case: the node holds itself, and the other value is on one side or the other, so no child holds both.

## The case that has no answer

When both values lie beyond the same leaf, the descent leaves the tree and answers nothing. The pair has no node in common, so the question has no answer in this tree, and the row refuses rather than inventing one.

The mistake to avoid is answering with the last node read. That node is the deepest node whose interval holds both searches, but it does not hold both values, and a caller that wanted an ancestor of both would be handed a node that is an ancestor of neither.

## Where the rule is not available

Without the ordering rule there is no side to take, so the three cases cannot be decided at a node. The general tree answers from below instead: each node reports whether it found either value, and the first node that hears from both sides is the answer. That is the second practice problem, and it costs a visit to every node because nothing can be ruled out.

![Diagram: three cases](../diagrams/lca-cases.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Both values below the node] --> B[The answer is on the left]
  B --> C[Both above the node]
  C --> D[The answer is on the right]
  D --> E[The pair parts]
  E --> F[This node is the answer]
```

</details>

## Where to read next

[The two paths](lca-paths.md) shows the same answer found without the rule, and [the forms](../comparisons/lca-forms.md) compares the three ways of answering the question.
