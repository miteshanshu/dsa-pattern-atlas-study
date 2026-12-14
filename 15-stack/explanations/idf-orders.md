[Stack](../README.md) | [Repository root](../../README.md)

# Three Orders From One Stack

## The same container, three habits

Preorder, inorder and postorder differ in when a node is recorded, not in what the container is. All three use a stack; the order comes out of where the recording happens and in which order the children are pushed.

## Preorder

Record the node as it is popped, then push the right child and then the left. The left child is on top, so the walk goes down the left side, and each subtree is finished before its sibling is started.

The stack holds the nodes whose subtrees are still waiting, and its top is always the next node to read.

## Inorder

Inorder cannot record a node when it is popped from a single push, because the left subtree has to be finished first. The form is a two step loop: push the whole left spine, then pop one node, record it, and continue with that node's right subtree.

The stack here holds the ancestors whose left sides are being finished, and it is never empty in the middle of a tree, because the root is still waiting underneath.

## Postorder

Postorder needs the parent last, after both children. One route uses two stacks. This row's route uses one stack and writes every popped value to the front of a linked answer: the stack pushes left before right, so nodes come off in the order root, right, left of each subtree, and writing each one to the front reverses that into left, right, root.

The trick is worth stating plainly: the stack produces the reverse of the order wanted, and the answer is built backwards so the reversal happens for free.

## The n-ary case

An n-ary node has a list of children rather than two fields. Preorder pushes them from the last to the first, so the first child is on top, and the walk is the same as the binary case with a loop instead of two pushes.

## What all three keep true

- Every node is pushed once and popped once, so the counts match the node count.
- The order agrees with the recursive walk of the same name, on every random tree the tests build.
- The stack depth is the maximum it reached, which is the height of the tree for a balanced one.
- An empty tree answers nothing and a single node answers itself, in all three orders.


![Diagram: three orders from one stack](../diagrams/idf-orders.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Preorder visits on the pop"]
 A --> B["Inorder waits for the left side"]
 B --> C["Postorder writes to the front"]
 C --> D["One stack, three orders"]
```

</details>
