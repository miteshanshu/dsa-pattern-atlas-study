# The parent chain is the path

## The rule

A distance says how far, not which way. To answer which way, the walk writes one more thing: the vertex each arrival came from, stored the first time that vertex is reached.

```java
        if (!seen[target]) {
            return answer;
        }
```

## Walking back

The target's parent is the vertex before it on a shortest route, and that vertex has a parent of its own, so following the chain reaches the source. Each vertex is put at the front of the list as the chain is walked, which turns the backwards walk into a forwards path, and the source arrives last, which is where it belongs.

The source has no parent, so the walk stops there. A target equal to the source is its own path of one vertex, and a target the walk never reached answers an empty list rather than a made-up route.

## Why the chain is shortest

Every vertex on the chain was reached one step after its parent, so the chain has exactly as many edges as the target's distance. A shorter path would have given the target a smaller distance, and the distance is already the smallest possible.
![Diagram: the parent chain is the path](../diagrams/spath-path.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Parent written on first arrival"] --> B["Walk back from the target"]
    B --> C["Put each vertex in front"]
    C --> D["Source and target both included"]
```

</details>
