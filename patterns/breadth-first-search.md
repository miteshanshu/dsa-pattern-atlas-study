[Patterns](../README.md) | [Repository root](../README.md)

# Breadth-First Search

## Central idea and why it works

A breadth-first walk takes a container, puts the start in it, and takes things out in the order they arrived. Everything one step from the start goes in while the start is being read, everything two steps away goes in while those are being read, and so the walk spreads outwards one layer at a time. On a tree that is the whole of it: a tree offers each node one way in, so nothing needs marking, and the walk's layers are the tree's rows.

What a level walk has to know is where one row ends. The queue already knows it. At the top of a pass every node waiting is at the same depth, because they were all queued by the row before, so the queue's size is the width of the row about to come out. Read that size, take exactly that many nodes, and the children queued during the pass belong to the next row without any marker or bookkeeping.

The rules:

- Put the start in the queue, and treat an empty tree as no rows rather than as a refusal.
- Read the queue's size before each pass, and take exactly that many nodes.
- Write each node's value into the row being built, and queue its children behind everything already waiting.
- Add the row when the pass ends, and stop when the queue is empty at the top of a pass.
- Keep the counters: enqueues, dequeues, rows and the widest row, which is the tree's width rather than its size.

## Complexity and when to choose it

Each node is queued once and taken once, and each node's children are looked at once, so a walk over `n` nodes costs time proportional to `n`. The space is one queue that never holds more than the widest row plus the row being taken, and the answer itself.

Choose it when the question is about rows: the values of each level, the largest or smallest of each row, the depth of a tree, or the rows read in the other order. Choose the graph form of the same walk when the nodes are joined by edges and the answer is a distance, which is the guide written for graph traversal. Choose a stack when the question is about a path that goes deep, and a recursion that carries the depth when the rows are wanted once and the tree is shallow.

## Template implementation

The row's walk: read the width at the top of each pass, take exactly that many nodes, and queue their children behind them.

```java
    public static List<List<Integer>> levels(TreeNode root, LevelStats stats) {
        if (stats == null) {
            throw new IllegalArgumentException("stats must not be null");
        }
        List<List<Integer>> levels = new ArrayList<>();
        if (root == null) {
            return levels;
        }
        NodeQueue frontier = new NodeQueue();
        frontier.offer(root);
        stats.recordEnqueue();
        while (!frontier.isEmpty()) {
            int width = frontier.size();
            List<Integer> row = new ArrayList<>(width);
            for (int i = 0; i < width; i++) {
                TreeNode node = frontier.poll();
                stats.recordDequeue();
                row.add(node.value());
                if (node.left() != null) {
                    frontier.offer(node.left());
                    stats.recordEnqueue();
                }
                if (node.right() != null) {
                    frontier.offer(node.right());
                    stats.recordEnqueue();
                }
            }
            stats.recordLevel(row.size());
            levels.add(row);
        }
        return levels;
    }
```

## Where it goes wrong

- Testing the queue for emptiness inside a pass instead of looping a fixed width, which merges every row into one list.
- Reading the size after the first take, which reports a width one short and pushes the last node of each row into the next.
- Queueing the children before writing the node's value in a walk that uses a marker, which closes the row early.
- Ending the walk on an empty row rather than an empty queue, which answers a trailing empty row.
- Comparing row values against zero instead of the smallest `int`, which answers zero for a row of negative values.
- Flattening the rows and rebuilding them afterwards, which loses the boundary the queue already had.
- Keeping a mark array on a tree, which costs memory for a case that cannot happen.
- Using a stack in place of the queue, which walks one branch to its end and answers depth order rather than rows.

![Diagram: the pattern in three steps](diagrams/breadth-first-search.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One root or source"]
 A --> B["Queue the frontier"]
 B --> C["Read one level at a time"]
```

</details>
