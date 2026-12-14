[Trees](../README.md) | [Repository root](../../README.md)

# The walk that goes up

## Why a parent map

A tree only points downward, so going up needs a second structure. One walk records every node's parent, and after that the ancestors of any node are reachable by following that map.

The answer is then the first value shared by the two ancestor chains: mark everything above the first value, then climb from the second until a marked value appears.

## Why it can be cheaper

Building the map costs one visit per node, and each query costs only the two depths. When many queries share one tree, that is a large saving over a fresh walk per query. When there is one query, the map costs more than the recursion.

## What the counters say

On the lesson tree the map holds six nodes, and four and six meet at one after six steps up the two chains.

## Where it goes wrong

- Mapping parents from the root downward without giving the root a marker, so the climb never stops.
- Marking the ancestors of the second value and climbing from the first, then reporting the wrong end of the shared part.
- Rebuilding the map for each query, which throws away the saving the map exists for.
- Returning a missing value's own entry when the value is not in the tree.

![Diagram: the parent map](../diagrams/lca-parents.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Record every node's parent] --> B[Mark the ancestors of the first]
  B --> C[Walk up from the second]
  C --> D[The first marked value is the answer]
```

</details>
