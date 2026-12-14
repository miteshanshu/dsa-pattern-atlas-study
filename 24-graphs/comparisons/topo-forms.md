# Two methods, one answer

## The same question

Both methods answer the same question about the same graph, and both answer nothing when the graph has a cycle. Everything else about them differs.

| | Kahn's | Postorder |
| --- | --- | --- |
| Works from | the front | the back |
| Keeps | a count per vertex | a path on the stack |
| Cycle shows as | a shortfall | an edge back |
| Needs | a queue | recursion |
| Order among free | the queue's | the walk's |

## Where they agree

The order is correct in both cases, which is the only property that matters to a caller. On the row's chain both answer zero, one, two, and on its diamond both keep every edge.

## Where they differ

Kahn's method can run without recursion and stops early when a cycle appears, because the queue empties. The postorder method stops at the first edge back to the path, which may be earlier in the walk but is found deeper in the stack.

## Which to write

Write Kahn's when the graph is large or the counts are already at hand, and the postorder when a walk is already being made for another reason. The row's practice pair shows the split: a tree's leaves peel naturally, and a dependency graph reads naturally in finishing order.

![Diagram: two methods side by side](../diagrams/topo-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["One graph"] --> B["Kahn: counts"]
    A --> C["Postorder: stack"]
    B --> D["A line with every edge forward"]
    C --> D
```

</details>
