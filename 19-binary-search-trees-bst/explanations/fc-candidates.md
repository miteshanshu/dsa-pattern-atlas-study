[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Why the candidate is kept

## The node that ends the descent is not the answer

A descent stops when it runs out of nodes, and the node it last compared is a leaf or close to one. That node is not the floor in general: on the lesson tree the floor of forty-five is forty, which is a leaf, but the floor of ten is missing even though the descent ends on twenty.

The answer is the last node that was smaller than the target on the way down, because the rule says nothing below that node on its left can be larger. So the descent keeps one candidate and overwrites it whenever it meets a better one.

## One candidate per question

| Target | Candidates met | Floor kept | Ceiling kept |
| --- | --- | --- | --- |
| 45 | 50, 30, 40 | 30, then 40 | 50 |
| 10 | 50, 30, 20 | none | 50, then 30, then 20 |
| 90 | 50, 70, 80 | 50, then 70, then 80 | none |

The floor candidate is overwritten only when the descent goes right, and the ceiling candidate only when it goes left, so each question has exactly one place where its answer changes.

## Why the candidate cannot be missed

Every value smaller than the target lies on the left of some node the descent visited, and the descent visits the largest such value last, because each step down goes towards the target. The same argument gives the ceiling from the other side.

## The exact value

When the node equals the target, both questions are answered at once and the descent stops. That is why the exact case costs the same as the path to it and no more.

![Diagram: one candidate per question](../diagrams/fc-candidates.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The descent ends on a leaf] --> B[But the answer is the last smaller node]
  B --> C[Everything left of it is smaller still]
  C --> D[So the candidate is overwritten going right]
  D --> E[The exact value answers both at once]
```

</details>

## Where to read next

[What the two ends mean](fc-ends.md) covers the missing answers, and [the ledger](../worked-examples/fc-ledger.md) records every count this row prints.
