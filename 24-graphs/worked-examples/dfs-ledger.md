# The walk ledger

## The graph the demo walks

The same six vertices and five edges the previous row used: nought to one, nought to two, one to three, two to three, and three to four, with vertex five joined to nothing.

```
vertices: 6
order from 0: [0, 1, 3, 2, 4]
postorder: [2, 4, 3, 1, 0]
iterative: [0, 1, 3, 4, 2]
deepest: 3
```

## Reading the numbers

The walk enters nought, then its first neighbour one, then one's first unread neighbour three, and from three it takes two before four, because two sits earlier in three's row. That is why two appears before four in the preorder and before four in the postorder as well.

The postorder is the reverse shape: two is finished first because both of its neighbours are already entered, then four, then three, then one, and the source last.

The iterative order differs in one place, and that is the push order showing itself: on an undirected graph the stack reads the last neighbour of each row first unless the row is pushed in reverse, and the row that the recursion took first is then taken second.

The deepest path counts three edges: nought to one to three to four.

## The practice output

```
q797 first: [[0, 1, 3], [0, 2, 3]]
q797 second: [[0, 4], [0, 3, 4], [0, 1, 3, 4], [0, 1, 2, 3, 4], [0, 1, 4]]
q802 first: [2, 4, 5, 6]
q802 second: [4]
```

| Problem | Example | Answer |
| --- | --- | --- |
| 797 | four vertices | two paths |
| 797 | five vertices | five paths |
| 802 | seven vertices | four safe |
| 802 | five vertices | one safe |

The 797 rows are the paths themselves, in the order the walk found them, and the second one is worth reading down: every path starts at nought and ends at four, and the middle vertices differ.

The 802 answers are sorted because the walk tries the vertices in order, so a vertex is added to the answer as it is found and the list comes out ascending without a sort.

![Diagram: the walk and its two orders](../diagrams/dfs-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Enter 0] --> B[Enter 1]
    B --> C[Enter 3]
    C --> D[Enter 2]
    D --> E[Leave 2]
    E --> F[Enter 4]
    F --> G[Leave 4, then 3, then 1, then 0]
```

</details>

## Where to read next

- [The row itself](../notes/05-depth-first-search.md).
- [What the walk costs](../explanations/dfs-costs.md).
- [The practice route](../problem-sets/dfs-practice.md).
- [Chapter 24](../README.md).
