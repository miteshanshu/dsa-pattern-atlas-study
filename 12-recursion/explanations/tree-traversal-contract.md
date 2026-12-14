# The contract of the traversal class and the practice classes

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: the contract](../diagrams/tree-traversal-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["TreeTraversal lists values or counts"] --> B
 B["Input: a root, possibly missing"] --> C
 C["Output: values in order, as a list"] --> D
 D["Counts are checked by running"] --> E
 E["No input is rejected"]
```

</details>

## What TreeTraversal promises

- The methods `preorder`, `inorder` and `postorder` take a root and return the values of the tree in that order as a list. A missing root gives an empty list.
- `trace(root)` returns one text per event, `enter v` before the two calls, `between v` after the left call and `leave v` after the right call.
- `callsByRunning(root)` runs a walk and counts the calls, with a missing child counted as a call. For a tree of `n` nodes it is `2n + 1`.
- `size(node)` and `height(node)` are recursive. The height counts nodes on the longest path from the root, so an empty tree has height 0.
- None of them changes the tree.
- They use recursion, so a tree that is deeper than the stack allows throws `StackOverflowError`. The class does not guard against it.

## What the problem classes promise

- The method `preorderTraversal` of `PreorderTraversal` takes the root and returns the preorder list of problem 144, for 0 to 100 nodes with values from -100 to 100 by the official limits.
- The method `pathSum` of `PathSumTwo` takes the root and `targetSum` and returns every root-to-leaf path whose values add to the target, for problem 113, in the order left before right. It gives each path as its own list. The official limits are 0 to 5000 nodes, values and target from -1000 to 1000.
- The method `removeLeafNodes` of `DeleteLeaves` takes the root and `target` and returns the root of problem 1325 after every leaf with the target value has been removed, including the leaves that appear when a child is removed. It changes the tree it is given. The official limits are 1 to 3000 nodes, values and target from 1 to 1000.

## What the classes do not promise

- They do not handle a tree deeper than the stack. The tests run chains of 5000 nodes on a thread with a 64 MB stack, and the default stack is shown on the practice page.
- They do not build trees. `TreeBuild` reads the level-order form that the official examples use, where null is a missing child.
- The problem classes do not check inputs outside the official limits.
- The method names of the problem classes follow the official problem names, but the saved official data has no Java method templates, so no online verdict is claimed.
- Each standalone native has its own nested `TreeNode`, because the files must not depend on the module.
