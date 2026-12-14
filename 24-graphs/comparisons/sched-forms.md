# Four readings of one peel

## The same graph

One peel answers four questions, and each answer is a different thing the caller wants.

| Question | Answer |
| --- | --- |
| Possible? | taken equals courses |
| How many terms? | rounds of the peel |
| What is stuck? | the courses left |
| In what order? | the order taken |

## Why they are one pass

Every answer comes from the same counts and the same queue. Counting rounds costs one extra variable; naming the leftovers costs one array; writing the order costs one array. Nothing is recomputed.

## Where they differ

The yes or no is the only answer that loses information, which is why the row offers the other three. The terms count is the shortest schedule; the order is one schedule; the stuck set is the impossible part.

## What to answer a caller

Answer the question asked, and only that. A caller who asked whether the plan is possible does not want a schedule, and a caller who asked for the terms does not want the order.
![Diagram: one peel, four answers](../diagrams/sched-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["One peel"] --> B["Possible?"]
    A --> C["Terms"]
    A --> D["Stuck"]
    A --> E["Order"]
```

</details>
