# The layer, and why it is the answer

## The rule

Put the source in a queue with distance zero. Take the whole queue as one layer: for every vertex in it, push the neighbours that have no distance yet, and give each of them the layer's distance plus one. Then the queue holds the next layer.

## Why nothing can arrive sooner

A vertex is given a distance the first time any walk reaches it, and that walk came through a vertex one layer nearer the source. If a shorter route existed, its last step would start from a vertex that is already finished, and that vertex's neighbours were all pushed when it was taken. So the first arrival is the shortest one, and the walk never has to look back.

## The loop

```java
        while (!queue.isEmpty()) {
            int vertex = queue.pollFirst();
```

The queue does the layering on its own: everything pushed during one layer sits behind everything already in the queue, so the walk cannot jump ahead.

## What the layer costs

Every vertex enters the queue once and every edge is read twice, once from each end, so the walk is linear in the vertices plus the edges. The layering adds nothing to that; it is what the queue was doing anyway.
![Diagram: the queue is the layer](../diagrams/spath-layers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["The queue holds one layer"] --> B["Take the whole layer"]
    B --> C["Push the unseen neighbours"]
    C --> D["They are the next layer"]
```

</details>
