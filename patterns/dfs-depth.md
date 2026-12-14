[Patterns](../README.md) | [Repository root](../README.md)

# Depth-First Walk With Depth

## Central idea and why it works

A depth-first walk can carry the depth down the recursion and record a value the first time it reaches a depth. Which node that is depends only on the order the two children are visited: left first reaches the leftmost node of every depth, and right first reaches the rightmost. The left view is the first set, and the right view is the second.

The rules:

- Pass the depth plus one into both recursive calls.
- Record a value only when the depth equals the number of values already recorded, so the first node at each depth wins.
- Visit the left child first for the left view, and the right child first for the right view.
- Keep the height as the largest depth plus one, so the counters describe the same tree both walks saw.

## Complexity and when to choose it

Every node is visited once, so the cost is linear in the nodes, and the extra space is the height of the tree for the recursion, which is less than a level walk's widest level on a narrow tree. Choose it when the question is about an edge of each level and the tree is deep, or when the same walk already carries something else down, such as the largest value on the path.

## Template implementation

The row's engine: the first visit at each depth, left first.

```java
    private void sweep(LrvNode node, int depth, List<Integer> found) {
        if (node == null) {
            return;
        }
        visits++;
        if (depth == found.size()) {
            found.add(node.value);
        }
        levels = Math.max(levels, depth + 1);
        sweep(node.left, depth + 1, found);
        sweep(node.right, depth + 1, found);
    }
```

## Where it goes wrong

- Recording on the way back up instead of on the first visit, which keeps the deepest node rather than the edge.
- Comparing the depth with the height instead of with the number of values already found.
- Swapping the two calls without saying so, which quietly turns the left view into the right view.
- Letting a leaf's missing child be visited, which adds a depth that holds no node.

The same answers from a level walk are on the [left view page](../18-trees/explanations/lrv-left.md), the comparison is on the [forms page](../18-trees/comparisons/lrv-forms.md), and the [lesson](../18-trees/notes/20-left-and-right-view.md) walks one tree both ways.

![Diagram: the call order picks the side](diagrams/dfs-depth.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Carry the depth down the recursion] --> B[Record only a depth that is new]
  B --> C[Walk left first or right first]
  C --> D[The call order picks the side]
```

</details>
