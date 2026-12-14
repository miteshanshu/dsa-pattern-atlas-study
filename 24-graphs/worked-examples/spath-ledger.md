# A ledger for the split graph

## The graph

Four vertices and four edges: zero joined to one, zero joined to two, one joined to three, and two joined to three. The source is zero.

## The walk, layer by layer

| Layer | Taken | Written this layer |
| --- | --- | --- |
| 0 | 0 | distance 0 at 0 |
| 1 | 1, 2 | distance 1 at 1 and 2 |
| 2 | 3 | distance 2 at 3 |

Vertex three is reached from vertex one first, so its parent is one, and the path is zero, one, three. Reaching it from two would have given the same distance and a different path, which is why the row states the property rather than one array.

## What the demo prints

```
line distances: [0, 1, 2, 3]
line path to 3: [0, 1, 2, 3]
split distances: [0, 1, 1, 2]
split layers: [[0], [1, 2], [3]]
lonely distances: [0, 1, -1]
lonely path: []
```

The line is the graph where every vertex has one way forward, so the distances climb. The split graph reaches its last vertex in two steps by two different routes. The lonely graph has a vertex nothing reaches, and its path is empty rather than an error.

## The two practice problems

```
q127 first: 5
q127 second: 0
q1129 first: [0, 1, -1]
q1129 second: [0, 1, -1]
```

The ladder answers five words for the official list and zero when the last word is missing from it. The colours answer a node the alternating walk cannot reach with minus one.
![Diagram: the split graph by hand](../diagrams/spath-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Source 0"] --> B["Layer one: 1 and 2"]
    B --> C["Layer two: 3"]
    C --> D["Distance to 3 is two"]
```

</details>
