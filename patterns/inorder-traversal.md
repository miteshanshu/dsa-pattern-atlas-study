[Patterns](../README.md) | [Repository root](../README.md)

# Inorder Traversal

## Central idea and why it works

The walk that visits the left subtree, then the node, then the right subtree returns the values of a search tree in increasing order, because everything on the left is smaller and everything on the right is larger. That single fact turns the shape into a sorted sequence, and most questions about a search tree are questions about that sequence: whether it increases, which value sits at a position, what lies either side of a value, and which values are out of place.

The rules:

- Walk left first, then the node, then the right, and the values arrive sorted.
- Keep the previous value when the question is about order, so each value is compared with one neighbour.
- Keep a count when the question is about a position, so the walk can stop at the kth value.
- Use an explicit stack when the shape may be a long chain, because the loop keeps no pending calls.
- Keep the first break's larger value and the last break's smaller value when two values have been exchanged.
- Do not assume the walk of a shape that was not built by insertion is sorted: the walk is what tests the rule.

## Complexity and when to choose it

The walk reads every node once, so the time is the size of the tree and the space is the height for the recursion or the stack for the loop. A question that can stop early, such as the kth value or the first descent, reads only as far as it must.

Choose the walk when the question is about the order, the position or the neighbours. Choose a descent when the rule has already ruled out one side, and choose the bounds when the question is about limits rather than about the sequence.

## Template implementation

The row's ordered reading as a loop over an explicit stack, which keeps the previous value instead of an interval:

```java
    public boolean inorderStack(BstNode root) {
        ArrayDeque<BstNode> stack = new ArrayDeque<>();
        BstNode node = root;
        long previous = Long.MIN_VALUE;
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
            node = stack.pop();
            visits++;
            if (node.value <= previous) {
                return false;
            }
            previous = node.value;
            node = node.right;
        }
        return true;
    }
```

The same walk used to find what is out of place, from the row's practice:

```java
        for (int i = 1; i < order.size(); i++) {
            if (order.get(i).value < order.get(i - 1).value) {
                if (first == null) {
                    first = order.get(i - 1);
                }
                second = order.get(i);
            }
        }
```

## Where it goes wrong

- Visiting the node before the left subtree, which returns the values out of order.
- Comparing a value with its parent instead of with the previous value of the walk.
- Using a closed comparison, which accepts a repeated value.
- Keeping only the first break, which fails when two exchanged values are far apart in the order.
- Building the whole list when the walk could stop at a position.
- Recursing down a long chain, where the loop would hold the same stack without the calls.
- Assuming the walk of a shape that was built by hand is sorted, when the walk is the test.

The walk is used on the [sixth lesson](../19-binary-search-trees-bst/notes/06-validate-bst.md), and [what the order catches](../19-binary-search-trees-bst/explanations/val-order.md) shows the shape it refuses.

![Diagram: the walk returns sorted values](diagrams/inorder-traversal.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the left subtree] --> B[Then the node]
  B --> C[Then the right subtree]
  C --> D[The values arrive sorted]
  D --> E[So each value beats the one before]
  E --> F[A break is the proof of a wrong shape]
```

</details>
