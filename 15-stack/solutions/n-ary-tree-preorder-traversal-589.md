[Stack](../README.md) | [Repository root](../../README.md)

# 589. N-ary Tree Preorder Traversal

## What the problem asks

An n-ary tree is given, where every node holds a list of children, and its values have to be returned in preorder: the node, then each child's subtree from the first child to the last. The follow up asks for the iterative form.

The official contract is at https://leetcode.com/problems/n-ary-tree-preorder-traversal/ and the examples answer `1, 3, 5, 6, 2, 4` for `1, null, 3, 2, 4, null, 5, 6`, and `1, 2, 3, 6, 7, 11, 14, 4, 8, 12, 5, 9, 13, 10` for the fourteen node tree.

## Three hints, in order

- The node has to be recorded before any of its children.
- A stack hands back the last child pushed, so the children have to be pushed in reverse.
- The input is a level order where a null ends a node's children, so the tree has to be built before it can be walked.

## The solution

```java
    public List<Integer> preorder(NaryNode root) {
        List<Integer> out = new ArrayList<>();
        if (root == null) {
            return out;
        }
        Deque<NaryNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            NaryNode node = stack.pop();
            out.add(node.val);
            for (int i = node.children.size() - 1; i >= 0; i--) {
                stack.push(node.children.get(i));
            }
        }
        return out;
    }
```

Recording the value at the pop is what makes it a preorder: the node is read the moment it leaves the stack, which is before any of its children are pushed.

## Complexity

Every node is pushed once and popped once, so the time is linear in the nodes. The stack holds at most the nodes of the widest frontier, which is bounded by the node count.

## Where it goes wrong

- Pushing the children in their natural order, which visits them last to first.
- Recording the value after pushing the children, which is still a preorder here but stops working the moment a node is pushed twice.
- Parsing the level order by treating every null as a child, which drops the children of the node before it.
- Forgetting that an empty tree is allowed, which is the null root.


![Diagram: pushing children in reverse](../diagrams/idf-solution-589.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push the root"]
 A --> B["Pop and record the value"]
 B --> C["Push children right to left"]
 C --> D["First child leaves first"]
```

</details>
