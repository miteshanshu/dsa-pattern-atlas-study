[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# 14. BST Iterator

## The problem in one line

An iterator hands out a search tree's values one at a time, in order, and keeps only the part of the walk it has not finished.

## The walk stopped between two values

The walk in order is a loop with a stack: descend left pushing every node, pop one, emit it, then walk the popped node's right subtree the same way. An iterator is that loop cut in half. The constructor pushes the left edge of the root, so the smallest value is on top of the stack. Each call to `next` pops the top, emits it, and pushes the left edge of the popped node's right subtree, which is exactly the next value of the order. `hasNext` is the stack not being empty.

Nothing is read ahead, so the space is the height of the tree: the stack holds one node per level of the pending left edge, and never more.

## The lesson tree

The seven values of the earlier rows are built again, and the iterator is read to the end.

| Call | Value | Pushes | Pops | Pending |
| --- | --- | --- | --- | --- |
| construction | none | 3 | 0 | 3 |
| first | 20 | 3 | 1 | 2 |
| second | 30 | 4 | 2 | 2 |
| third | 40 | 4 | 3 | 1 |
| fourth | 50 | 6 | 4 | 2 |
| fifth | 60 | 6 | 5 | 1 |
| sixth | 70 | 7 | 6 | 1 |
| seventh | 80 | 7 | 7 | 0 |

The construction pushes fifty, thirty and twenty, which is the left edge. The third call pushes nothing, because the fortieth value has no right child. The fourth call pushes two nodes, because the fiftieth value's right subtree starts at seventy and its left edge is seventy and sixty. Seven pushes and seven pops for seven values, which is one of each per value over the whole walk.

## The eager form

The other reading builds the whole order before the first value. It costs the same time and the whole tree in space, and it answers the size of the tree before the first call.

| Question | Lazy | Eager |
| --- | --- | --- |
| Reads before the first value | the left edge, 3 pushes | every node, 7 reads |
| Space | the height, 3 | the whole order, 7 |
| Values in the order | 20 through 80 | 20 through 80 |

Both forms emit the same sequence. The difference is when the work happens, not how much of it there is.

## The code

The stack that holds the pending left edge:

```java
    private void pushLeft(BstNode node) {
        while (node != null) {
            stack.push(node);
            pushes++;
            node = node.left;
        }
    }
```

The call that emits one value and prepares the next:

```java
    public int next() {
        if (stack.isEmpty()) {
            throw new IllegalStateException("no value remains");
        }
        BstNode node = stack.pop();
        pops++;
        pushLeft(node.right);
        return node.value;
    }
```

## What it costs

| Question | Time | Space |
| --- | --- | --- |
| One call to next | one push per node on the new left edge | the height of the tree |
| The whole walk | one push and one pop per node | the height of the tree |
| The eager form | one read per node before the first value | the size of the tree |

The chain is the shape where the difference shows: a chain of seven values keeps one value pending at every step, so the iterator costs one reference where the eager form costs seven.

![Diagram: the stack between two values](../diagrams/14-bst-iterator.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Push the left edge] --> B[The smallest value is on top]
  B --> C[Pop one and emit it]
  C --> D[Push the left edge of its right subtree]
  D --> E[The stack holds the height]
```

</details>

## Where this row leads

The next row finds two values that break the order, which the same walk reports as an inversion. Read [the stack](../explanations/it-stack.md) and [the two forms](../explanations/it-lazy.md) before the two practice problems.
