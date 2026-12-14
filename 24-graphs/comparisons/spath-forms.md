# Distance, path and layers

## One walk, three records

The walk is identical in all three cases. What changes is what is written down as it runs, and each record answers a different question.

| Question | Written down | Cost |
| --- | --- | --- |
| How far is every vertex? | A distance per vertex | One array |
| Which way to one target? | The parent of each arrival | One array |
| What does the graph look like from here? | The layers themselves | One list per layer |

## What each one gives up

A distance array cannot tell you the way, and a parent array cannot tell you how far a vertex you never asked about is. Asking for both is two arrays and still one walk, which is why the row keeps them as separate calls over the same loop rather than one call returning everything.

```java
        for (int step = 0; step <= far; step++) {
            answer.add(new ArrayList<>());
        }
```

## The third form

The layers are the walk's own rounds, read out. They are worth having when the question is about shape rather than about one vertex: how many steps the farthest vertex needs, or how many vertices sit at each distance.

## Where this stops working

All of this depends on every edge costing the same. Give the edges different costs and the first arrival is no longer the cheapest one, so the queue has to become a priority queue and the row stops being this row.
![Diagram: three questions, one walk](../diagrams/spath-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["One walk"] --> B["Distance of every vertex"]
    A --> C["One path to a target"]
    A --> D["Vertices grouped by layer"]
```

</details>
