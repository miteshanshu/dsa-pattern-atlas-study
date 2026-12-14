[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The two paths and the prefix they share

## Writing both searches down

A search for one value reads a path from the root to the node that holds it. The path of two values starts at the same root and stays together while both searches take the same side; at the first node where they take different sides, the two paths separate and never meet again, because a search never returns to a node it left.

The last value the two paths share is therefore the node where they separated, and that node is the lowest common ancestor. The route needs no rule beyond the search itself: write both paths, compare them from the start, and keep the last value that matches.

## What it costs on the lesson tree

| Pair | The two paths | Shared prefix | Steps |
| --- | --- | --- | --- |
| 20 and 40 | 50, 30, 20 and 50, 30, 40 | 50, 30 | 6 |
| 60 and 80 | 50, 70, 60 and 50, 70, 80 | 50, 70 | 6 |
| 20 and 70 | 50, 30, 20 and 50, 70 | 50 | 5 |

Six steps is the two paths added: three for twenty and three for forty. The descent of the row above answers the same three pairs in two, two and one comparison, because it stops at the shared prefix's end instead of writing both paths to their leaves.

## Why the descent is cheaper

The paths route reads each path to its end, so its cost is the depth of the deeper value plus the depth of the shallower one. The descent reads the shared prefix once and stops, so its cost is the length of that prefix, which is the depth of the answer. On a balanced tree the difference is a factor of two; on a chain it is the difference between the depth and twice the depth.

The paths route is still worth knowing. It works on any tree, it needs no rule, and it is the reading that makes the definition obvious. It is also the route to reach for when a question asks for the path as well as the ancestor, because the paths are already in hand.

## The case of a value that is absent

Both searches end without finding their value, and the paths route has a shared prefix that ends at the deepest node both searches reached. When both values are absent on the same side, that node holds neither value, so the route refuses and answers nothing, exactly as the descent does. When one value is present, the shared prefix ends at the node where the two searches part, which is the deepest node whose interval holds both searches.

The row's code records whether each search found its value, because that is the only way to tell a shared prefix that ends at a real node from one that ends because both searches ran out of nodes.

![Diagram: the shared prefix](../diagrams/lca-paths.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Write the path of each search] --> B[The paths share a prefix]
  B --> C[The last shared value is the answer]
  C --> D[Two paths cost more than one]
```

</details>

## Where to read next

[The three cases](lca-cases.md) explains why the split node is the lowest one, and [the ledger](../worked-examples/lca-ledger.md) records every count this page prints.
