[Patterns](../README.md) | [Repository root](../README.md)

# Postorder With One or Two Stacks

## Central idea and why it works

Postorder records a node after both of its children, so a stack walk cannot record a node the first time it meets one. Two shapes solve that. The one-stack shape pushes a node twice: once to expand it, once to record it, with a flag that says which visit this is. When a node is popped unexpanded, it is pushed back expanded and its right and left children are pushed in front, so the children come back first and the node is recorded on its second visit. The two-stack shape walks the tree node, right, left on the first stack and pushes every node it pops onto a second stack; emptying the second stack reverses that order into left, right, node.

The rules:

- A node is recorded only after both of its children.
- In the one-stack shape, push the node back expanded before pushing its children, or the walk never ends.
- Push the right child before the left in both shapes, because a stack hands back the last thing pushed.
- In the two-stack shape, the second stack is the answer in reverse, so it must be emptied to read it.
- An empty tree pushes nothing and answers an empty list.

## Complexity and when to choose it

Both shapes visit every node once and cost linear time. The one-stack shape pushes twice per node and uses one container; the two-stack shape pushes once per node per stack and uses two. Choose the two-stack shape when the code has to be short and obviously correct, and the one-stack shape when a second container is expensive or the walk must be bounded in memory. Prefer the recursion unless the tree may be a long chain.

## Template implementation

The row's engine: one stack, two visits, a flag that says which.

```java
    public List<Integer> oneStack(PostNode root) {
        visits = 0;
        pushes = 0;
        maxStack = 0;
        List<Integer> order = new ArrayList<>();
        Deque<PostNode> stack = new ArrayDeque<>();
        Deque<Boolean> expanded = new ArrayDeque<>();
        if (root != null) {
            stack.push(root);
            expanded.push(Boolean.FALSE);
            pushes++;
        }
        while (!stack.isEmpty()) {
            if (stack.size() > maxStack) {
                maxStack = stack.size();
            }
            PostNode node = stack.pop();
            boolean seen = expanded.pop();
            if (seen) {
                visits++;
                order.add(node.value);
                continue;
            }
            stack.push(node);
            expanded.push(Boolean.TRUE);
            pushes++;
            if (node.right != null) {
                stack.push(node.right);
                expanded.push(Boolean.FALSE);
                pushes++;
            }
            if (node.left != null) {
                stack.push(node.left);
                expanded.push(Boolean.FALSE);
                pushes++;
            }
        }
        return order;
    }
```

## Where it goes wrong

- Recording a node on its first visit, which puts the parent before its children.
- Pushing the left child before the right in the two-stack shape, which reverses the wrong way.
- Dropping the expanded flag, so a node is pushed again on every pop and the walk never ends.
- Emptying the second stack into a list that is then reversed again.
- Using postorder where preorder was meant, which is a different order and a different answer.

The two shapes are taken apart on the [stack page](../18-trees/explanations/ps-one-stack.md), and the [first lesson](../18-trees/notes/05-postorder-traversal.md) walks one tree all three ways.

![Diagram: one stack, two visits](diagrams/postorder-one-two-stacks.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Postorder records a node after its children] --> B[One stack pushes a node twice]
  B --> C[The second push is marked expanded]
  C --> D[An expanded node is recorded]
  D --> E[Two stacks push a node right then left]
  E --> F[The second stack holds node right left]
  F --> G[Emptying it gives the reverse]
```

</details>
