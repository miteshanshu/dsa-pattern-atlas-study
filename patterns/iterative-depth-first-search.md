[Patterns](../README.md) | [Repository root](../README.md)

# Iterative Depth-First Search

## Central idea and why it works

A depth-first walk needs a place to keep the nodes it has found but not yet read. The recursion keeps them in call frames; this pattern keeps them in a stack, and the stack's last-in-first-out habit is exactly what depth first means: the most recently discovered node is the next one visited.

The rules:

- Push the root, then repeat: pop the top, visit it, and push the children it has.
- Push the children in the reverse of the order they should be visited, because the stack hands back the last one pushed.
- Inorder is the exception: push the whole left spine first, then pop one node, visit it, and continue with its right subtree.
- Postorder can be built from the same stack by writing each popped value to the front of the answer, which reverses the root-right-left order into left-right-root.
- On a graph, mark a node when it is pushed rather than when it is popped, so it cannot enter the stack twice.

## Complexity and when to choose it

Every node is pushed once and popped once, so the time is linear in the nodes. The space is the deepest the stack gets, which is the height of the tree for a balanced one and the node count for a chain. The stack lives on the heap, so a chain that would overflow the call stack walks here without trouble.

Choose it when the depth is unknown or unbounded, when the order has to be produced from pushes and pops, when the walk has to be paused and resumed, or when the question explicitly asks for the iterative form, as both practice problems in this row do. Choose the recursion when the depth is bounded and the code should read like the definition, and choose a queue when the question is about levels rather than paths.

## Template implementation

The row's engine: preorder, with the right child pushed before the left so the left one is visited first.

```java
    public List<Integer> preorder(TreeNode root) {
        List<Integer> out = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        if (root != null) {
            push(stack, root);
        }
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            pops++;
            visits++;
            out.add(node.val);
            if (node.right != null) {
                push(stack, node.right);
            }
            if (node.left != null) {
                push(stack, node.left);
            }
        }
        return out;
    }
```

## Where it goes wrong

- Pushing children in their natural order, which mirrors the walk while still visiting every node.
- Marking a graph node when it is popped, which lets the same node sit on the stack several times.
- Appending a postorder to the end of the answer instead of the front, which gives root-right-left.
- Reading the stack's final size as the depth, when the depth is the maximum it ever reached.
- Forgetting the null root, which fails on the first pop.
- Taking from the tail of the deque, which quietly turns the walk into breadth first.


![Diagram: the pattern in four steps](diagrams/iterative-depth-first-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Depth first needs a waiting list"]
 A --> B["A stack gives last in first out"]
 B --> C["Push children in reverse"]
 C --> D["The call stack becomes explicit"]
```

</details>
