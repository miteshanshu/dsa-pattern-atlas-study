[Trees](../README.md) | [Repository root](../../README.md)

# 173. Binary Search Tree Iterator

## The statement

Implement an iterator over a binary search tree that returns its values in inorder, one per call, with `next` giving the next value and `hasNext` saying whether one is left. The tree is not given as a sorted list, so the iterator has to keep the walk's own state.

## Hints

1. The state is the stack form of the inorder walk, stopped between values.
2. Push the left spine when the iterator is made, and push the left spine of the right child after each value is taken.
3. `hasNext` is the question "is the stack empty", nothing more.

## The solution

```java
public final class Q173 {

    private final Deque<InNode> stack = new ArrayDeque<>();

    public Q173(InNode root) {
        pushLeftSpine(root);
    }

    private void pushLeftSpine(InNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }

    /** The next value in inorder, or -1 when the walk is finished. */
    public int next() {
        if (stack.isEmpty()) {
            throw new IllegalStateException("no values left");
        }
        InNode node = stack.pop();
        pushLeftSpine(node.right);
        return node.value;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }
}
```

## Why it is right

The stack always holds the nodes whose left subtrees are finished but which have not been handed out, with the smallest of them on top. Taking the top therefore takes the next value in order, and pushing the left spine of that node's right subtree restores the same property for what is left. `hasNext` asks whether anything remains, which is exactly whether the stack is empty.

## Cost

Each node is pushed and popped once over the whole walk, so the total cost of all the calls together is linear in the nodes, and the stack is as long as the tree is tall. A single `next` can push a whole spine, so the cost is spread over the calls rather than paid up front.

## Edges

- The official sequence on `[7, 3, 15, null, null, 9, 20]` gives `3, 7, 9, 15, 20` and then `hasNext` false.
- An empty tree reports `hasNext` false and refuses `next`.
- A single node hands out its value once and then refuses.
- A left-leaning chain hands out the values from the bottom up, which is the order of the values themselves.

![Diagram: the stack is the state](../diagrams/in-solution-173.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Push the left spine at the start] --> B[Pop the top and take its value]
  B --> C[Push the left spine of its right child]
  C --> D[hasNext says whether the stack is empty]
```

</details>
