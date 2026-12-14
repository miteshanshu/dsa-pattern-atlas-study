[Linked List](../README.md) | [Repository root](../../README.md)

# Three Routes and Their Costs

## The three routes

The row measures three ways to put a chain in order. The top down merge sort cuts the chain at its middle, sorts both halves by the same rule, and merges them. The bottom up merge sort joins runs of one, then two, then four, without recursion, cutting and rejoining at each width. The value array route copies the values out, sorts the array, and writes the values back into the same nodes.

All three answer the same order. What separates them is what they do to the chain: the two merge routes relink nodes, and the value route leaves every node where it is and moves the values.

![Diagram: The same order, three routes](../diagrams/sl-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three routes"]
 A --> B["Cut and recurse"]
 B --> C["Join runs by width"]
 C --> D["Sort the values apart"]
 D --> E["Same order, costs differ"]
```

</details>

## What each route costs on the seven value lesson chain

- The top down sort: twenty three moves, twenty five writes, six splits, six merges.
- The bottom up sort: forty four moves, thirty eight writes, ten splits, seven merges.
- The value array: fourteen moves, seven writes, no splits, no merges.

The value array is the cheapest of the three in every count, and that is worth saying plainly rather than hiding. It is also the one that does not sort the chain: it sorts the values and writes them back into the nodes in the order they are already linked, which works whenever the chain holds plain numbers and fails whenever the thing being sorted is the node itself, as when nodes are ordered by an external key or carry a payload that has to travel with the value.

## Why the bottom up route costs more here

The bottom up route cuts at every width, so it makes ten cuts on seven nodes where the top down route makes six. Each cut is a write, and each width is a full pass over the chain, so the route pays for the smaller recursion by paying in passes.

The bottom up route earns its place on a chain that is too long for recursion to be safe, or in a language where the call stack is small. Java's stack is deep enough for a chain of the lengths these problems use, so the row teaches the top down route and measures the bottom up one to say what the alternative costs.

## The cost in general

Both merge routes cost n log n comparisons in the worst case and never more than n log n writes, because every level of the split writes one cut per chain and every merge writes one reference per node plus one for the tail. The value array costs one copy out, one library sort and one copy back, which is the same order in time and one array of extra memory.

The recursion depth is log n, which on a chain of a hundred thousand nodes is seventeen frames. That is the only reason the row's pages mention the bottom up form at all.

## What to take away

- The top down route is the row's route: cut, sort, merge.
- The value array is cheaper and sorts the values rather than the nodes.
- The bottom up route trades recursion for passes, and pays in cuts.
- All three are n log n in time; the difference is writes and memory.
