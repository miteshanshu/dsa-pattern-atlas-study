# 133. Clone Graph

## The statement

A graph whose nodes each carry a value and a list of neighbours. Return a copy of the graph, with the same shape and no node shared with the original.

The official examples give a four-node cycle, a single node with an empty list, and an empty graph. The first copies to four new nodes with the same lists, the second to one new node, and the third to nothing.

## Hints

Copying a node is cheap; the hard part is that an entry must point at a copy rather than at an original.

Keep a map from a value to its copy, so a node reached twice is copied once.

Copy the nodes first and fill the lists afterwards, or fill them as the nodes are copied, but never point at an original.

## The solution

The map holds the copies, and the frontier holds the originals still to be read.

```java
while (!pending.isEmpty()) {
    Node current = pending.pop();
    Node copy = copies.get(current.val);
```

A node's copy is made when the node is first met, so a second meeting finds it in the map rather than making another.

```java
if (!copies.containsKey(next.val)) {
    copies.put(next.val, new Node(next.val));
    pending.push(next);
}
copy.neighbors.add(copies.get(next.val));
```

The entry added to the copy is the copy of the neighbour, never the neighbour itself, and that is the whole of the problem: the structure is copied, not shared.

## What it costs

One visit per node and one entry per neighbour, so the time is linear in the graph and the space is a copy of it plus a map with one entry per node.

![Diagram: copy the nodes, then the entries](../diagrams/adjlist-solution-133.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Original node] --> B[Copy the node]
    B --> C[Look for each neighbour]
    C --> D{Already copied?}
    D -->|no| E[Copy it and queue it]
    D -->|yes| F[Take the copy]
    E --> G[Add the copy to the list]
    F --> G
```

</details>

## Where to read next

- [The practice route](../problem-sets/adjlist-practice.md)
- [1971. Find if Path Exists in Graph](find-if-path-exists-in-graph-1971.md)
- [What a row means](../explanations/adjlist-rows.md)
- [The row itself](../notes/03-adjacency-list.md)
