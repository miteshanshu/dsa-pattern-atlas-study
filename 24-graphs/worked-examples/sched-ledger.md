# The ledger for a chain and a loop

## The graph

Three courses, two pairs: 1 after 0 and 2 after 1. Each course waits on exactly one other, so the plan is a chain.

| Course | Waits on | Round |
| --- | --- | --- |
| 0 | nothing | 1 |
| 1 | 0 | 2 |
| 2 | 1 | 3 |

## The chain

Round one holds course zero. Taking it frees one, so round two holds one, and round three holds two. Every course is taken, so the plan is possible and needs three terms.

## The loop

Two courses that each wait on the other. Neither count is zero, so round one is empty, nothing is taken, and both are left. The plan is impossible and the terms answer is minus one.

## The output

```
chain can finish: true
chain terms: 3
chain stuck: []
loop can finish: false
loop terms: -1
loop stuck: [0, 1]
q2115 first: [bread]
q2115 second: [bread, sandwich]
q2050 first: 8
q2050 second: 12
```

## What the ledger shows

The chain and the loop differ by the direction of one pair, and that pair turns a three-term plan into an impossible one. The stuck set names both courses, which is more useful than the bare no: it says which pair of courses has to be broken.

## The two practice problems

The first treats a shelf of supplies as the courses that start free, so a recipe becomes makeable when its last ingredient is available. The second puts a time on each course and asks when the last one finishes, which is the longest chain measured in months.
![Diagram: the chain peeled into rounds](../diagrams/sched-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Round 1: course 0"] --> B["Round 2: course 1"]
    B --> C["Round 3: course 2"]
    C --> D["Three terms"]
```

</details>
